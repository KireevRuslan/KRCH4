package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.annotation.ApiBadRequest;
import com.example.learningManagementSystem.dto.ScheduleDto;
import com.example.learningManagementSystem.entity.Schedule;
import com.example.learningManagementSystem.mapper.ScheduleMapper;
import com.example.learningManagementSystem.service.ScheduleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import com.example.learningManagementSystem.annotation.ApiNotFound;

@Tag(name = "Schedules", description = "Schedule management")
@RestController
@RequestMapping("/schedules")
public class ScheduleController extends BaseController<Schedule, ScheduleDto> {

    private final ScheduleService scheduleService;

    public ScheduleController(
            ScheduleService scheduleService,
            ScheduleMapper scheduleMapper
    ) {
        super(scheduleService, scheduleMapper);
        this.scheduleService = scheduleService;
    }

    @Operation(summary = "Get group schedule with pagination")
    @ApiResponse(responseCode = "200",
            description = "Group schedule retrieved successfully")
    @ApiBadRequest
    @ApiNotFound
    @GetMapping("/group/{groupId}")
    public Page<ScheduleDto> getByGroupId(
            @PathVariable Long groupId,
            @ParameterObject
            @PageableDefault(size = 20, sort = {"startDateTime", "id"})
            Pageable pageable
    ) {
        return scheduleService.getByGroupId(groupId, pageable)
                .map(mapper::toDto);
    }

    @Operation(summary = "Get teacher schedule with pagination")
    @ApiResponse(responseCode = "200",
            description = "Teacher schedule retrieved successfully")
    @ApiBadRequest
    @ApiNotFound
    @GetMapping("/teacher/{teacherId}")
    public Page<ScheduleDto> getByTeacherId(
            @PathVariable Long teacherId,
            @ParameterObject
            @PageableDefault(size = 20, sort = {"startDateTime", "id"})
            Pageable pageable
    ) {
        return scheduleService.getByTeacherId(teacherId, pageable)
                .map(mapper::toDto);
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