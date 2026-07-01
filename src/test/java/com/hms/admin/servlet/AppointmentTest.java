package com.hms.admin.servlet;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppointmentTest {

    @Test
    public void testDefaultConstructor() {
        Appointment appointment = new Appointment();
        assertNotNull(appointment);
        assertEquals(0, appointment.getId());
        assertEquals(0, appointment.getUserId());
        assertNull(appointment.getFullName());
        assertNull(appointment.getGender());
        assertNull(appointment.getAge());
        assertNull(appointment.getAppointmentDate());
        assertNull(appointment.getEmail());
        assertNull(appointment.getPhone());
        assertNull(appointment.getDiseases());
        assertEquals(0, appointment.getDoctorId());
        assertNull(appointment.getAddress());
        assertNull(appointment.getStatus());
    }

    @Test
    public void testFullConstructor() {
        Appointment appointment = new Appointment(
            1, 2, "John Doe", "Male", "30", "2023-10-10", 
            "john@example.com", "1234567890", "Headache", 5, 
            "123 Main St", "Pending"
        );
        assertEquals(1, appointment.getId());
        assertEquals(2, appointment.getUserId());
        assertEquals("John Doe", appointment.getFullName());
        assertEquals("Male", appointment.getGender());
        assertEquals("30", appointment.getAge());
        assertEquals("2023-10-10", appointment.getAppointmentDate());
        assertEquals("john@example.com", appointment.getEmail());
        assertEquals("1234567890", appointment.getPhone());
        assertEquals("Headache", appointment.getDiseases());
        assertEquals(5, appointment.getDoctorId());
        assertEquals("123 Main St", appointment.getAddress());
        assertEquals("Pending", appointment.getStatus());
    }

    @Test
    public void testPartialConstructor() {
        Appointment appointment = new Appointment(
            2, "Jane Smith", "Female", "25", "2023-11-15",
            "jane@example.com", "0987654321", "Fever", 3,
            "456 Oak Ave", "Confirmed"
        );
        assertEquals(0, appointment.getId());
        assertEquals(2, appointment.getUserId());
        assertEquals("Jane Smith", appointment.getFullName());
        assertEquals("Female", appointment.getGender());
        assertEquals("25", appointment.getAge());
        assertEquals("2023-11-15", appointment.getAppointmentDate());
        assertEquals("jane@example.com", appointment.getEmail());
        assertEquals("0987654321", appointment.getPhone());
        assertEquals("Fever", appointment.getDiseases());
        assertEquals(3, appointment.getDoctorId());
        assertEquals("456 Oak Ave", appointment.getAddress());
        assertEquals("Confirmed", appointment.getStatus());
    }

    @Test
    public void testSettersAndGetters() {
        Appointment appointment = new Appointment();
        appointment.setId(10);
        appointment.setUserId(20);
        appointment.setFullName("Alice Johnson");
        appointment.setGender("Female");
        appointment.setAge("28");
        appointment.setAppointmentDate("2023-12-01");
        appointment.setEmail("alice@example.com");
        appointment.setPhone("5551234567");
        appointment.setDiseases("Cough");
        appointment.setDoctorId(7);
        appointment.setAddress("789 Pine Rd");
        appointment.setStatus("Scheduled");
        assertEquals(10, appointment.getId());
        assertEquals(20, appointment.getUserId());
        assertEquals("Alice Johnson", appointment.getFullName());
        assertEquals("Female", appointment.getGender());
        assertEquals("28", appointment.getAge());
        assertEquals("2023-12-01", appointment.getAppointmentDate());
        assertEquals("alice@example.com", appointment.getEmail());
        assertEquals("5551234567", appointment.getPhone());
        assertEquals("Cough", appointment.getDiseases());
        assertEquals(7, appointment.getDoctorId());
        assertEquals("789 Pine Rd", appointment.getAddress());
        assertEquals("Scheduled", appointment.getStatus());
    }

    @Test
    public void testNullValuesInSetters() {
        Appointment appointment = new Appointment();
        appointment.setFullName(null);
        appointment.setGender(null);
        appointment.setAge(null);
        appointment.setAppointmentDate(null);
        appointment.setEmail(null);
        appointment.setPhone(null);
        appointment.setDiseases(null);
        appointment.setAddress(null);
        appointment.setStatus(null);
        assertNull(appointment.getFullName());
        assertNull(appointment.getGender());
        assertNull(appointment.getAge());
        assertNull(appointment.getAppointmentDate());
        assertNull(appointment.getEmail());
        assertNull(appointment.getPhone());
        assertNull(appointment.getDiseases());
        assertNull(appointment.getAddress());
        assertNull(appointment.getStatus());
    }

    @Test
    public void testEdgeCaseEmptyStrings() {
        Appointment appointment = new Appointment();
        appointment.setFullName("");
        appointment.setGender("");
        appointment.setAge("");
        appointment.setAppointmentDate("");
        appointment.setEmail("");
        appointment.setPhone("");
        appointment.setDiseases("");
        appointment.setAddress("");
        appointment.setStatus("");
        assertEquals("", appointment.getFullName());
        assertEquals("", appointment.getGender());
        assertEquals("", appointment.getAge());
        assertEquals("", appointment.getAppointmentDate());
        assertEquals("", appointment.getEmail());
        assertEquals("", appointment.getPhone());
        assertEquals("", appointment.getDiseases());
        assertEquals("", appointment.getAddress());
        assertEquals("", appointment.getStatus());
    }
}