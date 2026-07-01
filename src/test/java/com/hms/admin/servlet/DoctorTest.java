package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.UUID;

@ExtendWith(MockitoExtension.class)
public class DoctorTest {

    @Mock
    private Doctor doctor;

    @InjectMocks
    private Doctor doctorInstance;

    @BeforeEach
    void setup() {
        doctorInstance = new Doctor();
    }

    @Test
    void testDefaultConstructor() {
        Doctor defaultDoctor = new Doctor();
        assertEquals(0, defaultDoctor.getId());
        assertEquals(null, defaultDoctor.getFullName());
        assertEquals(null, defaultDoctor.getDateOfBirth());
        assertEquals(null, defaultDoctor.getQualification());
        assertEquals(null, defaultDoctor.getSpecialist());
        assertEquals(null, defaultDoctor.getEmail());
        assertEquals(null, defaultDoctor.getPhone());
        assertEquals(null, defaultDoctor.getPassword());
    }

    @Test
    void testConstructorWithAllFields() {
        String fullName = UUID.randomUUID().toString();
        String dateOfBirth = UUID.randomUUID().toString();
        String qualification = UUID.randomUUID().toString();
        String specialist = UUID.randomUUID().toString();
        String email = UUID.randomUUID().toString();
        String phone = UUID.randomUUID().toString();
        String password = UUID.randomUUID().toString();

        Doctor doctorWithAllFields = new Doctor(fullName, dateOfBirth, qualification, specialist, email, phone, password);
        assertEquals(fullName, doctorWithAllFields.getFullName());
        assertEquals(dateOfBirth, doctorWithAllFields.getDateOfBirth());
        assertEquals(qualification, doctorWithAllFields.getQualification());
        assertEquals(specialist, doctorWithAllFields.getSpecialist());
        assertEquals(email, doctorWithAllFields.getEmail());
        assertEquals(phone, doctorWithAllFields.getPhone());
        assertEquals(password, doctorWithAllFields.getPassword());
    }

    @Test
    void testConstructorWithIdAndAllFields() {
        int id = 1;
        String fullName = UUID.randomUUID().toString();
        String dateOfBirth = UUID.randomUUID().toString();
        String qualification = UUID.randomUUID().toString();
        String specialist = UUID.randomUUID().toString();
        String email = UUID.randomUUID().toString();
        String phone = UUID.randomUUID().toString();
        String password = UUID.randomUUID().toString();

        Doctor doctorWithIdAndAllFields = new Doctor(id, fullName, dateOfBirth, qualification, specialist, email, phone, password);
        assertEquals(id, doctorWithIdAndAllFields.getId());
        assertEquals(fullName, doctorWithIdAndAllFields.getFullName());
        assertEquals(dateOfBirth, doctorWithIdAndAllFields.getDateOfBirth());
        assertEquals(qualification, doctorWithIdAndAllFields.getQualification());
        assertEquals(specialist, doctorWithIdAndAllFields.getSpecialist());
        assertEquals(email, doctorWithIdAndAllFields.getEmail());
        assertEquals(phone, doctorWithIdAndAllFields.getPhone());
        assertEquals(password, doctorWithIdAndAllFields.getPassword());
    }

    @Test
    void testGetId() {
        int id = 1;
        doctorInstance.setId(id);
        assertEquals(id, doctorInstance.getId());
    }

    @Test
    void testSetId() {
        int id = 1;
        doctorInstance.setId(id);
        assertEquals(id, doctorInstance.getId());
    }

    @Test
    void testGetFullName() {
        String fullName = UUID.randomUUID().toString();
        doctorInstance.setFullName(fullName);
        assertEquals(fullName, doctorInstance.getFullName());
    }

    @Test
    void testSetFullName() {
        String fullName = UUID.randomUUID().toString();
        doctorInstance.setFullName(fullName);
        assertEquals(fullName, doctorInstance.getFullName());
    }

    @Test
    void testGetDateOfBirth() {
        String dateOfBirth = UUID.randomUUID().toString();
        doctorInstance.setDateOfBirth(dateOfBirth);
        assertEquals(dateOfBirth, doctorInstance.getDateOfBirth());
    }

    @Test
    void testSetDateOfBirth() {
        String dateOfBirth = UUID.randomUUID().toString();
        doctorInstance.setDateOfBirth(dateOfBirth);
        assertEquals(dateOfBirth, doctorInstance.getDateOfBirth());
    }

    @Test
    void testGetQualification() {
        String qualification = UUID.randomUUID().toString();
        doctorInstance.setQualification(qualification);
        assertEquals(qualification, doctorInstance.getQualification());
    }

    @Test
    void testSetQualification() {
        String qualification = UUID.randomUUID().toString();
        doctorInstance.setQualification(qualification);
        assertEquals(qualification, doctorInstance.getQualification());
    }

    @Test
    void testGetSpecialist() {
        String specialist = UUID.randomUUID().toString();
        doctorInstance.setSpecialist(specialist);
        assertEquals(specialist, doctorInstance.getSpecialist());
    }

    @Test
    void testSetSpecialist() {
        String specialist = UUID.randomUUID().toString();
        doctorInstance.setSpecialist(specialist);
        assertEquals(specialist, doctorInstance.getSpecialist());
    }

    @Test
    void testGetEmail() {
        String email = UUID.randomUUID().toString();
        doctorInstance.setEmail(email);
        assertEquals(email, doctorInstance.getEmail());
    }

    @Test
    void testSetEmail() {
        String email = UUID.randomUUID().toString();
        doctorInstance.setEmail(email);
        assertEquals(email, doctorInstance.getEmail());
    }

    @Test
    void testGetPhone() {
        String phone = UUID.randomUUID().toString();
        doctorInstance.setPhone(phone);
        assertEquals(phone, doctorInstance.getPhone());
    }

    @Test
    void testSetPhone() {
        String phone = UUID.randomUUID().toString();
        doctorInstance.setPhone(phone);
        assertEquals(phone, doctorInstance.getPhone());
    }

    @Test
    void testGetPassword() {
        String password = UUID.randomUUID().toString();
        doctorInstance.setPassword(password);
        assertEquals(password, doctorInstance.getPassword());
    }

    @Test
    void testSetPassword() {
        String password = UUID.randomUUID().toString();
        doctorInstance.setPassword(password);
        assertEquals(password, doctorInstance.getPassword());
    }
}