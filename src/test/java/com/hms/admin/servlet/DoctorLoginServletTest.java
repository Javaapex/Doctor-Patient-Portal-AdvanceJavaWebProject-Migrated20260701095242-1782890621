package com.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import static org.mockito.Mockito.*;

class DoctorLoginServletTest {

    private DoctorLoginServlet servlet;
    private HttpServletRequest request;
    private HttpServletResponse response;
    private HttpSession session;
    private DoctorDAO doctorDAO;
    private MockedStatic<DBConnection> dbConnectionMock;

    @BeforeEach
    void setUp() {
        servlet = new DoctorLoginServlet();
        request = mock(HttpServletRequest.class);
        response = mock(HttpServletResponse.class);
        session = mock(HttpSession.class);
        doctorDAO = mock(DoctorDAO.class);

        when(request.getSession()).thenReturn(session);
        when(request.getParameter("email")).thenReturn("test@example.com");
        when(request.getParameter("password")).thenReturn("password123");

        dbConnectionMock = mockStatic(DBConnection.class);
        dbConnectionMock.when(DBConnection::getConn).thenReturn(mock(java.sql.Connection.class));
    }

    @Test
    void doPost_ValidCredentials_RedirectsToDoctorIndex() throws ServletException, IOException {
        Doctor validDoctor = new Doctor();
        validDoctor.setId(1);
        validDoctor.setName("Dr. Smith");

        when(doctorDAO.loginDoctor(anyString(), anyString())).thenReturn(validDoctor);

        try (MockedStatic<DoctorDAO> daoMock = mockStatic(DoctorDAO.class)) {
            daoMock.when(() -> new DoctorDAO(any())).thenReturn(doctorDAO);

            servlet.doPost(request, response);

            verify(session).setAttribute("doctorObj", validDoctor);
            verify(response).sendRedirect("doctor/index.jsp");
        }
    }

    @Test
    void doPost_InvalidCredentials_SetsErrorAndRedirectsToLogin() throws ServletException, IOException {
        when(doctorDAO.loginDoctor(anyString(), anyString())).thenReturn(null);

        try (MockedStatic<DoctorDAO> daoMock = mockStatic(DoctorDAO.class)) {
            daoMock.when(() -> new DoctorDAO(any())).thenReturn(doctorDAO);

            servlet.doPost(request, response);

            verify(session).setAttribute("errorMsg", "Invalid email or password");
            verify(response).sendRedirect("doctor_login.jsp");
        }
    }

    @Test
    void doPost_NullEmailAndPassword_StillProcessesCorrectly() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn(null);
        when(request.getParameter("password")).thenReturn(null);
        when(doctorDAO.loginDoctor(isNull(), isNull())).thenReturn(null);

        try (MockedStatic<DoctorDAO> daoMock = mockStatic(DoctorDAO.class)) {
            daoMock.when(() -> new DoctorDAO(any())).thenReturn(doctorDAO);

            servlet.doPost(request, response);

            verify(session).setAttribute("errorMsg", "Invalid email or password");
            verify(response).sendRedirect("doctor_login.jsp");
        }
    }
}