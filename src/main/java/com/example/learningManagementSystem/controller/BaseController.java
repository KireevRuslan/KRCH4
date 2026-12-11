package com.example.learningManagementSystem.controller;

import com.example.learningManagementSystem.annotation.ApiBadRequest;
import com.example.learningManagementSystem.annotation.ApiConflict;
import com.example.learningManagementSystem.annotation.ApiNotFound;
import com.example.learningManagementSystem.dto.response.BaseResponse;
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

public abstract class BaseController<
        E extends BaseEntity,
        REQ,
        RES extends BaseResponse
        > {

    protected final BaseService<E> service;
    protected final BaseMapper<E, REQ, RES> mapper;

    protected BaseController(
            BaseService<E> service,
            BaseMapper<E, REQ, RES> mapper
    ) {
        this.service = service;
        this.mapper = mapper;
    }

    @Operation(summary = "Get entity by ID")
    @ApiResponse(responseCode = "200",
            description = "Entity found")
    @ApiBadRequest
    @ApiNotFound
    @GetMapping("/{id}")
    public RES getById(@PathVariable Long id) {
        return mapper.toResponse(service.getById(id));
    }

    @Operation(summary = "Get all entities with pagination")
    @ApiResponse(responseCode = "200",
            description = "Entities retrieved successfully")
    @GetMapping
    public Page<RES> getAll(
            @ParameterObject
            @PageableDefault(size = 20, sort = "id") Pageable pageable
    ) {
        return service.getAll(pageable)
                .map(mapper::toResponse);
    }

    @Operation(summary = "Create a new entity")
    @ApiResponse(responseCode = "201",
            description = "Entity created successfully")
    @ApiBadRequest
    @ApiNotFound
    @ApiConflict
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RES create(@Valid @RequestBody REQ request) {
        E entity = mapper.toEntity(request);
        return mapper.toResponse(createEntity(entity, request));
    }

    protected abstract E createEntity(E entity, REQ request);

    @Operation(summary = "Update an existing entity")
    @ApiResponse(responseCode = "200",
            description = "Entity updated successfully")
    @ApiBadRequest
    @ApiNotFound
    @ApiConflict
    @PutMapping("/{id}")
    public RES update(
            @PathVariable Long id,
            @Valid @RequestBody REQ request
    ) {
        E entity = mapper.toEntity(request);
        return mapper.toResponse(updateEntity(id, entity, request));
    }

    protected abstract E updateEntity(
            Long id,
            E entity,
            REQ request
    );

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