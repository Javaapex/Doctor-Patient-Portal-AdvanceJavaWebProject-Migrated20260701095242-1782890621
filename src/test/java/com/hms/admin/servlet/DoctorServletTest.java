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
public class DoctorServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorServlet doctorServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("dateOfBirth")).thenReturn("1990-01-01");
        when(request.getParameter("qualification")).thenReturn("MBBS");
        when(request.getParameter("specialist")).thenReturn("Cardiology");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("password")).thenReturn("password123");
    }

    @Test
    public void testDoPost_RegistrationSuccess() throws Exception {
        // Arrange
        when(dbConnection.getConn()).thenReturn(null); // Mock DB connection
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);

        // Act
        doctorServlet.doPost(request, response);

        // Assert
        assertEquals("admin/doctor.jsp", response.getHeader("Location"));
        assertEquals("Doctor added Successfully", request.getSession().getAttribute("successMsg"));
    }

    @Test
    public void testDoPost_RegistrationFailure() throws Exception {
        // Arrange
        when(dbConnection.getConn()).thenReturn(null); // Mock DB connection
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(false);

        // Act
        doctorServlet.doPost(request, response);

        // Assert
        assertEquals("admin/doctor.jsp", response.getHeader("Location"));
        assertEquals("Something went wrong on server!", request.getSession().getAttribute("errorMsg"));
    }

    @Test
    public void testDoPost_NullRequestParameters() throws Exception {
        // Arrange
        when(request.getParameter("fullName")).thenReturn(null);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyRequestParameters() throws Exception {
        // Arrange
        when(request.getParameter("fullName")).thenReturn("");

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_InvalidDateOfBirth() throws Exception {
        // Arrange
        when(request.getParameter("dateOfBirth")).thenReturn("Invalid date");

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> doctorServlet.doPost(request, response));
    }
}