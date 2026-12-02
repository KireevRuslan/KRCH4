package com.example.learningManagementSystem.dto;

import java.util.List;

public class GroupDto {

    private Long id;
    private String name;
    private List<Long> studentIds;
    private List<Long> courseIds;

    public GroupDto() {
    }

    public GroupDto(Long id, String name, List<Long> studentIds, List<Long> courseIds) {
        this.id = id;
        this.name = name;
        this.studentIds = studentIds;
        this.courseIds = courseIds;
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