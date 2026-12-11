package com.example.learningManagementSystem.dto.response;

import java.time.LocalDateTime;

public class ScheduleResponse extends BaseResponse {

    private Long groupId;
    private Long teacherId;
    private Long courseId;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;

    public ScheduleResponse() {
    }

    public ScheduleResponse(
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