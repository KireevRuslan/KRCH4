package com.example.learningManagementSystem.validator;

import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.exception.BusinessConflictException;
import com.example.learningManagementSystem.exception.InvalidDataException;
import com.example.learningManagementSystem.repository.ScheduleRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CourseValidator implements EntityValidator<Course> {

    private final ScheduleRepository scheduleRepository;

    public CourseValidator(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public void validateCreate(Course entity) {
        validateTeacher(entity);
    }

    @Override
    public void validateUpdate(Course existing, Course updated) {
        validateTeacher(updated);
        validateTeacherChange(existing.getId(), updated);
        validateGroupChanges(existing.getId(), updated);
    }

    @Override
    public void validateDelete(Course entity) {
        if (scheduleRepository.existsByCourse_Id(entity.getId())) {
            throw new BusinessConflictException(
                    "Cannot delete course because it has scheduled lessons"
            );
        }
    }

    private void validateTeacher(Course entity) {
        if (entity.getTeacher() == null) {
            throw new InvalidDataException(
                    "Course must have a teacher"
            );
        }
    }

    private void validateTeacherChange(Long id, Course entity) {
        if (scheduleRepository.existsByCourse_IdAndTeacher_IdNot(
                id, entity.getTeacher().getId()
        )) {
            throw new BusinessConflictException(
                    "Cannot change teacher because the course has scheduled lessons with another teacher"
            );
        }
    }

    private void validateGroupChanges(Long id, Course entity) {
        List<Long> groupIds = entity.getGroups().stream()
                .map(Group::getId)
                .toList();

        boolean hasConflict = groupIds.isEmpty()
                ? scheduleRepository.existsByCourse_Id(id)
                : scheduleRepository.existsByCourse_IdAndGroup_IdNotIn(
                id, groupIds
        );

        if (hasConflict) {
            throw new BusinessConflictException(
                    "Cannot remove groups that have scheduled lessons"
            );
        }
    }
}