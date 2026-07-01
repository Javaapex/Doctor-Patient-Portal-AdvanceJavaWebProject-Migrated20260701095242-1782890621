package com.hms.admin.servlet;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SpecialistTest {

    @Test
    public void testDefaultConstructorCreatesValidObject() {
        Specialist specialist = new Specialist();
        assertNotNull(specialist);
        assertEquals(0, specialist.getId());
        assertNull(specialist.getSpecialistName());
    }

    @Test
    public void testParameterizedConstructorSetsFieldsCorrectly() {
        Specialist specialist = new Specialist(1, "Dr. Smith");
        assertEquals(1, specialist.getId());
        assertEquals("Dr. Smith", specialist.getSpecialistName());
    }

    @Test
    public void testSetIdUpdatesValueCorrectly() {
        Specialist specialist = new Specialist();
        specialist.setId(5);
        assertEquals(5, specialist.getId());
    }

    @Test
    public void testSetSpecialistNameUpdatesValueCorrectly() {
        Specialist specialist = new Specialist();
        specialist.setSpecialistName("Dr. Johnson");
        assertEquals("Dr. Johnson", specialist.getSpecialistName());
    }

    @Test
    public void testGetIdReturnsCorrectValue() {
        Specialist specialist = new Specialist(42, "Dr. Lee");
        assertEquals(42, specialist.getId());
    }

    @Test
    public void testGetSpecialistNameReturnsCorrectValue() {
        Specialist specialist = new Specialist(10, "Dr. Brown");
        assertEquals("Dr. Brown", specialist.getSpecialistName());
    }

    @Test
    public void testSettingNullSpecialistNameIsAllowed() {
        Specialist specialist = new Specialist();
        specialist.setSpecialistName(null);
        assertNull(specialist.getSpecialistName());
    }

    @Test
    public void testSettingEmptyStringSpecialistNameIsAllowed() {
        Specialist specialist = new Specialist();
        specialist.setSpecialistName("");
        assertEquals("", specialist.getSpecialistName());
    }

    @Test
    public void testNegativeIdValueIsAccepted() {
        Specialist specialist = new Specialist();
        specialist.setId(-10);
        assertEquals(-10, specialist.getId());
    }

    @Test
    public void testZeroIdValueIsAccepted() {
        Specialist specialist = new Specialist();
        specialist.setId(0);
        assertEquals(0, specialist.getId());
    }
}