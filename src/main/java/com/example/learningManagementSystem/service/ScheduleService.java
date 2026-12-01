package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Schedule;
import com.example.learningManagementSystem.repository.ScheduleRepository;
import com.example.learningManagementSystem.repository.TeacherRepository;
import com.example.learningManagementSystem.validator.ScheduleDuplicateChecker;
import org.springframework.stereotype.Service;
import com.example.learningManagementSystem.repository.GroupRepository;
import com.example.learningManagementSystem.exception.EntityNotFoundException;

import java.util.List;

@Service
public class ScheduleService extends BaseServiceImpl<Schedule> {
    private final ScheduleDuplicateChecker scheduleDuplicateChecker;
    private final ScheduleRepository scheduleRepository;
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;

    public ScheduleService(ScheduleRepository scheduleRepository, ScheduleDuplicateChecker scheduleDuplicateChecker, GroupRepository groupRepository, TeacherRepository teacherRepository) {
        super(scheduleRepository);
        this.scheduleDuplicateChecker = scheduleDuplicateChecker;
        this.scheduleRepository = scheduleRepository;
        this.groupRepository = groupRepository;
        this.teacherRepository = teacherRepository;
    }

    @Override
    public Schedule create(Schedule entity) {
        scheduleDuplicateChecker.check(entity);
        return super.create(entity);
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
