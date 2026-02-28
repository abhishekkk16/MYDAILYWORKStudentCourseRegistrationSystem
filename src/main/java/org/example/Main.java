package org.example;


public class Main {
    public static void main(String[] args) {
        RegistrationSystem system = new RegistrationSystem();

        // Adding Sample Courses
        system.addCourse(new Course("CS101", "Java Programming", "Intro to Java", 3, "Mon/Wed 10AM"));
        system.addCourse(new Course("DB201", "SQL Database", "Relational DBs", 2, "Tue/Thu 2PM"));

        // Adding Sample Students
        system.addStudent(new Student("S001", "Abhishek"));
        system.addStudent(new Student("S002", "Developer"));

        system.start();
    }
}