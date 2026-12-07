package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.dto.TeacherDto;
import com.example.learningManagementSystem.entity.Teacher;
import com.example.learningManagementSystem.mapper.TeacherMapper;
import com.example.learningManagementSystem.service.TeacherService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teachers")
@Tag(name = "Teachers", description = "Teacher management")
public class TeacherController extends BaseController<Teacher, TeacherDto> {

    private final TeacherService teacherService;

    public TeacherController(
            TeacherService teacherService,
            TeacherMapper teacherMapper
    ) {
        super(teacherService, teacherMapper);
        this.teacherService = teacherService;
    }

    @Override
    protected Teacher createEntity(Teacher entity, TeacherDto dto) {
        return teacherService.create(entity);
    }

    @Override
    protected Teacher updateEntity(
            Long id,
            Teacher entity,
            TeacherDto dto
    ) {
        return teacherService.update(id, entity);
    }
}