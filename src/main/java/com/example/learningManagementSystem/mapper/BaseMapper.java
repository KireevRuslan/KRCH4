package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.BaseDto;
import com.example.learningManagementSystem.entity.BaseEntity;

import java.util.List;

public interface BaseMapper<E extends BaseEntity, D extends BaseDto> {

    D toDto(E entity);

    E toEntity(D dto);

    default Long toId(BaseEntity entity) {
        return entity == null ? null : entity.getId();
    }

    default List<Long> toIds(List<? extends BaseEntity> entities) {
        if (entities == null) {
            return List.of();
        }

        return entities.stream()
                .map(this::toId)
                .toList();
    }
}