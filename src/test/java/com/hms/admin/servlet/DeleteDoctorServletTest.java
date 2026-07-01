package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class DeleteDoctorServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DeleteDoctorServlet deleteDoctorServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("id")).thenReturn("1");
        when(dbConnection.getConn()).thenReturn(null);
    }

    @Test
    public void testDoGetValidId() throws Exception {
        when(doctorDAO.deleteDoctorById(anyInt())).thenReturn(true);
        when(request.getSession()).thenReturn(null);
        deleteDoctorServlet.doGet(request, response);
        verify(response).sendRedirect("admin/view_doctor.jsp");
        verify(request.getSession()).setAttribute("successMsg", "Doctor Deleted Successfully.");
    }

    @Test
    public void testDoGetInvalidId() throws Exception {
        when(doctorDAO.deleteDoctorById(anyInt())).thenReturn(false);
        when(request.getSession()).thenReturn(null);
        deleteDoctorServlet.doGet(request, response);
        verify(response).sendRedirect("admin/view_doctor.jsp");
        verify(request.getSession()).setAttribute("errorMsg", "Something went wrong on server!");
    }

    @Test
    public void testDoGetNullId() {
        when(request.getParameter("id")).thenReturn(null);
        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }

    @Test
    public void testDoGetEmptyId() {
        when(request.getParameter("id")).thenReturn("");
        assertThrows(NumberFormatException.class, () -> deleteDoctorServlet.doGet(request, response));
    }

    @Test
    public void testDoGetNegativeId() throws Exception {
        when(request.getParameter("id")).thenReturn("-1");
        when(doctorDAO.deleteDoctorById(anyInt())).thenReturn(true);
        when(request.getSession()).thenReturn(null);
        deleteDoctorServlet.doGet(request, response);
        verify(response).sendRedirect("admin/view_doctor.jsp");
        verify(request.getSession()).setAttribute("successMsg", "Doctor Deleted Successfully.");
    }

    @Test
    public void testDoGetZeroId() throws Exception {
        when(request.getParameter("id")).thenReturn("0");
        when(doctorDAO.deleteDoctorById(anyInt())).thenReturn(true);
        when(request.getSession()).thenReturn(null);
        deleteDoctorServlet.doGet(request, response);
        verify(response).sendRedirect("admin/view_doctor.jsp");
        verify(request.getSession()).setAttribute("successMsg", "Doctor Deleted Successfully.");
    }

    @Test
    public void testDoGetDbConnectionException() throws Exception {
        when(dbConnection.getConn()).thenThrow(new RuntimeException());
        assertThrows(RuntimeException.class, () -> deleteDoctorServlet.doGet(request, response));
    }
}