package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.annotation.ApiBadRequest;
import com.example.learningManagementSystem.annotation.ApiConflict;
import com.example.learningManagementSystem.annotation.ApiNotFound;
import com.example.learningManagementSystem.dto.BaseDto;
import com.example.learningManagementSystem.entity.BaseEntity;
import com.example.learningManagementSystem.mapper.BaseMapper;
import com.example.learningManagementSystem.service.BaseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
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

    @Operation(summary = "Get entity by ID")
    @ApiResponse(responseCode = "200",
            description = "Entity found")
    @ApiBadRequest
    @ApiNotFound
    @GetMapping("/{id}")
    public D getById(@PathVariable Long id) {
        return mapper.toDto(service.getById(id));
    }

    @Operation(summary = "Get all entities with pagination")
    @ApiResponse(responseCode = "200",
            description = "Entities retrieved successfully")
    @GetMapping
    public Page<D> getAll(
            @ParameterObject
            @PageableDefault(size = 20, sort = "id") Pageable pageable
    ) {
        return service.getAll(pageable)
                .map(mapper::toDto);
    }

    @Operation(summary = "Create a new entity")
    @ApiResponse(responseCode = "201",
            description = "Entity created successfully")
    @ApiBadRequest
    @ApiNotFound
    @ApiConflict
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public D create(@Valid @RequestBody D dto) {
        E entity = mapper.toEntity(dto);
        return mapper.toDto(createEntity(entity, dto));
    }

    protected E createEntity(E entity, D dto) {
        return service.create(entity);
    }

    @Operation(summary = "Update an existing entity")
    @ApiResponse(responseCode = "200",
            description = "Entity updated successfully")
    @ApiBadRequest
    @ApiNotFound
    @ApiConflict
    @PutMapping("/{id}")
    public D update(@PathVariable Long id, @Valid @RequestBody D dto) {
        E entity = mapper.toEntity(dto);
        return mapper.toDto(updateEntity(id, entity, dto));
    }

    protected E updateEntity(Long id, E entity, D dto) {
        return service.update(id, entity);
    }

    @Operation(summary = "Delete entity by ID")
    @ApiResponse(responseCode = "204",
            description = "Entity deleted successfully",
            content = @Content)
    @ApiBadRequest
    @ApiNotFound
    @ApiConflict
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }
}