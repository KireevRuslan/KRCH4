package com.example.learningManagementSystem.validator;

import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.exception.BusinessConflictException;
import com.example.learningManagementSystem.repository.ScheduleRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class GroupValidator implements EntityValidator<Group> {

    private final ScheduleRepository scheduleRepository;

    public GroupValidator(ScheduleRepository scheduleRepository) {
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public void validateUpdate(Group existing, Group updated) {
        validateStudentChanges(existing, updated);
        validateCourseChanges(existing.getId(), updated);
    }

    @Override
    public void validateDelete(Group entity) {
        if (scheduleRepository.existsByGroup_Id(entity.getId())) {
            throw new BusinessConflictException(
                    "Cannot delete group because it has scheduled lessons"
            );
        }

        for (Student student : entity.getStudents()) {
            validateStudentRemoval(student);
        }
    }

    public void validateStudentRemoval(Student student) {
        if (student.getGroups().size() <= 1) {
            throw new BusinessConflictException(
                    "Student must belong to at least one group"
            );
        }
    }

    private void validateStudentChanges(Group existing, Group updated) {
        Set<Long> newStudentIds = updated.getStudents().stream()
                .map(Student::getId)
                .collect(Collectors.toSet());

        for (Student student : existing.getStudents()) {
            if (!newStudentIds.contains(student.getId())) {
                validateStudentRemoval(student);
            }
        }
    }

    private void validateCourseChanges(Long id, Group entity) {
        List<Long> courseIds = entity.getCourses().stream()
                .map(Course::getId)
                .toList();

        boolean hasConflict = courseIds.isEmpty()
                ? scheduleRepository.existsByGroup_Id(id)
                : scheduleRepository.existsByGroup_IdAndCourse_IdNotIn(
                id, courseIds
        );

        if (hasConflict) {
            throw new BusinessConflictException(
                    "Cannot remove group from courses that have scheduled lessons"
            );
        }
    }
}