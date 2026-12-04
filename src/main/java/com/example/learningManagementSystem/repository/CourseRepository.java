package com.example.learningManagementSystem.repository;

import com.example.learningManagementSystem.entity.Course;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CourseRepository extends BaseRepository<Course> {

    boolean existsByTeacher_Id(Long teacherId);

    @Query("""
            SELECT g.id
            FROM Course c
            JOIN c.groups g
            WHERE c.id = :courseId
            """)
    List<Long> findGroupIdsByCourseId(
            @Param("courseId") Long courseId
    );
}