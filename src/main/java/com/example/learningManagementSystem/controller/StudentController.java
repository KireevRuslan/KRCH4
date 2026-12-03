package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.dto.StudentDto;
import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.mapper.StudentMapper;
import com.example.learningManagementSystem.service.StudentService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Students", description = "Student management")
@RestController
@RequestMapping("/students")
public class StudentController extends BaseController<Student, StudentDto> {

    private final StudentService studentService;

    public StudentController(
            StudentService studentService,
            StudentMapper studentMapper
    ) {
        super(studentService, studentMapper);
        this.studentService = studentService;
    }

    @Override
    protected Student createEntity(Student student, StudentDto studentDto) {
        return studentService.createWithGroups(
                student,
                studentDto.getGroupIds()
        );
    }

    @Override
    protected Student updateEntity(Long id, Student student, StudentDto studentDto) {
        return studentService.updateWithGroups(
                id,
                student,
                studentDto.getGroupIds()
        );
    }
}