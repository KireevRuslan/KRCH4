package com.example.learningManagementSystem.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.util.List;

public class GroupDto extends BaseDto {

    @NotBlank(message = "Group name must not be blank")
    @Size(max = 255, message = "Group name must not exceed {max} characters")
    private String name;

    private List<
            @NotNull(message = "Student ID must not be null")
            @Positive(message = "Student ID must be positive")
                    Long> studentIds;

    private List<
            @NotNull(message = "Course ID must not be null")
            @Positive(message = "Course ID must be positive")
                    Long> courseIds;

    public GroupDto() {
    }

    public GroupDto(
            Long id,
            String name,
            List<Long> studentIds,
            List<Long> courseIds
    ) {
        super(id);
        this.name = name;
        this.studentIds = studentIds;
        this.courseIds = courseIds;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Long> getStudentIds() {
        return studentIds;
    }

    public void setStudentIds(List<Long> studentIds) {
        this.studentIds = studentIds;
    }

    public List<Long> getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(List<Long> courseIds) {
        this.courseIds = courseIds;
    }
}