package com.studentmgmt;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try {
            StudentDAO dao = new StudentDAOImpl();
            Scanner sc = new Scanner(System.in);
            int choice;

            do {
                System.out.println("\n=== Student Management Menu ===");
                System.out.println("1. Add Student");
                System.out.println("2. Get Student by ID");
                System.out.println("3. Delete Student");
                System.out.println("4. List All Students");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch(choice) {
                    case 1:
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();  // consume newline
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        dao.addStudent(new Student(id, name, age));
                        break;

                    case 2:
                        System.out.print("Enter ID to retrieve: ");
                        int getId = sc.nextInt();
                        Student s = dao.getStudent(getId);
                        if(s != null) {
                            System.out.println("ID: " + s.getId() + ", Name: " + s.getName() + ", Age: " + s.getAge());
                        } else {
                            System.out.println("Student not found.");
                        }
                        break;

                    case 3:
                        System.out.print("Enter ID to delete: ");
                        int delId = sc.nextInt();
                        dao.deleteStudent(delId);
                        break;

                    case 4:
                        List<Student> students = dao.getAllStudents();
                        System.out.println("All Students:");
                        for(Student st : students) {
                            System.out.println("ID: " + st.getId() + ", Name: " + st.getName() + ", Age: " + st.getAge());
                        }
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid choice! Try again.");
                }

            } while(choice != 5);

            sc.close();

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
