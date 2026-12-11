package com.example.learningManagementSystem.validator;

import com.example.learningManagementSystem.entity.BaseEntity;

public interface EntityValidator<T extends BaseEntity> {

    default void validateCreate(T entity) {
    }

    default void validateUpdate(T existing, T updated) {
    }

    default void validateDelete(T entity) {
    }
}