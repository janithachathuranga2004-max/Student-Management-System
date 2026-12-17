package com.janitha.studentmanagement;

public class Student {
    private int studentId;
    private String fullName;
    private String email;
    private String phone;
    private String course;

    public Student(int studentId, String fullName, String email,
                   String phone, String course) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.course = course;
    }

    public Student(String fullName, String email, String phone, String course) {
        this(0, fullName, email, phone, course);
    }

    public int getStudentId() { return studentId; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCourse() { return course; }

    public void setStudentId(int studentId) { this.studentId = studentId; }

    @Override
    public String toString() {
        return String.format("%-5d | %-22s | %-28s | %-13s | %s",
                studentId, fullName, email, phone, course);
    }
}
