package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.Teacher;
import com.example.learningManagementSystem.repository.TeacherRepository;
import com.example.learningManagementSystem.validator.TeacherValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TeacherService extends BaseServiceImpl<Teacher> {

    public TeacherService(
            TeacherRepository teacherRepository,
            TeacherValidator teacherValidator
    ) {
        super(teacherRepository, teacherValidator);
    }

    @Override
    @Transactional
    public Teacher create(Teacher teacher) {
        return super.create(teacher);
    }

    @Override
    @Transactional
    public Teacher update(Long id, Teacher teacher) {
        return super.update(id, teacher);
    }
}