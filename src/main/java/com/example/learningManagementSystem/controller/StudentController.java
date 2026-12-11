package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.dto.request.StudentRequest;
import com.example.learningManagementSystem.dto.response.StudentResponse;
import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.mapper.StudentMapper;
import com.example.learningManagementSystem.service.StudentService;
import com.example.learningManagementSystem.annotation.ApiBadRequest;
import com.example.learningManagementSystem.annotation.ApiNotFound;
import com.example.learningManagementSystem.dto.response.GroupResponse;
import com.example.learningManagementSystem.mapper.GroupMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
@Tag(name = "Students", description = "Student management")
public class StudentController extends BaseController<
        Student,
        StudentRequest,
        StudentResponse
        > {

    private final GroupMapper groupMapper;
    private final StudentService studentService;

    public StudentController(
            StudentService studentService,
            StudentMapper studentMapper,
            GroupMapper groupMapper
    ) {
        super(studentService, studentMapper);
        this.studentService = studentService;
        this.groupMapper = groupMapper;
    }

    @Override
    protected Student createEntity(
            Student entity,
            StudentRequest request
    ) {
        return studentService.createWithGroups(
                entity,
                request.getGroupIds()
        );
    }

    @Operation(summary = "Get student groups with pagination")
    @ApiResponse(responseCode = "200",
            description = "Student groups retrieved successfully")
    @ApiBadRequest
    @ApiNotFound
    @GetMapping("/{studentId}/groups")
    public Page<GroupResponse> getGroups(
            @PathVariable Long studentId,
            @ParameterObject
            @PageableDefault(size = 20, sort = "id") Pageable pageable
    ) {
        return studentService.getGroups(studentId, pageable)
                .map(groupMapper::toResponse);
    }

    @Override
    protected Student updateEntity(
            Long id,
            Student entity,
            StudentRequest request
    ) {
        return studentService.updateWithGroups(
                id,
                entity,
                request.getGroupIds()
        );
    }
}