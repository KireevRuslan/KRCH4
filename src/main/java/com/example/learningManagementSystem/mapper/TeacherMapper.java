package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.request.TeacherRequest;
import com.example.learningManagementSystem.dto.response.TeacherResponse;
import com.example.learningManagementSystem.entity.Teacher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper extends BaseMapper<
        Teacher,
        TeacherRequest,
        TeacherResponse
        > {
}