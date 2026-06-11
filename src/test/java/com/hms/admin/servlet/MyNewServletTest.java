package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class MyNewServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private MyNewServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getContextPath()).thenReturn("/context/path");
    }

    @Test
    public void testDoGet() throws ServletException, IOException {
        servlet.doGet(request, response);
        verify(response.getWriter()).append(anyString());
    }

    @Test
    public void testDoGetContextPath() throws ServletException, IOException {
        servlet.doGet(request, response);
        assertEquals("/context/path", response.getWriter().toString());
    }

    @Test
    public void testDoGetNullContextPath() throws ServletException, IOException {
        when(request.getContextPath()).thenReturn(null);
        servlet.doGet(request, response);
        assertEquals("Served at: null", response.getWriter().toString());
    }

    @Test
    public void testDoPost() throws ServletException, IOException {
        servlet.doPost(request, response);
        verify(response.getWriter()).append(anyString());
    }

    @Test
    public void testDoPostCallsDoGet() throws ServletException, IOException {
        servlet.doPost(request, response);
        verify(servlet).doGet(request, response);
    }

    @Test
    public void testDoPostThrowsException() throws ServletException, IOException {
        when(request.getContextPath()).thenReturn(null);
        assertThrows(IOException.class, () -> servlet.doPost(request, response));
    }
}