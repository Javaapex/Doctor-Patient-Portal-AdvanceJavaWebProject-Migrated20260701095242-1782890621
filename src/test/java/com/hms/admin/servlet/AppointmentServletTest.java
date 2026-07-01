package com.hms.admin.servlet;

import com.hms.dao.AppointmentDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Appointment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import static org.mockito.Mockito.*;

class AppointmentServletTest {

    @InjectMocks
    private AppointmentServlet appointmentServlet;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @Mock
    private AppointmentDAO appointmentDAO;

    @Mock
    private DBConnection dbConnection;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        // Mock DBConnection.getConn() to return a mock connection
        try (MockedStatic<DBConnection> mockedDbConnection = mockStatic(DBConnection.class)) {
            mockedDbConnection.when(DBConnection::getConn).thenReturn(mock(java.sql.Connection.class));
        }
    }

    @Test
    void doPost_SuccessfulAppointment_AddsAppointmentAndRedirectsToSuccessPage() throws ServletException, IOException {
        // Setup
        when(request.getParameter("userId")).thenReturn("1");
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("gender")).thenReturn("Male");
        when(request.getParameter("age")).thenReturn("30");
        when(request.getParameter("appointmentDate")).thenReturn("2025-04-01");
        when(request.getParameter("email")).thenReturn("john@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("diseases")).thenReturn("Headache");
        when(request.getParameter("doctorNameSelect")).thenReturn("101");
        when(request.getParameter("address")).thenReturn("123 Main St");

        when(request.getSession()).thenReturn(session);
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(true);

        // Execute
        appointmentServlet.doPost(request, response);

        // Verify
        verify(session).setAttribute(eq("successMsg"), eq("Appointment is recorded Successfully."));
        verify(response).sendRedirect("user_appointment.jsp");
    }

    @Test
    void doPost_FailedAppointment_SetsErrorMessageAndRedirectsToErrorPage() throws ServletException, IOException {
        // Setup
        when(request.getParameter("userId")).thenReturn("1");
        when(request.getParameter("fullName")).thenReturn("Jane Smith");
        when(request.getParameter("gender")).thenReturn("Female");
        when(request.getParameter("age")).thenReturn("25");
        when(request.getParameter("appointmentDate")).thenReturn("2025-04-02");
        when(request.getParameter("email")).thenReturn("jane@example.com");
        when(request.getParameter("phone")).thenReturn("0987654321");
        when(request.getParameter("diseases")).thenReturn("Fever");
        when(request.getParameter("doctorNameSelect")).thenReturn("102");
        when(request.getParameter("address")).thenReturn("456 Oak Ave");

        when(request.getSession()).thenReturn(session);
        when(appointmentDAO.addAppointment(any(Appointment.class))).thenReturn(false);

        // Execute
        appointmentServlet.doPost(request, response);

        // Verify
        verify(session).setAttribute(eq("errorMsg"), eq("Something went wrong on server!"));
        verify(response).sendRedirect("user_appointment.jsp");
    }

    @Test
    void doPost_InvalidUserIdParameter_ThrowsNumberFormatException() throws ServletException, IOException {
        // Setup
        when(request.getParameter("userId")).thenReturn("invalid");
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("gender")).thenReturn("Male");
        when(request.getParameter("age")).thenReturn("30");
        when(request.getParameter("appointmentDate")).thenReturn("2025-04-01");
        when(request.getParameter("email")).thenReturn("john@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("diseases")).thenReturn("Headache");
        when(request.getParameter("doctorNameSelect")).thenReturn("101");
        when(request.getParameter("address")).thenReturn("123 Main St");

        // Execute & Verify
        assertThrows(NumberFormatException.class, () -> appointmentServlet.doPost(request, response));
    }
}