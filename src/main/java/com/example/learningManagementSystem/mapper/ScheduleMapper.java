package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.request.ScheduleRequest;
import com.example.learningManagementSystem.dto.response.ScheduleResponse;
import com.example.learningManagementSystem.entity.Schedule;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ScheduleMapper extends BaseMapper<
        Schedule,
        ScheduleRequest,
        ScheduleResponse
        > {

    @Override
    @Mapping(target = "groupId", source = "group")
    @Mapping(target = "teacherId", source = "teacher")
    @Mapping(target = "courseId", source = "course")
    ScheduleResponse toResponse(Schedule schedule);

    @Override
    @Mapping(target = "group", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    Schedule toEntity(ScheduleRequest request);
}