package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.StudentDto;
import com.example.learningManagementSystem.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentMapper extends BaseMapper<Student, StudentDto> {

    @Override
    @Mapping(target = "groupIds", source = "groups")
    StudentDto toDto(Student student);

    @Override
    @Mapping(target = "groups", ignore = true)
    Student toEntity(StudentDto studentDto);

}