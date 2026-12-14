package com.example.assignment2;

/** Model class for one course row stored in SQLite. */
public class Course {
    private int id;
    private String name;
    private String teacher;
    private int credits;

    public Course(int id, String name, String teacher, int credits) {
        this.id = id;
        this.name = name;
        this.teacher = teacher;
        this.credits = credits;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getTeacher() { return teacher; }
    public int getCredits() { return credits; }

    public void setName(String name) { this.name = name; }
    public void setTeacher(String teacher) { this.teacher = teacher; }
    public void setCredits(int credits) { this.credits = credits; }
}
