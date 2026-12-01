package com.example.learningManagementSystem.dto;

public class TeacherDto {

    private Long id;
    private String firstName;
    private String lastName;
    private String teacherNumber;

    public TeacherDto() {
    }

    public TeacherDto(Long id, String firstName, String lastName, String teacherNumber) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.teacherNumber = teacherNumber;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getTeacherNumber() {
        return teacherNumber;
    }

    public void setTeacherNumber(String teacherNumber) {
        this.teacherNumber = teacherNumber;
    }
}