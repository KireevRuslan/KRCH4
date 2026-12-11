package com.example.learningManagementSystem.dto.response;

public class StudentResponse extends PersonResponse {

    public StudentResponse() {
    }

    public StudentResponse(
            Long id,
            String firstName,
            String lastName
    ) {
        super(id, firstName, lastName);
    }
}