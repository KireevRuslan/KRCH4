package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.BaseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BaseService<T extends BaseEntity> {

    T getById(Long id);

    Page<T> getAll(Pageable pageable);

    void deleteById(Long id);
}