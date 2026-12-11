package com.example.learningManagementSystem.dto.response;

public class CourseResponse extends BaseResponse {

    private String name;
    private String description;
    private Long teacherId;

    public CourseResponse() {
    }

    public CourseResponse(
            Long id,
            String name,
            String description,
            Long teacherId
    ) {
        super(id);
        this.name = name;
        this.description = description;
        this.teacherId = teacherId;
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
}