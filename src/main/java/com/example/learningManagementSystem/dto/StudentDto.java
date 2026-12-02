package com.example.learningManagementSystem.dto;

import java.util.List;

public class StudentDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String studentNumber;
    private List<Long> groupIds;

    public StudentDto() {

    }

    public StudentDto(Long id, String firstName, String lastName, String studentNumber, List<Long> groupIds) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.studentNumber = studentNumber;
        this.groupIds = groupIds;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public List<Long> getGroupIds() {
        return groupIds;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public void setGroupIds(List<Long> groupIds) {
        this.groupIds = groupIds;
    }
}


