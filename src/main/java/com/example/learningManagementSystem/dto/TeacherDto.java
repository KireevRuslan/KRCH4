package com.example.learningManagementSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class TeacherDto extends BaseDto {

    @NotBlank(message = "First name must not be blank")
    @Size(max = 255)
    private String firstName;

    @NotBlank(message = "Last name must not be blank")
    @Size(max = 255)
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