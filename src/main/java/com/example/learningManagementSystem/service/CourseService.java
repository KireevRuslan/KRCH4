package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.repository.CourseRepository;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.repository.TeacherRepository;
import com.example.learningManagementSystem.resolver.RelationResolver;
import com.example.learningManagementSystem.validator.CourseValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService extends BaseServiceImpl<Course> {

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
        this.groupRepository = groupRepository;
        this.teacherRepository = teacherRepository;
        this.relationResolver = relationResolver;
    }

    @Transactional
    public Course createWithRelations(
            Course course,
            Long teacherId,
            List<Long> groupIds
    ) {
        resolveRelations(course, teacherId, groupIds);
        return create(course);
    }

    @Transactional
    public Course updateWithRelations(
            Long id,
            Course course,
            Long teacherId,
            List<Long> groupIds
    ) {
        resolveRelations(course, teacherId, groupIds);
        return update(id, course);
    }

    private void resolveRelations(
            Course course,
            Long teacherId,
            List<Long> groupIds
    ) {
        course.setTeacher(
                relationResolver.resolve(teacherId, teacherRepository, "Teacher")
        );

        course.setGroups(
                relationResolver.resolveAll(groupIds, groupRepository, "Group")
        );
    }

    @Transactional
    public Course addGroup(Long courseId, Long groupId) {
        Course course = getById(courseId);

        Group group = relationResolver.resolve(
                groupId, groupRepository, "Group"
        );

        boolean alreadyExists = course.getGroups().stream()
                .anyMatch(g -> g.getId().equals(groupId));

        if (!alreadyExists) {
            course.getGroups().add(group);
            group.getCourses().add(course);
        }

        return course;
    }
}