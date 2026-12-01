package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.TeacherDto;
import com.example.learningManagementSystem.entity.Teacher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    TeacherDto toDto(Teacher teacher);

    Teacher toEntity(TeacherDto teacherDto);
}