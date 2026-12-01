package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.dto.TeacherDto;
import com.example.learningManagementSystem.entity.Teacher;
import com.example.learningManagementSystem.mapper.TeacherMapper;
import com.example.learningManagementSystem.service.TeacherService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/teachers")
public class TeacherController extends BaseController<Teacher, TeacherDto> {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService, TeacherMapper teacherMapper) {
        super(teacherService, teacherMapper);
        this.teacherService = teacherService;
    }

    @GetMapping("/number/{teacherNumber}")
    public TeacherDto getByTeacherNumber(@PathVariable String teacherNumber) {
        return mapper.toDto(teacherService.getByTeacherNumber(teacherNumber));
    }
}