
package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.dto.GroupDto;
import com.example.learningManagementSystem.dto.StudentDto;
import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.mapper.GroupMapper;
import com.example.learningManagementSystem.mapper.StudentMapper;
import com.example.learningManagementSystem.service.GroupService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/groups")
public class GroupController extends BaseController<Group, GroupDto> {

    private final GroupService groupService;
    private final GroupMapper groupMapper;
    private final StudentMapper studentMapper;

    public GroupController(
            GroupService groupService,
            GroupMapper groupMapper,
            StudentMapper studentMapper
    ) {
        super(groupService, groupMapper);
        this.groupService = groupService;
        this.groupMapper = groupMapper;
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
    @PostMapping("/{groupId}/students/{studentNumber}")
    public GroupDto addStudent(
            @PathVariable Long groupId,
            @PathVariable String studentNumber
    ) {
        return groupMapper.toDto(
                groupService.addStudent(groupId, studentNumber)
        );
    }

    @GetMapping("/{groupId}/students")
    public List<StudentDto> getStudents(@PathVariable Long groupId) {
        return groupService.getStudents(groupId)
                .stream()
                .map(studentMapper::toDto)
                .toList();
    }

    @DeleteMapping("/{groupId}/students/{studentNumber}")
    public void removeStudent(
            @PathVariable Long groupId,
            @PathVariable String studentNumber
    ) {
        groupService.removeStudent(groupId, studentNumber);
    }
}
