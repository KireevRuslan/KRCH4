
package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.exception.DuplicateEntityException;
import com.example.learningManagementSystem.exception.EntityNotFoundException;
import com.example.learningManagementSystem.repository.CourseRepository;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.repository.ScheduleRepository;
import com.example.learningManagementSystem.repository.StudentRepository;
import com.example.learningManagementSystem.validator.GroupDuplicateChecker;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class GroupService extends BaseServiceImpl<Group> {

    private final GroupDuplicateChecker groupDuplicateChecker;
    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;
    private final CourseRepository courseRepository;
    private final ScheduleRepository scheduleRepository;

    public GroupService(
            GroupRepository groupRepository,
            GroupDuplicateChecker groupDuplicateChecker,
            StudentRepository studentRepository,
            CourseRepository courseRepository, ScheduleRepository scheduleRepository
    ) {
        super(groupRepository);
        this.groupDuplicateChecker = groupDuplicateChecker;
        this.studentRepository = studentRepository;
        this.groupRepository = groupRepository;
        this.courseRepository = courseRepository;
        this.scheduleRepository = scheduleRepository;
    }

    @PersistenceContext
    private EntityManager entityManager;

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

    @Transactional
    public Group createWithRelations(
            Group group,
            List<Long> studentIds,
            List<Long> courseIds
    ) {
        List<Long> safeStudentIds = studentIds == null ? List.of() : studentIds;
        List<Long> safeCourseIds = courseIds == null ? List.of() : courseIds;

        List<Student> students = studentRepository.findAllById(safeStudentIds);

        if (students.size() != safeStudentIds.stream().distinct().count()) {
            throw new EntityNotFoundException("Student not found");
        }

        List<com.example.learningManagementSystem.entity.Course> courses =
                courseRepository.findAllById(safeCourseIds);

        if (courses.size() != safeCourseIds.stream().distinct().count()) {
            throw new EntityNotFoundException("Course not found");
        }

        Group savedGroup = create(group);

        for (Student student : students) {
            if (student.getGroups() == null) {
                student.setGroups(new ArrayList<>());
            }

            boolean alreadyExists = student.getGroups().stream()
                    .anyMatch(g -> g.getId().equals(savedGroup.getId()));

            if (!alreadyExists) {
                student.getGroups().add(savedGroup);
            }
        }

        for (com.example.learningManagementSystem.entity.Course course : courses) {
            if (course.getGroups() == null) {
                course.setGroups(new ArrayList<>());
            }

            boolean alreadyExists = course.getGroups().stream()
                    .anyMatch(g -> g.getId().equals(savedGroup.getId()));

            if (!alreadyExists) {
                course.getGroups().add(savedGroup);
            }
        }

        studentRepository.saveAll(students);
        courseRepository.saveAll(courses);

        entityManager.flush();
        entityManager.clear();

        return groupRepository.findById(savedGroup.getId())
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));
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
        groupRepository.findById(groupId)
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

    public Group addStudents(Long groupId, List<Long> studentIds) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));

        List<Student> students = studentRepository.findAllById(studentIds);

        if (students.size() != studentIds.stream().distinct().count()) {
            throw new EntityNotFoundException("Student not found");
        }

        for (Student student : students) {
            boolean alreadyExists = student.getGroups().stream()
                    .anyMatch(g -> g.getId().equals(groupId));

            if (!alreadyExists) {
                student.getGroups().add(group);
            }
        }

        studentRepository.saveAll(students);

        return group;
    }

    @Transactional
    public Group updateWithRelations(
            Long id,
            Group group,
            List<Long> studentIds,
            List<Long> courseIds
    ) {
        Group existingGroup = groupRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));

        List<Long> safeStudentIds = studentIds == null ? List.of() : studentIds;
        List<Long> safeCourseIds = courseIds == null ? List.of() : courseIds;

        List<Student> newStudents = studentRepository.findAllById(safeStudentIds);

        if (newStudents.size() != safeStudentIds.stream().distinct().count()) {
            throw new EntityNotFoundException("Student not found");
        }

        List<com.example.learningManagementSystem.entity.Course> newCourses =
                courseRepository.findAllById(safeCourseIds);

        if (newCourses.size() != safeCourseIds.stream().distinct().count()) {
            throw new EntityNotFoundException("Course not found");
        }

        List<Student> oldStudents = studentRepository.findAllByGroups_Id(id);

        for (Student student : oldStudents) {
            boolean willRemainInGroup = newStudents.stream()
                    .anyMatch(s -> s.getId().equals(student.getId()));

            if (!willRemainInGroup && student.getGroups().size() <= 1) {
                throw new DuplicateEntityException(
                        "Student must belong to at least one group"
                );
            }
        }

        for (Student student : oldStudents) {
            student.getGroups().removeIf(g -> g.getId().equals(id));
        }

        for (Student student : newStudents) {
            if (student.getGroups() == null) {
                student.setGroups(new ArrayList<>());
            }

            boolean alreadyExists = student.getGroups().stream()
                    .anyMatch(g -> g.getId().equals(id));

            if (!alreadyExists) {
                student.getGroups().add(existingGroup);
            }
        }

        List<com.example.learningManagementSystem.entity.Course> oldCourses =
                courseRepository.findAllByGroups_Id(id);

        for (com.example.learningManagementSystem.entity.Course course : oldCourses) {
            course.getGroups().removeIf(g -> g.getId().equals(id));
        }

        for (com.example.learningManagementSystem.entity.Course course : newCourses) {
            if (course.getGroups() == null) {
                course.setGroups(new ArrayList<>());
            }

            boolean alreadyExists = course.getGroups().stream()
                    .anyMatch(g -> g.getId().equals(id));

            if (!alreadyExists) {
                course.getGroups().add(existingGroup);
            }
        }

        existingGroup.updateFrom(group);

        studentRepository.saveAll(oldStudents);
        studentRepository.saveAll(newStudents);
        courseRepository.saveAll(oldCourses);
        courseRepository.saveAll(newCourses);

        groupRepository.save(existingGroup);

        entityManager.flush();
        entityManager.clear();

        return groupRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));

        if (scheduleRepository.existsByGroup_Id(id)) {
            throw new DuplicateEntityException(
                    "Cannot delete group because it has scheduled lessons"
            );
        }

        List<Student> students = studentRepository.findAllByGroups_Id(id);

        for (Student student : students) {
            if (student.getGroups().size() <= 1) {
                throw new DuplicateEntityException(
                        "Cannot delete group because a student would have no groups"
                );
            }
        }

        for (Student student : students) {
            student.getGroups().removeIf(g -> g.getId().equals(id));
        }

        List<com.example.learningManagementSystem.entity.Course> courses =
                courseRepository.findAllByGroups_Id(id);

        for (com.example.learningManagementSystem.entity.Course course : courses) {
            course.getGroups().removeIf(g -> g.getId().equals(id));
        }

        studentRepository.saveAll(students);
        courseRepository.saveAll(courses);

        groupRepository.delete(group);
    }
}
