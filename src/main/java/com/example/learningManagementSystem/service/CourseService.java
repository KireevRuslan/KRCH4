
package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Teacher;
import com.example.learningManagementSystem.exception.EntityNotFoundException;
import com.example.learningManagementSystem.repository.CourseRepository;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.repository.TeacherRepository;
import com.example.learningManagementSystem.validator.CourseDuplicateChecker;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService extends BaseServiceImpl<Course> {

    private final CourseDuplicateChecker courseDuplicateChecker;
    private final GroupRepository groupRepository;
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public CourseService(
            CourseRepository courseRepository,
            CourseDuplicateChecker courseDuplicateChecker,
            GroupRepository groupRepository,
            TeacherRepository teacherRepository
    ) {
        super(courseRepository);
        this.courseDuplicateChecker = courseDuplicateChecker;
        this.groupRepository = groupRepository;
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
    }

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

    @Transactional
    public Course createWithRelations(
            Course course,
            Long teacherId,
            List<Long> groupIds
    ) {
        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));

        List<Long> safeGroupIds = groupIds == null ? List.of() : groupIds;

        List<Group> groups = groupRepository.findAllById(safeGroupIds);

        if (groups.size() != safeGroupIds.stream().distinct().count()) {
            throw new EntityNotFoundException("Group not found");
        }

        course.setTeacher(teacher);
        course.setGroups(groups);

        return create(course);
    }

    @Transactional
    public Course updateWithRelations(
            Long id,
            Course course,
            Long teacherId,
            List<Long> groupIds
    ) {
        Course existingCourse = courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));

        List<Long> safeGroupIds = groupIds == null ? List.of() : groupIds;

        List<Group> groups = groupRepository.findAllById(safeGroupIds);

        if (groups.size() != safeGroupIds.stream().distinct().count()) {
            throw new EntityNotFoundException("Group not found");
        }

        existingCourse.setName(course.getName());
        existingCourse.setDescription(course.getDescription());
        existingCourse.setTeacher(teacher);
        existingCourse.setGroups(groups);

        return update(id, existingCourse);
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
}
