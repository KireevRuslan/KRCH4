package com.example.learningManagementSystem.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

public class ScheduleDto extends BaseDto {

    @NotNull(message = "Group id must not be null")
    @Positive
    private Long groupId;

    @NotNull(message = "Teacher id must not be null")
    @Positive
    private Long teacherId;

    @NotNull(message = "Course id must not be null")
    @Positive
    private Long courseId;

    @NotNull(message = "Start date must not be null")
    private LocalDateTime startDateTime;

    @NotNull(message = "End date must not be null")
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
        super(id);
        this.groupId = groupId;
        this.teacherId = teacherId;
        this.courseId = courseId;
        this.startDateTime = startDateTime;
        this.endDateTime = endDateTime;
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