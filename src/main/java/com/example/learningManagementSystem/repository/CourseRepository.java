package com.example.learningManagementSystem.repository;

import com.example.learningManagementSystem.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {

    boolean existsByTeacher_Id(Long teacherId);

    List<Course> findAllByGroups_Id(Long groupId);
}
