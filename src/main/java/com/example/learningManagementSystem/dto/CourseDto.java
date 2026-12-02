package com.example.learningManagementSystem.dto;

import java.util.List;

public class CourseDto {

    private Long id;
    private String name;
    private String description;
    private Long teacherId;
    private List<Long> groupIds;

    public CourseDto() {
    }

    public CourseDto(Long id, String name, String description, Long teacherId, List<Long> groupIds) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.teacherId = teacherId;
        this.groupIds = groupIds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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