package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.dto.ScheduleDto;
import com.example.learningManagementSystem.entity.Schedule;
import com.example.learningManagementSystem.mapper.ScheduleMapper;
import com.example.learningManagementSystem.service.ScheduleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedules")
public class ScheduleController extends BaseController<Schedule, ScheduleDto> {

    private final ScheduleService scheduleService;
    private final ScheduleMapper scheduleMapper;

    public ScheduleController(
            ScheduleService scheduleService,
            ScheduleMapper scheduleMapper
    ) {
        super(scheduleService, scheduleMapper);
        this.scheduleService = scheduleService;
        this.scheduleMapper = scheduleMapper;
    }

    @GetMapping("/group/{groupId}")
    public List<ScheduleDto> getByGroupId(@PathVariable Long groupId) {
        return scheduleService.getByGroupId(groupId)
                .stream()
                .map(scheduleMapper::toDto)
                .toList();
    }

    @GetMapping("/teacher/{teacherId}")
    public List<ScheduleDto> getByTeacherId(@PathVariable Long teacherId) {
        return scheduleService.getByTeacherId(teacherId)
                .stream()
                .map(scheduleMapper::toDto)
                .toList();
    }

    @Override
    protected Schedule createEntity(Schedule schedule, ScheduleDto scheduleDto) {
        return scheduleService.createWithRelations(
                schedule,
                scheduleDto.getGroupId(),
                scheduleDto.getTeacherId(),
                scheduleDto.getCourseId()
        );
    }

    @Override
    protected Schedule updateEntity(Long id, Schedule schedule, ScheduleDto scheduleDto) {
        return scheduleService.updateWithRelations(
                id,
                schedule,
                scheduleDto.getGroupId(),
                scheduleDto.getTeacherId(),
                scheduleDto.getCourseId()
        );
    }
}