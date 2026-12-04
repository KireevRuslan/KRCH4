package com.example.learningManagementSystem.validator;

import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.exception.InvalidDataException;
import org.springframework.stereotype.Component;

@Component
public class StudentValidator implements EntityValidator<Student> {

    @Override
    public void validateCreate(Student entity) {
        validateGroups(entity);
    }

    @Override
    public void validateUpdate(Student existing, Student updated) {
        validateGroups(updated);
    }

    private void validateGroups(Student entity) {
        if (entity.getGroups() == null || entity.getGroups().isEmpty()) {
            throw new InvalidDataException(
                    "Student must belong to at least one group"
            );
        }
    }
}