package org.example;

public class Course {
    private String code;
    private String title;
    private String description;
    private int capacity;
    private String schedule;
    private int registeredStudents;

    public Course(String code, String title, String description, int capacity, String schedule) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.capacity = capacity;
        this.schedule = schedule;
        this.registeredStudents = 0;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public int getAvailableSlots() { return capacity - registeredStudents; }

    public boolean register() {
        if (registeredStudents < capacity) {
            registeredStudents++;
            return true;
        }
        return false;
    }

    public void remove() {
        if (registeredStudents > 0) registeredStudents--;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | Slots: %d/%d | Schedule: %s",
                code, title, registeredStudents, capacity, schedule);
    }
}
