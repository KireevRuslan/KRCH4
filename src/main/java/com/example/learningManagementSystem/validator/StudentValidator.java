package com.example.learningManagementSystem.validator;

import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.exception.DuplicateEntityException;
import org.springframework.stereotype.Component;

@Component
public class StudentValidator implements EntityValidator<Student> {

    @Override
    public void validateCreate(Student entity) {
        validateGroups(entity);
    }

    @Override
    public void validateUpdate(Long id, Student entity) {
        validateGroups(entity);
    }

    private void validateGroups(Student entity) {
        if (entity.getGroups() == null || entity.getGroups().isEmpty()) {
            throw new DuplicateEntityException(
                    "Student must belong to at least one group"
            );
        }
    }
}