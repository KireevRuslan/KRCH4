package com.example.learningManagementSystem.service;

import com.example.learningManagementSystem.entity.BaseEntity;
import com.example.learningManagementSystem.exception.EntityNotFoundException;
import com.example.learningManagementSystem.repository.BaseRepository;
import com.example.learningManagementSystem.validator.EntityValidator;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

public abstract class BaseServiceImpl<T extends BaseEntity & UpdatableEntity<T>>
        implements BaseService<T> {

    protected final BaseRepository<T> repository;
    protected final EntityValidator<T> validator;

    protected BaseServiceImpl(
            BaseRepository<T> repository,
            EntityValidator<T> validator
    ) {
        this.repository = repository;
        this.validator = validator;
    }

    @Override
    @Transactional(readOnly = true)
    public T getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Entity not found"));
    }

    protected T getByIdForUpdate(Long id) {
        return repository.findByIdForUpdate(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Entity not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<T> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    @Transactional
    public T create(T entity) {
        validator.validateCreate(entity);
        return repository.save(entity);
    }

    @Override
    @Transactional
    public T update(Long id, T entity) {
        T existing = getByIdForUpdate(id);

        return updateLocked(existing, entity);
    }

    protected T updateLocked(T existing, T entity) {
        validator.validateUpdate(existing, entity);

        beforeUpdate(existing, entity);

        existing.updateFrom(entity);

        return repository.save(existing);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        T entity = getByIdForUpdate(id);

        deleteLocked(entity);
    }

    protected void deleteLocked(T entity) {
        validator.validateDelete(entity);

        beforeDelete(entity);

        repository.delete(entity);
    }

    protected void beforeDelete(T entity) {
    }

    protected void beforeUpdate(T existing, T entity) {
    }
}