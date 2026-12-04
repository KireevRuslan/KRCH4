package com.example.learningManagementSystem.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public class StudentDto extends PersonDto {

    @NotEmpty(message = "Student must belong to at least one group")
    private List<
            @NotNull(message = "Group ID must not be null")
            @Positive(message = "Group ID must be positive")
                    Long> groupIds;

    public StudentDto() {
    }

    public StudentDto(
            Long id,
            String firstName,
            String lastName,
            List<Long> groupIds
    ) {
        super(id, firstName, lastName);
        this.groupIds = groupIds;
    }

    public List<Long> getGroupIds() {
        return groupIds;
    }

    public void setGroupIds(List<Long> groupIds) {
        this.groupIds = groupIds;
    }
}