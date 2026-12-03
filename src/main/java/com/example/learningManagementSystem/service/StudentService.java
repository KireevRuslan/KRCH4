package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.repository.StudentRepository;
import com.example.learningManagementSystem.resolver.RelationResolver;
import com.example.learningManagementSystem.validator.StudentValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StudentService extends BaseServiceImpl<Student> {

    private final GroupRepository groupRepository;
    private final RelationResolver relationResolver;

    public StudentService(
            StudentRepository studentRepository,
            GroupRepository groupRepository,
            StudentValidator studentValidator,
            RelationResolver relationResolver
    ) {
        super(studentRepository, studentValidator);
        this.groupRepository = groupRepository;
        this.relationResolver = relationResolver;
    }

    @Transactional
    public Student createWithGroups(Student student, List<Long> groupIds) {
        student.setGroups(
                relationResolver.resolveAll(groupIds, groupRepository, "Group")
        );

        return create(student);
    }

    @Transactional
    public Student updateWithGroups(Long id, Student student, List<Long> groupIds) {
        student.setGroups(
                relationResolver.resolveAll(groupIds, groupRepository, "Group")
        );

        return update(id, student);
    }
}