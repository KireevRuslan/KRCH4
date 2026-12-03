package com.example.learningManagementSystem.repository;

import com.example.learningManagementSystem.entity.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface ScheduleRepository extends JpaRepository<Schedule, Long> {

    @Query("""
            SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
            FROM Schedule s
            WHERE s.teacher.id = :teacherId
            AND s.startDateTime < :end
            AND s.endDateTime > :start
            AND (:excludeId IS NULL OR s.id <> :excludeId)
            """)
    boolean existsTeacherConflict(
            @Param("teacherId") Long teacherId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            @Param("excludeId") Long excludeId
    );

    @Query("""
            SELECT CASE WHEN COUNT(s) > 0 THEN true ELSE false END
            FROM Schedule s
            WHERE s.group.id = :groupId
            AND s.startDateTime < :end
            AND s.endDateTime > :start
            AND (:excludeId IS NULL OR s.id <> :excludeId)
            """)
    boolean existsGroupConflict(
            @Param("groupId") Long groupId,
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end,
            @Param("excludeId") Long excludeId
    );

    @Modifying
    @Query("""
            DELETE FROM Schedule s
            WHERE s.endDateTime < :threshold
            """)
    int deleteOldSchedules(@Param("threshold") LocalDateTime threshold);

    boolean existsByTeacher_Id(Long teacherId);

    boolean existsByCourse_Id(Long courseId);

    boolean existsByGroup_Id(Long groupId);

    Page<Schedule> findAllByGroup_Id(Long groupId, Pageable pageable);

    Page<Schedule> findAllByTeacher_Id(Long teacherId, Pageable pageable);

    boolean existsByCourse_IdAndTeacher_IdNot(
            Long courseId,
            Long teacherId
    );

    boolean existsByCourse_IdAndGroup_IdNotIn(
            Long courseId,
            List<Long> groupIds
    );

    boolean existsByGroup_IdAndCourse_IdNotIn(
            Long groupId,
            List<Long> courseIds
    );
}