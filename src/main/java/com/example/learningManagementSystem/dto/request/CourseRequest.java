package com.example.learningManagementSystem.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

public class CourseRequest {

    @NotBlank(message = "Course name must not be blank")
    @Size(max = 255, message = "Course name must not exceed {max} characters")
    private String name;

    @NotBlank(message = "Course description must not be blank")
    @Size(max = 255, message = "Course description must not exceed {max} characters")
    private String description;

    @NotNull(message = "Course must have a teacher")
    @Positive(message = "Teacher ID must be positive")
    private Long teacherId;

    private List<
            @NotNull(message = "Group ID must not be null")
            @Positive(message = "Group ID must be positive")
                    Long> groupIds;

    public CourseRequest() {
    }

    public CourseRequest(
            String name,
            String description,
            Long teacherId,
            List<Long> groupIds
    ) {
        this.name = name;
        this.description = description;
        this.teacherId = teacherId;
        this.groupIds = groupIds;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    public List<Long> getGroupIds() {
        return groupIds;
    }

    public void setGroupIds(List<Long> groupIds) {
        this.groupIds = groupIds;
    }
}