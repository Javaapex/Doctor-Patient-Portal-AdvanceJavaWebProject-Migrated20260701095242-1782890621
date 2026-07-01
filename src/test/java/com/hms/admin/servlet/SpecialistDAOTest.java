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

import static org.junit.jupiter.api.Assertions.assertEquals;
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
    void setup() {
        when(conn.prepareStatement(anyString())).thenReturn(pstmt);
        when(pstmt.executeQuery()).thenReturn(resultSet);
    }

    @Test
    void testAddSpecialist() {
        // Test happy path
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn("Specialist1");
        specialistDAO.addSpecialist("Specialist1");
        verify(pstmt, times(1)).setString(1, "Specialist1");
        verify(pstmt, times(1)).executeUpdate();

        // Test null input
        assertThrows(NullPointerException.class, () -> specialistDAO.addSpecialist(null));

        // Test exception
        when(resultSet.next()).thenReturn(false);
        assertThrows(Exception.class, () -> specialistDAO.addSpecialist("Specialist1"));
    }

    @Test
    void testAddSpecialistWithException() {
        // Test exception
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn("Specialist1");
        doThrow(Exception.class).when(pstmt).executeUpdate();
        assertThrows(Exception.class, () -> specialistDAO.addSpecialist("Specialist1"));
    }

    @Test
    void testGetAllSpecialist() {
        // Test happy path
        List<Specialist> expectedList = new ArrayList<>();
        Specialist specialistObj = new Specialist();
        specialistObj.setId(1);
        specialistObj.setSpecialistName("Specialist1");
        expectedList.add(specialistObj);
        when(resultSet.next()).thenReturn(true).thenReturn(false);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn("Specialist1");
        List<Specialist> actualList = specialistDAO.getAllSpecialist();
        assertEquals(expectedList, actualList);

        // Test null input
        assertThrows(NullPointerException.class, () -> specialistDAO.getAllSpecialist());

        // Test exception
        when(resultSet.next()).thenReturn(true);
        when(resultSet.getInt(1)).thenReturn(1);
        when(resultSet.getString(2)).thenReturn("Specialist1");
        doThrow(Exception.class).when(pstmt).executeQuery();
        assertThrows(Exception.class, () -> specialistDAO.getAllSpecialist());
    }
}