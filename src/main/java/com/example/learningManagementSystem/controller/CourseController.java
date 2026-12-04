package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.annotation.ApiBadRequest;
import com.example.learningManagementSystem.annotation.ApiNotFound;
import com.example.learningManagementSystem.dto.CourseDto;
import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.mapper.CourseMapper;
import com.example.learningManagementSystem.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Courses", description = "Course management")
@RestController
@RequestMapping("/courses")
public class CourseController extends BaseController<Course, CourseDto> {

    private final CourseService courseService;

    public CourseController(
            CourseService courseService,
            CourseMapper courseMapper
    ) {
        super(courseService, courseMapper);
        this.courseService = courseService;
    }

    @Override
    protected Course createEntity(Course course, CourseDto courseDto) {
        return courseService.createWithRelations(
                course,
                courseDto.getTeacherId(),
                courseDto.getGroupIds()
        );
    }

    @Override
    protected Course updateEntity(Long id, Course course, CourseDto courseDto) {
        return courseService.updateWithRelations(
                id,
                course,
                courseDto.getTeacherId(),
                courseDto.getGroupIds()
        );
    }

    @Operation(summary = "Add a group to a course")
    @ApiResponse(responseCode = "200",
            description = "Group added successfully")
    @ApiBadRequest
    @ApiNotFound
    @PostMapping("/{courseId}/groups/{groupId}")
    public CourseDto addGroup(
            @PathVariable Long courseId,
            @PathVariable Long groupId
    ) {
        return mapper.toDto(
                courseService.addGroup(courseId, groupId)
        );
    }
}