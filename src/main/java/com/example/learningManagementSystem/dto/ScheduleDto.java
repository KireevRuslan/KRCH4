package com.example.learningManagementSystem.dto;

import java.time.LocalDateTime;

public class ScheduleDto {

    private Long id;
    private Long groupId;
    private Long teacherId;
    private Long courseId;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;

    public ScheduleDto() {
    }

    public ScheduleDto(
            Long id,
            Long groupId,
            Long teacherId,
            Long courseId,
            LocalDateTime startDateTime,
            LocalDateTime endDateTime
    ) {
        this.id = id;
        this.groupId = groupId;
        this.teacherId = teacherId;
        this.courseId = courseId;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Long getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Long teacherId) {
        this.teacherId = teacherId;
    }

    public Long getCourseId() {
        return courseId;
    }

    public void setCourseId(Long courseId) {
        this.courseId = courseId;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }
}