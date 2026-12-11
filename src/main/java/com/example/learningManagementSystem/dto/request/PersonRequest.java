package com.example.learningManagementSystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public abstract class PersonRequest {

    @NotBlank(message = "First name must not be blank")
    @Size(max = 255, message = "First name must not exceed {max} characters")
    private String firstName;

    @NotBlank(message = "Last name must not be blank")
    @Size(max = 255, message = "Last name must not exceed {max} characters")
    private String lastName;

    public PersonRequest() {
    }

    public PersonRequest(String firstName, String lastName) {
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