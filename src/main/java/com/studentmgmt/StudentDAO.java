package com.studentmgmt;

import java.util.List;

public interface StudentDAO {
    void addStudent(Student s);
    Student getStudent(int id);
    void deleteStudent(int id);
    List<Student> getAllStudents();
}
