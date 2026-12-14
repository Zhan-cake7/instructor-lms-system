
package com.lms;

import com.lms.model.Instructor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MongoDBCRUDTest {

    @Test
    void testInstructorCreation() {
        Instructor instructor = new Instructor(
                "test-1",
                "Sarah",
                "Brown",
                "sarah@gmail.com",
                "Biotechnology"
        );

        assertEquals("test-1", instructor.getId());
        assertEquals("Sarah", instructor.getFirstName());
        assertEquals("Brown", instructor.getLastName());
        assertEquals("sarah@gmail.com", instructor.getEmail());
        assertEquals("Biotechnology", instructor.getDepartment());
    }

    @Test
    void testInstructorUpdate() {
        Instructor instructor = new Instructor(
                "test-2",
                "Anna",
                "Taylor",
                "anna@gmail.com",
                "Biology"
        );

        instructor.setEmail("anna.updated@gmail.com");

        assertEquals(
                "anna.updated@gmail.com",
                instructor.getEmail()
        );
    }

    @Test
    void testInstructorToString() {
        Instructor instructor = new Instructor(
                "test-3",
                "John",
                "Smith",
                "john@gmail.com",
                "Computer Science"
        );

        assertTrue(instructor.toString().contains("John"));
        assertTrue(instructor.toString().contains("Smith"));
    }
}
