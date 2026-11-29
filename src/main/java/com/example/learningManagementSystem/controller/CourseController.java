package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.entity.Course;
import com.example.learningManagementSystem.service.CourseService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/courses")
public class CourseController extends BaseController<Course> {
    private final CourseService courseService;
    public CourseController(CourseService courseService) {
        super(courseService);
        this.courseService = courseService;
    }

    @PostMapping("/{courseId}/groups/{groupId}")
    public Course addGroup(
            @PathVariable Long courseId,
            @PathVariable Long groupId
    ) {
        return courseService.addGroup(courseId, groupId);
    }
}
