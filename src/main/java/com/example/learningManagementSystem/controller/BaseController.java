package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.dto.BaseDto;
import com.example.learningManagementSystem.entity.BaseEntity;
import com.example.learningManagementSystem.mapper.BaseMapper;
import com.example.learningManagementSystem.service.BaseService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

public abstract class BaseController<E extends BaseEntity, D extends BaseDto> {

    protected final BaseService<E> service;
    protected final BaseMapper<E, D> mapper;

    protected BaseController(BaseService<E> service, BaseMapper<E, D> mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping("/{id}")
    public D getById(@PathVariable Long id) {
        return mapper.toDto(service.getById(id));
    }

    @GetMapping
    public Page<D> getAll(
            @PageableDefault(size = 20, sort = "id") Pageable pageable
    ) {
        return service.getAll(pageable)
                .map(mapper::toDto);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public D create(@Valid @RequestBody D dto) {
        E entity = mapper.toEntity(dto);
        return mapper.toDto(createEntity(entity, dto));
    }

    protected E createEntity(E entity, D dto) {
        return service.create(entity);
    }

    @PutMapping("/{id}")
    public D update(@PathVariable Long id, @Valid @RequestBody D dto) {
        E entity = mapper.toEntity(dto);
        return mapper.toDto(updateEntity(id, entity, dto));
    }

    protected E updateEntity(Long id, E entity, D dto) {
        return service.update(id, entity);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }
}