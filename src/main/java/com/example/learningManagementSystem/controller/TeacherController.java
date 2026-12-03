package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.dto.TeacherDto;
import com.example.learningManagementSystem.entity.Teacher;
import com.example.learningManagementSystem.mapper.TeacherMapper;
import com.example.learningManagementSystem.service.TeacherService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Teachers", description = "Teacher management")
@RestController
@RequestMapping("/teachers")
public class TeacherController extends BaseController<Teacher, TeacherDto> {

    public TeacherController(
            TeacherService teacherService,
            TeacherMapper teacherMapper
    ) {
        super(teacherService, teacherMapper);
    }
}