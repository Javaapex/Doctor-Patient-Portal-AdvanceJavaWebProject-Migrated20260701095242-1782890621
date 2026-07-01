package com.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

import static org.mockito.Mockito.*;

class MyNewServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private PrintWriter writer;

    private MyNewServlet servlet;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        servlet = new MyNewServlet();
    }

    @Test
    void doGet_shouldWriteContextPathToResponse() throws ServletException, IOException {
        when(request.getContextPath()).thenReturn("/myapp");
        when(response.getWriter()).thenReturn(writer);

        servlet.doGet(request, response);

        verify(response).getWriter();
        verify(writer).append("Served at: ");
        verify(writer).append("/myapp");
    }

    @Test
    void doGet_shouldHandleNullContextPath() throws ServletException, IOException {
        when(request.getContextPath()).thenReturn(null);
        when(response.getWriter()).thenReturn(writer);

        servlet.doGet(request, response);

        verify(response).getWriter();
        verify(writer).append("Served at: ");
        verify(writer).append((String) null);
    }

    @Test
    void doPost_shouldDelegateToGet() throws ServletException, IOException {
        when(response.getWriter()).thenReturn(writer);

        servlet.doPost(request, response);

        verify(response).getWriter();
        verify(writer).append("Served at: ");
        verify(writer).append(request.getContextPath());
    }
}