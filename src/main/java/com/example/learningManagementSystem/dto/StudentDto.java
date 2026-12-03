package com.example.learningManagementSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

public class StudentDto extends BaseDto {

    @NotBlank(message = "First name must not be blank")
    @Size(max = 255)
    private String firstName;

    @NotBlank(message = "Last name must not be blank")
    @Size(max = 255)
    private String lastName;

    @NotEmpty(message = "Student must belong to at least one group")
    private List<@NotNull @Positive Long> groupIds;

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


