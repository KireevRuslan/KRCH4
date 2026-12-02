
package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Schedule;
import com.example.learningManagementSystem.entity.Teacher;
import com.example.learningManagementSystem.exception.EntityNotFoundException;
import com.example.learningManagementSystem.repository.CourseRepository;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.repository.ScheduleRepository;
import com.example.learningManagementSystem.repository.TeacherRepository;
import com.example.learningManagementSystem.validator.ScheduleDuplicateChecker;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ScheduleService extends BaseServiceImpl<Schedule> {

    private final ScheduleDuplicateChecker scheduleDuplicateChecker;
    private final ScheduleRepository scheduleRepository;
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;

    public ScheduleService(
            ScheduleRepository scheduleRepository,
            ScheduleDuplicateChecker scheduleDuplicateChecker,
            GroupRepository groupRepository,
            TeacherRepository teacherRepository,
            CourseRepository courseRepository
    ) {
        super(scheduleRepository);
        this.scheduleDuplicateChecker = scheduleDuplicateChecker;
        this.scheduleRepository = scheduleRepository;
        this.groupRepository = groupRepository;
        this.teacherRepository = teacherRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public Schedule create(Schedule entity) {
        scheduleDuplicateChecker.check(entity);
        return super.create(entity);
    }

    @Transactional
    public Schedule createWithRelations(
            Schedule schedule,
            Long groupId,
            Long teacherId,
            Long courseId
    ) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));

        Teacher teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException("Course not found"));

        schedule.setGroup(group);
        schedule.setTeacher(teacher);
        schedule.setCourse(course);

        return create(schedule);
    }

    @Override
    public Schedule update(Long id, Schedule entity) {
        scheduleDuplicateChecker.checkForUpdate(entity, id);
        return super.update(id, entity);
    }

    public List<Schedule> getByGroupId(Long groupId) {
        groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Group not found"));

        return scheduleRepository.findAllByGroup_Id(groupId);
    }

    public List<Schedule> getByTeacherId(Long teacherId) {
        teacherRepository.findById(teacherId)
                .orElseThrow(() -> new EntityNotFoundException("Teacher not found"));

        return scheduleRepository.findAllByTeacher_Id(teacherId);
    }
}
