package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.annotation.ApiBadRequest;
import com.example.learningManagementSystem.annotation.ApiConflict;
import com.example.learningManagementSystem.annotation.ApiNotFound;
import com.example.learningManagementSystem.dto.GroupDto;
import com.example.learningManagementSystem.dto.StudentDto;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.mapper.GroupMapper;
import com.example.learningManagementSystem.mapper.StudentMapper;
import com.example.learningManagementSystem.service.GroupService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Groups", description = "Group management")
@RestController
@RequestMapping("/groups")
public class GroupController extends BaseController<Group, GroupDto> {

    private final GroupService groupService;
    private final StudentMapper studentMapper;

    public GroupController(
            GroupService groupService,
            GroupMapper groupMapper,
            StudentMapper studentMapper
    ) {
        super(groupService, groupMapper);
        this.groupService = groupService;
        this.studentMapper = studentMapper;
    }

    @Override
    protected Group createEntity(Group group, GroupDto groupDto) {
        return groupService.createWithRelations(
                group,
                groupDto.getStudentIds(),
                groupDto.getCourseIds()
        );
    }

    @Override
    protected Group updateEntity(Long id, Group group, GroupDto groupDto) {
        return groupService.updateWithRelations(
                id,
                group,
                groupDto.getStudentIds(),
                groupDto.getCourseIds()
        );
    }

    @Operation(summary = "Add a student to a group")
    @ApiResponse(responseCode = "200",
            description = "Student added successfully")
    @ApiBadRequest
    @ApiNotFound
    @PostMapping("/{groupId}/students/{studentId}")
    public GroupDto addStudent(
            @PathVariable Long groupId,
            @PathVariable Long studentId
    ) {
        return mapper.toDto(
                groupService.addStudent(groupId, studentId)
        );
    }

    @Operation(summary = "Get group students with pagination")
    @ApiResponse(responseCode = "200",
            description = "Group students retrieved successfully")
    @ApiBadRequest
    @ApiNotFound
    @GetMapping("/{groupId}/students")
    public Page<StudentDto> getStudents(
            @PathVariable Long groupId,
            @ParameterObject
            @PageableDefault(size = 20, sort = "id") Pageable pageable
    ) {
        return groupService.getStudents(groupId, pageable)
                .map(studentMapper::toDto);
    }

    @Operation(summary = "Remove a student from a group")
    @ApiResponse(responseCode = "204",
            description = "Student removed successfully",
            content = @Content)
    @ApiBadRequest
    @ApiNotFound
    @ApiConflict
    @DeleteMapping("/{groupId}/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeStudent(
            @PathVariable Long groupId,
            @PathVariable Long studentId
    ) {
        groupService.removeStudent(groupId, studentId);
    }
}