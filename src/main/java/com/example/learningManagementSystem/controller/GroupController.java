package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.entity.Group;
import com.example.learningManagementSystem.entity.Student;
import com.example.learningManagementSystem.service.GroupService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/groups")
public class GroupController extends BaseController<Group> {

    private final GroupService groupService;

    @PostMapping("/{groupId}/students/{studentNumber}")
    public Group addStudent(
            @PathVariable Long groupId,
            @PathVariable String studentNumber
    ) {
        return groupService.addStudent(groupId, studentNumber);
    }


    @GetMapping("/{groupId}/students")
    public List<Student> getStudents(@PathVariable Long groupId) {
        return groupService.getStudents(groupId);
    }

    @DeleteMapping("/{groupId}/students/{studentNumber}")
    public void removeStudent(
            @PathVariable Long groupId,
            @PathVariable String studentNumber
    ) {
        groupService.removeStudent(groupId, studentNumber);
    }

    public GroupController(GroupService groupService) {
        super(groupService);
        this.groupService = groupService;

    }
}
