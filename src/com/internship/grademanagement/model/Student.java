package com.internship.grademanagement.model;

public class Student {

    private String name;
    private int[] marks;
    private double average;
    private char grade;

    public Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    public String getName() {
        return name;
    }

    public int[] getMarks() {
        return marks;
    }

    public double getAverage() {
        return average;
    }

    public char getGrade() {
        return grade;
    }

    public void setAverage(double average) {
        this.average = average;
    }

    public void setGrade(char grade) {
        this.grade = grade;
    }
}