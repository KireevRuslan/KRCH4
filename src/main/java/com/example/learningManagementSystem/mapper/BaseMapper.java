package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.response.BaseResponse;
import com.example.learningManagementSystem.entity.BaseEntity;

public interface BaseMapper<
        E extends BaseEntity,
        REQ,
        RES extends BaseResponse
        > {

    RES toResponse(E entity);

    E toEntity(REQ request);

    default Long toId(BaseEntity entity) {
        return entity == null ? null : entity.getId();
    }
}