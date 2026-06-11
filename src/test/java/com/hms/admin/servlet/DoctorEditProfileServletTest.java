package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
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
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DoctorEditProfileServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorEditProfileServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("dateOfBirth")).thenReturn("1990-01-01");
        when(request.getParameter("qualification")).thenReturn("MD");
        when(request.getParameter("specialist")).thenReturn("Cardiology");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("doctorId")).thenReturn("1");
    }

    @Test
    public void testDoPost_SuccesfulUpdate() throws Exception {
        // Arrange
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", "");
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenReturn(true);
        when(doctorDAO.getDoctorById(1)).thenReturn(doctor);

        // Act
        servlet.doPost(request, response);

        // Assert
        assertEquals("Doctor update Successfully", response.getAttribute("successMsgForD"));
        assertEquals(doctor, response.getAttribute("doctorObj"));
    }

    @Test
    public void testDoPost_UnsuccessfulUpdate() throws Exception {
        // Arrange
        Doctor doctor = new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", "");
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenReturn(false);

        // Act
        servlet.doPost(request, response);

        // Assert
        assertEquals("Something went wrong on server!", response.getAttribute("errorMsgForD"));
    }

    @Test
    public void testDoPost_NullRequest() throws Exception {
        // Arrange
        when(request.getParameter("fullName")).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyRequest() throws Exception {
        // Arrange
        when(request.getParameter("fullName")).thenReturn("");

        // Act and Assert
        assertThrows(NumberFormatException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_InvalidId() throws Exception {
        // Arrange
        when(request.getParameter("doctorId")).thenReturn("abc");

        // Act and Assert
        assertThrows(NumberFormatException.class, () -> servlet.doPost(request, response));
    }
}