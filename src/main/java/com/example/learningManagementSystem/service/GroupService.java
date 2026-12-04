package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.BaseEntity;
import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.exception.EntityNotFoundException;
import com.example.learningManagementSystem.repository.CourseRepository;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.repository.StudentRepository;
import com.example.learningManagementSystem.resolver.RelationResolver;
import com.example.learningManagementSystem.validator.GroupValidator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class GroupService extends BaseServiceImpl<Group> {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final GroupValidator groupValidator;
    private final RelationResolver relationResolver;

    public GroupService(
            GroupRepository groupRepository,
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            GroupValidator groupValidator,
            RelationResolver relationResolver
    ) {
        super(groupRepository, groupValidator);
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.groupValidator = groupValidator;
        this.relationResolver = relationResolver;
    }

    @Transactional
    public Group createWithRelations(
            Group group,
            List<Long> studentIds,
            List<Long> courseIds
    ) {
        List<Course> courses = relationResolver.resolveAllForUpdate(
                courseIds, courseRepository, "Course"
        );

        List<Student> students = relationResolver.resolveAllForUpdate(
                studentIds, studentRepository, "Student"
        );

        Group savedGroup = create(group);

        syncRelations(
                savedGroup,
                savedGroup.getStudents(),
                students,
                Student::getGroups
        );

        syncRelations(
                savedGroup,
                savedGroup.getCourses(),
                courses,
                Course::getGroups
        );

        return savedGroup;
    }

    @Transactional
    public Group updateWithRelations(
            Long id,
            Group group,
            List<Long> studentIds,
            List<Long> courseIds
    ) {
        Group existing = getByIdForUpdate(id);

        List<Course> courses = relationResolver.lockRelationChanges(
                existing.getCourses().stream()
                        .map(BaseEntity::getId)
                        .toList(),
                courseIds,
                courseRepository,
                "Course"
        );

        List<Student> students = relationResolver.lockRelationChanges(
                existing.getStudents().stream()
                        .map(BaseEntity::getId)
                        .toList(),
                studentIds,
                studentRepository,
                "Student"
        );

        group.setStudents(students);

        group.getCourses().clear();
        group.getCourses().addAll(courses);

        return updateLocked(existing, group);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Group existing = getByIdForUpdate(id);

        relationResolver.lockRelationChanges(
                existing.getCourses().stream()
                        .map(BaseEntity::getId)
                        .toList(),
                List.of(),
                courseRepository,
                "Course"
        );

        relationResolver.lockRelationChanges(
                existing.getStudents().stream()
                        .map(BaseEntity::getId)
                        .toList(),
                List.of(),
                studentRepository,
                "Student"
        );

        deleteLocked(existing);
    }

    @Override
    protected void beforeUpdate(Group existing, Group entity) {
        syncRelations(
                existing,
                existing.getStudents(),
                entity.getStudents(),
                Student::getGroups
        );

        syncRelations(
                existing,
                existing.getCourses(),
                entity.getCourses(),
                Course::getGroups
        );
    }

    @Override
    protected void beforeDelete(Group entity) {
        syncRelations(
                entity,
                entity.getStudents(),
                List.of(),
                Student::getGroups
        );

        syncRelations(
                entity,
                entity.getCourses(),
                List.of(),
                Course::getGroups
        );
    }

    @Transactional
    public Group addStudent(Long groupId, Long studentId) {
        Group group = getByIdForUpdate(groupId);

        Student student = relationResolver.resolveForUpdate(
                studentId, studentRepository, "Student"
        );

        link(
                group,
                group.getStudents(),
                student,
                Student::getGroups
        );

        return group;
    }

    @Transactional
    public void removeStudent(Long groupId, Long studentId) {
        Group group = getByIdForUpdate(groupId);

        Student student = relationResolver.resolveForUpdate(
                studentId, studentRepository, "Student"
        );

        boolean isMember = student.getGroups().stream()
                .anyMatch(g -> g.getId().equals(groupId));

        if (!isMember) {
            throw new EntityNotFoundException(
                    "Student is not in this group"
            );
        }

        groupValidator.validateStudentRemoval(student);

        unlink(
                group,
                group.getStudents(),
                student,
                Student::getGroups
        );
    }

    @Transactional(readOnly = true)
    public Page<Student> getStudents(
            Long groupId,
            Pageable pageable
    ) {
        relationResolver.requireExists(
                groupId, repository, "Group"
        );

        return studentRepository.findAllByGroups_Id(
                groupId, pageable
        );
    }

    private <T extends BaseEntity> void syncRelations(
            Group group,
            List<T> current,
            List<T> desired,
            Function<T, List<Group>> groupsGetter
    ) {
        Set<Long> desiredIds = desired.stream()
                .map(BaseEntity::getId)
                .collect(Collectors.toSet());

        Set<Long> currentIds = current.stream()
                .map(BaseEntity::getId)
                .collect(Collectors.toSet());

        for (T entity : new ArrayList<>(current)) {
            if (!desiredIds.contains(entity.getId())) {
                unlink(group, current, entity, groupsGetter);
            }
        }

        for (T entity : desired) {
            if (!currentIds.contains(entity.getId())) {
                link(group, current, entity, groupsGetter);
            }
        }
    }

    private <T extends BaseEntity> void link(
            Group group,
            List<T> relations,
            T entity,
            Function<T, List<Group>> groupsGetter
    ) {
        boolean relationExists = relations.stream()
                .anyMatch(e -> e.getId().equals(entity.getId()));

        if (!relationExists) {
            relations.add(entity);
        }

        List<Group> groups = groupsGetter.apply(entity);

        boolean groupExists = groups.stream()
                .anyMatch(g -> g.getId().equals(group.getId()));

        if (!groupExists) {
            groups.add(group);
        }
    }

    private <T extends BaseEntity> void unlink(
            Group group,
            List<T> relations,
            T entity,
            Function<T, List<Group>> groupsGetter
    ) {
        relations.removeIf(e -> e.getId().equals(entity.getId()));

        groupsGetter.apply(entity)
                .removeIf(g -> g.getId().equals(group.getId()));
    }
}