package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.repository.StudentRepository;
import com.example.learningManagementSystem.resolver.RelationResolver;
import com.example.learningManagementSystem.validator.StudentValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class StudentService extends BaseServiceImpl<Student> {

    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;
    private final RelationResolver relationResolver;

    public StudentService(
            StudentRepository studentRepository,
            GroupRepository groupRepository,
            StudentValidator studentValidator,
            RelationResolver relationResolver
    ) {
        super(studentRepository, studentValidator);
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
        this.relationResolver = relationResolver;
    }

    @Transactional
    public Student createWithGroups(
            Student student,
            List<Long> groupIds
    ) {
        student.setGroups(
                relationResolver.resolveAllForUpdate(
                        groupIds, groupRepository, "Group"
                )
        );

        return create(student);
    }

    @Transactional
    public Student updateWithGroups(
            Long id,
            Student student,
            List<Long> groupIds
    ) {
        List<Long> currentGroupIds =
                studentRepository.findGroupIdsByStudentId(id);

        List<Group> groups = relationResolver.lockRelationChanges(
                currentGroupIds,
                groupIds,
                groupRepository,
                "Group"
        );

        Student existing = relationResolver.lockAndVerifyRelations(
                id,
                currentGroupIds,
                studentRepository,
                studentRepository::findGroupIdsByStudentId,
                "Student"
        );

        student.setGroups(groups);

        return updateLocked(existing, student);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        List<Long> currentGroupIds =
                studentRepository.findGroupIdsByStudentId(id);

        relationResolver.lockRelationChanges(
                currentGroupIds,
                List.of(),
                groupRepository,
                "Group"
        );

        Student existing = relationResolver.lockAndVerifyRelations(
                id,
                currentGroupIds,
                studentRepository,
                studentRepository::findGroupIdsByStudentId,
                "Student"
        );

        deleteLocked(existing);
    }

    @Transactional(readOnly = true)
    public Page<Group> getGroups(
            Long studentId,
            Pageable pageable
    ) {
        relationResolver.requireExists(
                studentId, repository, "Student"
        );

        return groupRepository.findAllByStudents_Id(
                studentId, pageable
        );
    }

}