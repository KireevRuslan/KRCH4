package com.example.learningManagementSystem.resolver;

import com.example.learningManagementSystem.entity.BaseEntity;
import com.example.learningManagementSystem.exception.EntityNotFoundException;
import com.example.learningManagementSystem.exception.InvalidDataException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RelationResolver {

    public <T extends BaseEntity> T resolve(
            Long id,
            JpaRepository<T, Long> repository,
            String entityName
    ) {
        if (id == null) {
            throw new InvalidDataException(entityName + " id must not be null");
        }

        return repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(entityName + " not found"));
    }

    public <T extends BaseEntity> List<T> resolveAll(
            List<Long> ids,
            JpaRepository<T, Long> repository,
            String entityName
    ) {
        if (ids == null || ids.isEmpty()) {
            return new ArrayList<>();
        }

        if (ids.stream().anyMatch(id -> id == null)) {
            throw new InvalidDataException(
                    entityName + " ids must not contain null"
            );
        }

        List<Long> uniqueIds = ids.stream()
                .distinct()
                .toList();

        List<T> entities = repository.findAllById(uniqueIds);

        if (entities.size() != uniqueIds.size()) {
            throw new EntityNotFoundException(entityName + " not found");
        }

        return new ArrayList<>(entities);
    }
}