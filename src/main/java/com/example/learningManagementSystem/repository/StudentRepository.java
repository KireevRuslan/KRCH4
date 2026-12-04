package com.example.learningManagementSystem.repository;

import com.example.learningManagementSystem.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepository extends BaseRepository<Student> {

    Page<Student> findAllByGroups_Id(Long groupId, Pageable pageable);

    @Query("""
            SELECT g.id
            FROM Student s
            JOIN s.groups g
            WHERE s.id = :studentId
            """)
    List<Long> findGroupIdsByStudentId(
            @Param("studentId") Long studentId
    );
}