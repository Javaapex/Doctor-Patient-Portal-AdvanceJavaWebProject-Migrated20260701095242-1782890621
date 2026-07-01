package com.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import static org.mockito.Mockito.*;

class DoctorLogoutServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    private DoctorLogoutServlet servlet;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        servlet = new DoctorLogoutServlet();
    }

    @Test
    void doGet_shouldRemoveDoctorObjFromSessionAndSetSuccessMessage() throws ServletException, IOException {
        when(request.getSession()).thenReturn(session);

        servlet.doGet(request, response);

        verify(session).removeAttribute("doctorObj");
        verify(session).setAttribute("successMsg", "Doctor Logout Successfully.");
        verify(response).sendRedirect("doctor_login.jsp");
    }

    @Test
    void doGet_shouldHandleNullSessionGracefully() throws ServletException, IOException {
        when(request.getSession()).thenReturn(null);

        servlet.doGet(request, response);

        verify(response).sendRedirect("doctor_login.jsp");
    }

    @Test
    void doGet_shouldRedirectToLoginPageRegardlessOfSessionState() throws ServletException, IOException {
        when(request.getSession()).thenReturn(session);

        servlet.doGet(request, response);

        verify(response).sendRedirect("doctor_login.jsp");
    }
}