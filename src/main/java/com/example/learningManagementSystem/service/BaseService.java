package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.BaseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BaseService<T extends BaseEntity> {
    T getById(Long id);


    T create(T entity);


    Page<T> getAll(Pageable pageable);

    T update(Long id, T entity);


    void deleteById(Long id);

}
