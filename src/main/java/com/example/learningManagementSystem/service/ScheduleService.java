package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Schedule;
import com.example.learningManagementSystem.repository.CourseRepository;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.repository.ScheduleRepository;
import com.example.learningManagementSystem.repository.TeacherRepository;
import com.example.learningManagementSystem.resolver.RelationResolver;
import com.example.learningManagementSystem.validator.ScheduleValidator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class ScheduleService extends BaseServiceImpl<Schedule> {

    private final ScheduleRepository scheduleRepository;
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;
    private final RelationResolver relationResolver;

    public ScheduleService(
            ScheduleRepository scheduleRepository,
            GroupRepository groupRepository,
            TeacherRepository teacherRepository,
            CourseRepository courseRepository,
            ScheduleValidator scheduleValidator,
            RelationResolver relationResolver
    ) {
        super(scheduleRepository, scheduleValidator);
        this.scheduleRepository = scheduleRepository;
        this.groupRepository = groupRepository;
        this.teacherRepository = teacherRepository;
        this.courseRepository = courseRepository;
        this.relationResolver = relationResolver;
    }

    @Transactional
    public Schedule createWithRelations(
            Schedule schedule,
            Long groupId,
            Long teacherId,
            Long courseId
    ) {
        resolveRelations(schedule, groupId, teacherId, courseId);
        return create(schedule);
    }

    @Transactional
    public Schedule updateWithRelations(
            Long id,
            Schedule schedule,
            Long groupId,
            Long teacherId,
            Long courseId
    ) {
        resolveRelations(schedule, groupId, teacherId, courseId);
        return update(id, schedule);
    }

    private void resolveRelations(
            Schedule schedule,
            Long groupId,
            Long teacherId,
            Long courseId
    ) {
        schedule.setGroup(
                relationResolver.resolveForUpdate(
                        groupId, groupRepository, "Group"
                )
        );

        schedule.setCourse(
                relationResolver.resolveForUpdate(
                        courseId, courseRepository, "Course"
                )
        );

        schedule.setTeacher(
                relationResolver.resolveForUpdate(
                        teacherId, teacherRepository, "Teacher"
                )
        );
    }

    @Transactional(readOnly = true)
    public Page<Schedule> getByGroupId(Long groupId, Pageable pageable) {
        relationResolver.requireExists(
                groupId, groupRepository, "Group"
        );

        return scheduleRepository.findAllByGroup_Id(groupId, pageable);
    }

    @Transactional(readOnly = true)
    public Page<Schedule> getByTeacherId(Long teacherId, Pageable pageable) {
        relationResolver.requireExists(
                teacherId, teacherRepository, "Teacher"
        );

        return scheduleRepository.findAllByTeacher_Id(teacherId, pageable);
    }

    @Transactional
    public int deleteOldSchedules() {
        LocalDateTime threshold = LocalDateTime.now().minusYears(1);
        return scheduleRepository.deleteOldSchedules(threshold);
    }
}