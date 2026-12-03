package com.example.learningManagementSystem.validator;

import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.exception.DuplicateEntityException;
import com.example.learningManagementSystem.repository.ScheduleRepository;
import com.example.learningManagementSystem.repository.StudentRepository;
import org.springframework.stereotype.Component;

@Component
public class GroupValidator implements EntityValidator<Group> {

    private final ScheduleRepository scheduleRepository;
    private final StudentRepository studentRepository;

    public GroupValidator(
            ScheduleRepository scheduleRepository,
            StudentRepository studentRepository
    ) {
        this.scheduleRepository = scheduleRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public void validateDelete(Group entity) {
        if (scheduleRepository.existsByGroup_Id(entity.getId())) {
            throw new DuplicateEntityException(
                    "Cannot delete group because it has scheduled lessons"
            );
        }

        for (Student student : studentRepository.findAllByGroups_Id(entity.getId())) {
            if (student.getGroups().size() <= 1) {
                throw new DuplicateEntityException(
                        "Cannot delete group because a student would have no groups"
                );
            }
        }
    }
}