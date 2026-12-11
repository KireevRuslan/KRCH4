package com.example.learningManagementSystem.dto.response;

public class TeacherResponse extends PersonResponse {

    public TeacherResponse() {
    }

    public TeacherResponse(Long id, String firstName, String lastName) {
        super(id, firstName, lastName);
    }
}