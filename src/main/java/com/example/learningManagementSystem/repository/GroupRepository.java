package com.example.learningManagementSystem.repository;

import com.example.learningManagementSystem.entity.Group;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface GroupRepository extends BaseRepository<Group> {

    Page<Group> findAllByStudents_Id(
            Long studentId,
            Pageable pageable
    );

    Page<Group> findAllByCourses_Id(
            Long courseId,
            Pageable pageable
    );
}