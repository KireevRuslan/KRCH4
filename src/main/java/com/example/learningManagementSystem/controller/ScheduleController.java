package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.entity.Schedule;
import com.example.learningManagementSystem.service.ScheduleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedules")
public class ScheduleController extends BaseController<Schedule> {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        super(scheduleService);
        this.scheduleService = scheduleService;
    }

    @GetMapping("/group/{groupId}")
    public List<Schedule> getByGroupId(@PathVariable Long groupId) {
        return scheduleService.getByGroupId(groupId);
    }
}