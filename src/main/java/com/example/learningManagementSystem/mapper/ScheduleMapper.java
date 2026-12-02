package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.ScheduleDto;
import com.example.learningManagementSystem.entity.Schedule;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Teacher;
import com.example.learningManagementSystem.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ScheduleMapper extends BaseMapper<Schedule, ScheduleDto> {

    @Override
    @Mapping(target = "groupId", source = "group")
    @Mapping(target = "teacherId", source = "teacher")
    @Mapping(target = "courseId", source = "course")
    ScheduleDto toDto(Schedule schedule);

    @Override
    @Mapping(target = "group", ignore = true)
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "course", ignore = true)
    Schedule toEntity(ScheduleDto scheduleDto);

    default Long map(Group group) {
        return group == null ? null : group.getId();
    }

    default Long map(Teacher teacher) {
        return teacher == null ? null : teacher.getId();
    }

    default Long map(Course course) {
        return course == null ? null : course.getId();
    }
}