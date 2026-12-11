package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.request.StudentRequest;
import com.example.learningManagementSystem.dto.response.StudentResponse;
import com.example.learningManagementSystem.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentMapper extends BaseMapper<
        Student,
        StudentRequest,
        StudentResponse
        > {

    @Override
    @Mapping(target = "groups", ignore = true)
    Student toEntity(StudentRequest request);
}