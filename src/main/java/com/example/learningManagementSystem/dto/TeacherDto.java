package com.example.learningManagementSystem.dto;

public class TeacherDto extends BaseDto {

    private String firstName;
    private String lastName;

    public TeacherDto() {
    }

    public TeacherDto(Long id, String firstName, String lastName) {
        super(id);
        this.firstName = firstName;
        this.lastName = lastName;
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

}