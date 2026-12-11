package com.example.learningManagementSystem.validator;

import com.example.learningManagementSystem.entity.Schedule;
import com.example.learningManagementSystem.exception.BusinessConflictException;
import com.example.learningManagementSystem.exception.InvalidDataException;
import com.example.learningManagementSystem.repository.ScheduleRepository;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class ScheduleValidator implements EntityValidator<Schedule> {

    private final ScheduleRepository scheduleRepository;

    public ScheduleValidator(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public void validateCreate(Schedule entity) {
        validate(entity, null);
    }

    @Override
    public void validateUpdate(Schedule existing, Schedule updated) {
        validate(updated, existing.getId());
    }

    private void validate(Schedule entity, Long excludeId) {
        validateTime(entity);
        validateRelations(entity);
        validateConflicts(entity, excludeId);
    }

    private void validateTime(Schedule entity) {
        if (entity.getStartDateTime() == null ||
                entity.getEndDateTime() == null) {
            throw new InvalidDataException(
                    "Schedule dates must not be null"
            );
        }

        if (!entity.getStartDateTime().isBefore(entity.getEndDateTime())) {
            throw new InvalidDataException("Invalid schedule time");
        }
    }

    private void validateRelations(Schedule entity) {
        if (entity.getGroup() == null ||
                entity.getTeacher() == null ||
                entity.getCourse() == null) {
            throw new InvalidDataException(
                    "Schedule relations must not be null"
            );
        }

        if (entity.getCourse().getTeacher() == null ||
                !Objects.equals(
                        entity.getTeacher().getId(),
                        entity.getCourse().getTeacher().getId()
                )) {
            throw new BusinessConflictException(
                    "Teacher does not teach this course"
            );
        }

        boolean groupAssigned = entity.getCourse().getGroups().stream()
                .anyMatch(group -> Objects.equals(
                        group.getId(),
                        entity.getGroup().getId()
                ));

        if (!groupAssigned) {
            throw new BusinessConflictException(
                    "Group is not assigned to this course"
            );
        }
    }

    private void validateConflicts(Schedule entity, Long excludeId) {
        if (scheduleRepository.existsTeacherConflict(
                entity.getTeacher().getId(),
                entity.getStartDateTime(),
                entity.getEndDateTime(),
                excludeId
        )) {
            throw new BusinessConflictException(
                    "Teacher already has a lesson at this time"
            );
        }

        if (scheduleRepository.existsGroupConflict(
                entity.getGroup().getId(),
                entity.getStartDateTime(),
                entity.getEndDateTime(),
                excludeId
        )) {
            throw new BusinessConflictException(
                    "Group already has a lesson at this time"
            );
        }
    }
}