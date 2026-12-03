package com.example.learningManagementSystem.dto;

import java.util.List;

public class StudentDto extends BaseDto {
    private String firstName;
    private String lastName;
    private List<Long> groupIds;

    public StudentDto() {

    }

    public StudentDto(Long id, String firstName, String lastName, List<Long> groupIds) {
        super(id);
        this.firstName = firstName;
        this.lastName = lastName;
        this.groupIds = groupIds;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public List<Long> getGroupIds() {
        return groupIds;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGroupIds(List<Long> groupIds) {
        this.groupIds = groupIds;
    }
}


