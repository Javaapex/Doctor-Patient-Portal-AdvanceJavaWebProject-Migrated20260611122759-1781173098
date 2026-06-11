package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AdminLoginServletTest {

    @Mock
    private HttpServletRequest req;

    @Mock
    private HttpServletResponse resp;

    @Mock
    private HttpSession session;

    @InjectMocks
    private AdminLoginServlet servlet;

    @BeforeEach
    void setup() {
        when(req.getSession()).thenReturn(session);
    }

    @Test
    void testDoPost_AdminLogin() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn("admin@gmail.com");
        when(req.getParameter("password")).thenReturn("admin");
        when(session.getAttribute("adminObj")).thenReturn(new User());

        // Act
        servlet.doPost(req, resp);

        // Assert
        assertEquals("admin/index.jsp", resp.getHeader("Location"));
        verify(session).setAttribute("adminObj", new User());
    }

    @Test
    void testDoPost_InvalidCredentials() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn("invalid@gmail.com");
        when(req.getParameter("password")).thenReturn("invalid");

        // Act
        servlet.doPost(req, resp);

        // Assert
        assertEquals("admin_login.jsp", resp.getHeader("Location"));
        verify(session).setAttribute("errorMsg", "Invalid Username or Password.");
    }

    @Test
    void testDoPost_NullEmail() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn(null);
        when(req.getParameter("password")).thenReturn("admin");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doPost(req, resp));
    }

    @Test
    void testDoPost_NullPassword() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn("admin@gmail.com");
        when(req.getParameter("password")).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doPost(req, resp));
    }

    @Test
    void testDoPost_EmptyEmail() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn("");
        when(req.getParameter("password")).thenReturn("admin");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doPost(req, resp));
    }

    @Test
    void testDoPost_EmptyPassword() throws ServletException, IOException {
        // Arrange
        when(req.getParameter("email")).thenReturn("admin@gmail.com");
        when(req.getParameter("password")).thenReturn("");

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doPost(req, resp));
    }
}