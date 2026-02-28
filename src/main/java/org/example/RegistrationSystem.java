package org.example;

import java.util.*;

public class RegistrationSystem {
    private Map<String, Course> courses = new HashMap<>();
    private Map<String, Student> students = new HashMap<>();
    private Scanner scanner = new Scanner(System.in);

    public void addCourse(Course c) { courses.put(c.getCode(), c); }
    public void addStudent(Student s) { students.put(s.getId(), s); }

    public void start() {
        while (true) {
            System.out.println("\n--- Student Course Registration System ---");
            System.out.println("1. List Courses\n2. Register Student\n3. Drop Course\n4. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();

            if (choice == 4) break;

            switch (choice) {
                case 1: listCourses(); break;
                case 2: register(); break;
                case 3: drop(); break;
                default: System.out.println("Invalid choice!");
            }
        }
    }

    private void listCourses() {
        System.out.println("\nAvailable Courses:");
        for (Course c : courses.values()) {
            System.out.println(c + " - " + (c.getAvailableSlots() > 0 ? "AVAILABLE" : "FULL"));
        }
    }

    private void register() {
        System.out.print("Enter Student ID: ");
        String sId = scanner.next();
        Student s = students.get(sId);
        if (s == null) { System.out.println("Student not found!"); return; }

        listCourses();
        System.out.print("Enter Course Code: ");
        String cCode = scanner.next();
        Course c = courses.get(cCode);

        if (c != null && c.register()) {
            s.addCourse(c);
            System.out.println("Registration Successful!");
        } else {
            System.out.println("Registration Failed (Course Full or Not Found).");
        }
    }

    private void drop() {
        System.out.print("Enter Student ID: ");
        String sId = scanner.next();
        Student s = students.get(sId);
        if (s == null) return;

        System.out.print("Enter Course Code to Drop: ");
        String cCode = scanner.next();
        Course toDrop = null;
        for (Course c : s.getRegisteredCourses()) {
            if (c.getCode().equals(cCode)) { toDrop = c; break; }
        }

        if (toDrop != null) {
            s.dropCourse(toDrop);
            toDrop.remove();
            System.out.println("Course Dropped.");
        } else {
            System.out.println("Course not found in student record.");
        }
    }
}
