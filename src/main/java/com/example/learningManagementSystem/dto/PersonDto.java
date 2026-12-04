package com.example.learningManagementSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public abstract class PersonDto extends BaseDto {

    @NotBlank(message = "First name must not be blank")
    @Size(max = 255, message = "First name must not exceed {max} characters")
    private String firstName;

    @NotBlank(message = "Last name must not be blank")
    @Size(max = 255, message = "Last name must not exceed {max} characters")
    private String lastName;

    public PersonDto() {
    }

    public PersonDto(Long id, String firstName, String lastName) {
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