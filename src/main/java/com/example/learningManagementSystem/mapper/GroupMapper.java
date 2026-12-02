package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.GroupDto;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GroupMapper extends BaseMapper<Group, GroupDto> {

    @Override
    @Mapping(target = "studentIds", source = "students")
    @Mapping(target = "courseIds", source = "courses")
    GroupDto toDto(Group group);

    @Override
    @Mapping(target = "students", ignore = true)
    @Mapping(target = "courses", ignore = true)
    Group toEntity(GroupDto groupDto);

    default Long map(Student student) {
        return student == null ? null : student.getId();
    }

    default Long map(Course course) {
        return course == null ? null : course.getId();
    }


}