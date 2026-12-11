package com.example.learningManagementSystem.dto.response;

public abstract class PersonResponse extends BaseResponse {

    private String firstName;
    private String lastName;

    public PersonResponse() {
    }

    public PersonResponse(Long id, String firstName, String lastName) {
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
