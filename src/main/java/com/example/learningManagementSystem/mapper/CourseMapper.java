package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.request.CourseRequest;
import com.example.learningManagementSystem.dto.response.CourseResponse;
import com.example.learningManagementSystem.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper extends BaseMapper<
        Course,
        CourseRequest,
        CourseResponse
        > {

    @Override
    @Mapping(target = "teacherId", source = "teacher")
    CourseResponse toResponse(Course course);

    @Override
    @Mapping(target = "teacher", ignore = true)
    @Mapping(target = "groups", ignore = true)
    Course toEntity(CourseRequest request);
}