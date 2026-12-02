package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.CourseDto;
import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.entity.Teacher;
import com.example.learningManagementSystem.entity.Group;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper extends BaseMapper<Course, CourseDto> {

    @Override
    @Mapping(target = "teacherId", source = "teacher")
    @Mapping(target = "groupIds", source = "groups")
    CourseDto toDto(Course course);

    @Override
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "groups", ignore = true)
    Course toEntity(CourseDto courseDto);

    default Long map(Teacher teacher) {
        return teacher == null ? null : teacher.getId();
    }

    default Long map(Group group) {
        return group == null ? null : group.getId();
    }
}