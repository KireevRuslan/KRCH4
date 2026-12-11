package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.repository.CourseRepository;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.repository.TeacherRepository;
import com.example.learningManagementSystem.resolver.RelationResolver;
import com.example.learningManagementSystem.validator.CourseValidator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService extends BaseServiceImpl<Course> {

    private final CourseRepository courseRepository;
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final RelationResolver relationResolver;

    public CourseService(
            CourseRepository courseRepository,
            GroupRepository groupRepository,
            TeacherRepository teacherRepository,
            CourseValidator courseValidator,
            RelationResolver relationResolver
    ) {
        super(courseRepository, courseValidator);
        this.courseRepository = courseRepository;
        this.groupRepository = groupRepository;
        this.teacherRepository = teacherRepository;
        this.relationResolver = relationResolver;
    }

    @Transactional(readOnly = true)
    public Page<Group> getGroups(
            Long courseId,
            Pageable pageable
    ) {
        relationResolver.requireExists(
                courseId, repository, "Course"
        );

        return groupRepository.findAllByCourses_Id(
                courseId, pageable
        );
    }

    @Transactional
    public Course createWithRelations(
            Course course,
            Long teacherId,
            List<Long> groupIds
    ) {
        course.setGroups(
                relationResolver.resolveAllForUpdate(
                        groupIds, groupRepository, "Group"
                )
        );

        resolveTeacher(course, teacherId);

        return create(course);
    }

    @Transactional
    public Course updateWithRelations(
            Long id,
            Course course,
            Long teacherId,
            List<Long> groupIds
    ) {
        List<Long> currentGroupIds =
                courseRepository.findGroupIdsByCourseId(id);

        List<Group> groups = relationResolver.lockRelationChanges(
                currentGroupIds,
                groupIds,
                groupRepository,
                "Group"
        );

        Course existing = relationResolver.lockAndVerifyRelations(
                id,
                currentGroupIds,
                courseRepository,
                courseRepository::findGroupIdsByCourseId,
                "Course"
        );

        course.setGroups(groups);

        resolveTeacher(course, teacherId);

        return updateLocked(existing, course);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        List<Long> currentGroupIds =
                courseRepository.findGroupIdsByCourseId(id);

        relationResolver.lockRelationChanges(
                currentGroupIds,
                List.of(),
                groupRepository,
                "Group"
        );

        Course existing = relationResolver.lockAndVerifyRelations(
                id,
                currentGroupIds,
                courseRepository,
                courseRepository::findGroupIdsByCourseId,
                "Course"
        );

        deleteLocked(existing);
    }

    @Transactional
    public Course addGroup(Long courseId, Long groupId) {
        Group group = relationResolver.resolveForUpdate(
                groupId, groupRepository, "Group"
        );

        Course course = getByIdForUpdate(courseId);

        boolean alreadyExists = course.getGroups().stream()
                .anyMatch(g -> g.getId().equals(groupId));

        if (!alreadyExists) {
            course.getGroups().add(group);
            group.getCourses().add(course);
        }

        return course;
    }

    private void resolveTeacher(Course course, Long teacherId) {
        course.setTeacher(
                relationResolver.resolveForUpdate(
                        teacherId,
                        teacherRepository,
                        "Teacher"
                )
        );
    }

}