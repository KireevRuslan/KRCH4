package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.exception.DuplicateEntityException;
import com.example.learningManagementSystem.exception.EntityNotFoundException;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.repository.StudentRepository;
import com.example.learningManagementSystem.validator.GroupDuplicateChecker;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GroupService extends BaseServiceImpl<Group> {
    private final GroupDuplicateChecker groupDuplicateChecker;
    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;

    @Override
    public Group create(Group group) {
        groupDuplicateChecker.check(group);
        return super.create(group);
    }

    @Override
    public Group update(Long id, Group group) {
        groupDuplicateChecker.checkForUpdate(group, id);
        return super.update(id, group);
    }

    public Group addStudent(Long groupId, String studentNumber) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));

        Student student = studentRepository.findByStudentNumber(studentNumber)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));

        boolean alreadyExists = student.getGroups().stream()
                .anyMatch(g -> g.getId().equals(groupId));

        if (!alreadyExists) {
            student.getGroups().add(group);
            studentRepository.save(student);
        }

        return group;
    }

    public List<Student> getStudents(Long groupId) {
        groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));

        return studentRepository.findAllByGroups_Id(groupId);
    }



    public void removeStudent(Long groupId, String studentNumber) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));

        Student student = studentRepository.findByStudentNumber(studentNumber)
                .orElseThrow(() -> new EntityNotFoundException("Student not found"));

        boolean isMember = student.getGroups().stream()
                .anyMatch(g -> g.getId().equals(groupId));

        if (!isMember) {
            throw new EntityNotFoundException("Student is not in this group");
        }

        if (student.getGroups().size() <= 1) {
            throw new DuplicateEntityException("Student must belong to at least one group");
        }

        student.getGroups().removeIf(g -> g.getId().equals(groupId));

        studentRepository.save(student);
    }

    public GroupService(GroupRepository groupRepository, GroupDuplicateChecker groupDuplicateChecker, StudentRepository studentRepository) {
        super(groupRepository);
        this.groupDuplicateChecker = groupDuplicateChecker;
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
    }
}
