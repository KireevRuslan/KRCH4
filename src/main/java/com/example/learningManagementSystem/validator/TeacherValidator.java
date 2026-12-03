package com.example.learningManagementSystem.validator;

import com.example.learningManagementSystem.entity.Teacher;
import com.example.learningManagementSystem.exception.BusinessConflictException;
import com.example.learningManagementSystem.repository.CourseRepository;
import com.example.learningManagementSystem.repository.ScheduleRepository;
import org.springframework.stereotype.Component;

@Component
public class TeacherValidator implements EntityValidator<Teacher> {

    private final CourseRepository courseRepository;
    private final ScheduleRepository scheduleRepository;

    public TeacherValidator(
            CourseRepository courseRepository,
            ScheduleRepository scheduleRepository
    ) {
        this.courseRepository = courseRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @Override
    public void validateDelete(Teacher entity) {
        if (courseRepository.existsByTeacher_Id(entity.getId())) {
            throw new BusinessConflictException(
                    "Cannot delete teacher because they teach courses"
            );
        }

        if (scheduleRepository.existsByTeacher_Id(entity.getId())) {
            throw new BusinessConflictException(
                    "Cannot delete teacher because they have scheduled lessons"
            );
        }
    }
}