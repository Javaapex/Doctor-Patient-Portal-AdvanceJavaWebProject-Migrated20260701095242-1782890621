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

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class AdminLoginServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AdminLoginServlet adminLoginServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("admin");
    }

    @Test
    public void testAdminLoginSuccess() throws Exception {
        // Arrange
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void setAttribute(String name, Object value) {
                // do nothing
            }

            @Override
            public Object getAttribute(String name) {
                return null;
            }

            @Override
            public void removeAttribute(String name) {
                // do nothing
            }

            @Override
            public Object getAttributeNames() {
                return null;
            }

            @Override
            public void invalidate() {
                // do nothing
            }

            @Override
            public boolean isNew() {
                return false;
            }
        });

        // Act
        adminLoginServlet.doPost(request, response);

        // Assert
        assertEquals("admin/index.jsp", response.sendRedirect("admin/index.jsp"));
        verify(request.getSession()).setAttribute("adminObj", new User());
    }

    @Test
    public void testAdminLoginFailure() throws Exception {
        // Arrange
        when(request.getParameter("email")).thenReturn("wrong@gmail.com");
        when(request.getParameter("password")).thenReturn("wrong");

        // Act
        adminLoginServlet.doPost(request, response);

        // Assert
        assertEquals("admin_login.jsp", response.sendRedirect("admin_login.jsp"));
        verify(request.getSession()).setAttribute("errorMsg", "Invalid Username or Password.");
    }

    @Test
    public void testAdminLoginNullEmail() throws Exception {
        // Arrange
        when(request.getParameter("email")).thenReturn(null);

        // Act and Assert
        assertThrows(ServletException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testAdminLoginNullPassword() throws Exception {
        // Arrange
        when(request.getParameter("password")).thenReturn(null);

        // Act and Assert
        assertThrows(ServletException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testAdminLoginEmptyEmail() throws Exception {
        // Arrange
        when(request.getParameter("email")).thenReturn("");

        // Act and Assert
        assertThrows(ServletException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testAdminLoginEmptyPassword() throws Exception {
        // Arrange
        when(request.getParameter("password")).thenReturn("");

        // Act and Assert
        assertThrows(ServletException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testAdminLoginException() throws Exception {
        // Arrange
        when(request.getParameter("email")).thenReturn("wrong@gmail.com");
        when(request.getParameter("password")).thenReturn("wrong");
        when(request.getSession()).thenThrow(new Exception());

        // Act and Assert
        assertThrows(Exception.class, () -> adminLoginServlet.doPost(request, response));
    }
}