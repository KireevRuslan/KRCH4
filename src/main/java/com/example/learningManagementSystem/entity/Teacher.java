package com.example.learningManagementSystem.entity;

import com.example.learningManagementSystem.service.UpdatableEntity;
import jakarta.persistence.Entity;

@Entity
public class Teacher extends PersonEntity
        implements UpdatableEntity<Teacher> {

    public Teacher() {
    }

    @Override
    public void updateFrom(Teacher source) {
        updatePersonFrom(source);
    }
}