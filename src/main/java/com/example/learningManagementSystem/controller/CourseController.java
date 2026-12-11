package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.annotation.ApiBadRequest;
import com.example.learningManagementSystem.annotation.ApiNotFound;
import com.example.learningManagementSystem.dto.request.CourseRequest;
import com.example.learningManagementSystem.dto.response.CourseResponse;
import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.mapper.CourseMapper;
import com.example.learningManagementSystem.service.CourseService;
import com.example.learningManagementSystem.dto.response.GroupResponse;
import com.example.learningManagementSystem.mapper.GroupMapper;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Courses", description = "Course management")
@RestController
@RequestMapping("/courses")
public class CourseController extends BaseController<
        Course,
        CourseRequest,
        CourseResponse
        > {

    private final GroupMapper groupMapper;
    private final CourseService courseService;

    public CourseController(
            CourseService courseService,
            CourseMapper courseMapper, GroupMapper groupMapper
    ) {
        super(courseService, courseMapper);
        this.courseService = courseService;
        this.groupMapper = groupMapper;
    }

    @Override
    protected Course createEntity(
            Course course,
            CourseRequest request
    ) {
        return courseService.createWithRelations(
                course,
                request.getTeacherId(),
                request.getGroupIds()
        );
    }

    @Override
    protected Course updateEntity(
            Long id,
            Course course,
            CourseRequest request
    ) {
        return courseService.updateWithRelations(
                id,
                course,
                request.getTeacherId(),
                request.getGroupIds()
        );
    }

    @Operation(summary = "Get course groups with pagination")
    @ApiResponse(responseCode = "200",
            description = "Course groups retrieved successfully")
    @ApiBadRequest
    @ApiNotFound
    @GetMapping("/{courseId}/groups")
    public Page<GroupResponse> getGroups(
            @PathVariable Long courseId,
            @ParameterObject
            @PageableDefault(size = 20, sort = "id") Pageable pageable
    ) {
        return courseService.getGroups(courseId, pageable)
                .map(groupMapper::toResponse);
    }

    @Operation(summary = "Add a group to a course")
    @ApiResponse(responseCode = "200",
            description = "Group added successfully")
    @ApiBadRequest
    @ApiNotFound
    @PostMapping("/{courseId}/groups/{groupId}")
    public CourseResponse addGroup(
            @PathVariable Long courseId,
            @PathVariable Long groupId
    ) {
        return mapper.toResponse(
                courseService.addGroup(courseId, groupId)
        );
    }
}