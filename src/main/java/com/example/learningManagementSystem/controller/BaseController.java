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
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import com.example.learningManagementSystem.exception.ErrorResponse;
import org.springdoc.core.annotations.ParameterObject;

public abstract class BaseController<E extends BaseEntity, D extends BaseDto> {

    protected final BaseService<E> service;
    protected final BaseMapper<E, D> mapper;

    protected BaseController(BaseService<E> service, BaseMapper<E, D> mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @Operation(summary = "Get entity by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200",
                    description = "Entity found"),
            @ApiResponse(responseCode = "400",
                    description = "Invalid ID",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404",
                    description = "Entity not found",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class)))
    })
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
    @ApiResponses({
            @ApiResponse(responseCode = "201",
                    description = "Entity created successfully"),
            @ApiResponse(responseCode = "400",
                    description = "Invalid request data",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404",
                    description = "Related entity not found",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409",
                    description = "Business rule conflict",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class)))
    })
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
    @ApiResponses({
            @ApiResponse(responseCode = "200",
                    description = "Entity updated successfully"),
            @ApiResponse(responseCode = "400",
                    description = "Invalid request data",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404",
                    description = "Entity or related entity not found",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409",
                    description = "Business rule conflict",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class)))
    })
    @PutMapping("/{id}")
    public D update(@PathVariable Long id, @Valid @RequestBody D dto) {
        E entity = mapper.toEntity(dto);
        return mapper.toDto(updateEntity(id, entity, dto));
    }

    protected E updateEntity(Long id, E entity, D dto) {
        return service.update(id, entity);
    }

    @Operation(summary = "Delete entity by ID")
    @ApiResponses({
            @ApiResponse(responseCode = "204",
                    description = "Entity deleted successfully",
                    content = @Content),
            @ApiResponse(responseCode = "400",
                    description = "Invalid ID",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404",
                    description = "Entity not found",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409",
                    description = "Entity cannot be deleted",
                    content = @Content(schema = @Schema(
                            implementation = ErrorResponse.class)))
    })
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }
}