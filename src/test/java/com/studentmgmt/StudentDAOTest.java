package com.studentmgmt;

import static org.junit.Assert.*;
import java.util.List;
import org.junit.Before;
import org.junit.Test;

public class StudentDAOTest {

    private StudentDAO dao;

    @Before
    public void setUp() throws Exception {
        // Initialize DAO before each test
        dao = new StudentDAOImpl();
    }

    @Test
    public void testAddAndGetStudent() throws Exception {
        Student student = new Student(101, "TestStudent", 20);
        dao.addStudent(student);

        Student s = dao.getStudent(101);

        assertNotNull("Student should not be null", s);
        assertEquals("Name should match", "TestStudent", s.getName());
        assertEquals("ID should match", 101, s.getId());
        assertEquals("Age should match", 20, s.getAge());
    }

    @Test
    public void testDeleteStudent() throws Exception {
        Student student = new Student(102, "DeleteMe", 22);
        dao.addStudent(student);

        // Delete the student
        dao.deleteStudent(102);

        // Student should no longer exist
        Student s = dao.getStudent(102);
        assertNull("Student should be null after deletion", s);
    }

    @Test
    public void testGetAllStudents() throws Exception {
        // Clear or add new students for testing
        dao.addStudent(new Student(103, "Alice", 21));
        dao.addStudent(new Student(104, "Bob", 23));

        List<Student> students = dao.getAllStudents();

        assertTrue("List should contain Alice", students.stream().anyMatch(st -> st.getName().equals("Alice")));
        assertTrue("List should contain Bob", students.stream().anyMatch(st -> st.getName().equals("Bob")));
    }
}
