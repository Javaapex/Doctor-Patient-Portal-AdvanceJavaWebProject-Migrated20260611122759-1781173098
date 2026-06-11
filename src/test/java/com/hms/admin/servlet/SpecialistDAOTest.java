package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.Specialist;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SpecialistDAOTest {

    @Mock
    private Connection conn;

    @Mock
    private PreparedStatement pstmt;

    @Mock
    private ResultSet resultSet;

    @InjectMocks
    private SpecialistDAO specialistDAO;

    @BeforeEach
    public void setup() {
        specialistDAO = new SpecialistDAO(conn);
    }

    @Test
    public void testAddSpecialist_Succeeds() {
        // Arrange
        String specialistName = "Test Specialist";
        when(pstmt.executeUpdate()).thenReturn(1);
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);

        // Act
        boolean result = specialistDAO.addSpecialist(specialistName);

        // Assert
        verify(pstmt, times(1)).setString(1, specialistName);
        verify(pstmt, times(1)).executeUpdate();
        verify(conn, times(1)).prepareStatement(anyString());
        assertTrue(result);
    }

    @Test
    public void testAddSpecialist_Fails() {
        // Arrange
        String specialistName = "Test Specialist";
        when(pstmt.executeUpdate()).thenThrow(new Exception("Test Exception"));
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);

        // Act and Assert
        assertThrows(Exception.class, () -> specialistDAO.addSpecialist(specialistName));
    }

    @Test
    public void testGetAllSpecialist_EmptyList() {
        // Arrange
        when(pstmt.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(false);

        // Act
        List<Specialist> specialists = specialistDAO.getAllSpecialist();

        // Assert
        verify(pstmt, times(1)).executeQuery();
        assertTrue(specialists.isEmpty());
    }

    @Test
    public void testGetAllSpecialist_PopulatedList() {
        // Arrange
        Specialist specialist = new Specialist();
        specialist.setId(1);
        specialist.setSpecialistName("Test Specialist");
        when(pstmt.executeQuery()).thenReturn(resultSet);
        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn("Test Specialist");

        // Act
        List<Specialist> specialists = specialistDAO.getAllSpecialist();

        // Assert
        verify(pstmt, times(1)).executeQuery();
        assertEquals(1, specialists.size());
        assertEquals(1, specialists.get(0).getId());
        assertEquals("Test Specialist", specialists.get(0).getSpecialistName());
    }
}