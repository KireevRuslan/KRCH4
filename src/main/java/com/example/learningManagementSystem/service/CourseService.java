package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.exception.EntityNotFoundException;
import com.example.learningManagementSystem.repository.CourseRepository;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.validator.CourseDuplicateChecker;
import org.springframework.stereotype.Service;

@Service
public class CourseService extends BaseServiceImpl<Course> {
    private final CourseDuplicateChecker courseDuplicateChecker;
    private final GroupRepository groupRepository;
    private final CourseRepository courseRepository;

    @Override
    public Course create(Course course) {
        courseDuplicateChecker.check(course);
        return super.create(course);
    }

    @Override
    public Course update(Long id, Course course) {
        courseDuplicateChecker.checkForUpdate(course, id);
        return super.update(id, course);
    }

    public Course addGroup(Long courseId, Long groupId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));

        boolean alreadyExists = course.getGroups().stream()
                .anyMatch(g -> g.getId().equals(groupId));

        if (!alreadyExists) {
            course.getGroups().add(group);
            courseRepository.save(course);
        }

        return course;
    }


    public CourseService(CourseRepository courseRepository, CourseDuplicateChecker courseDuplicateChecker, GroupRepository groupRepository) {
        super(courseRepository);
        this.courseDuplicateChecker = courseDuplicateChecker;
        this.groupRepository = groupRepository;
        this.courseRepository = courseRepository;
    }


}
