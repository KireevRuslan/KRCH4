package com.example.learningManagementSystem.resolver;

import com.example.learningManagementSystem.entity.BaseEntity;
import com.example.learningManagementSystem.exception.EntityNotFoundException;
import com.example.learningManagementSystem.exception.InvalidDataException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import com.example.learningManagementSystem.repository.BaseRepository;
import com.example.learningManagementSystem.exception.BusinessConflictException;

import java.util.function.Function;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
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

    public void requireExists(
            Long id,
            JpaRepository<?, Long> repository,
            String entityName
    ) {
        if (id == null) {
            throw new InvalidDataException(
                    entityName + " ID must not be null"
            );
        }

        if (!repository.existsById(id)) {
            throw new EntityNotFoundException(
                    entityName + " not found"
            );
        }
    }

    public <T extends BaseEntity> T resolveForUpdate(
            Long id,
            BaseRepository<T> repository,
            String entityName
    ) {
        if (id == null) {
            throw new InvalidDataException(
                    entityName + " ID must not be null"
            );
        }

        return repository.findByIdForUpdate(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                entityName + " not found"
                        ));
    }

    public <T extends BaseEntity> List<T> resolveAllForUpdate(
            List<Long> ids,
            BaseRepository<T> repository,
            String entityName
    ) {
        if (ids == null || ids.isEmpty()) {
            return new ArrayList<>();
        }

        if (ids.stream().anyMatch(id -> id == null)) {
            throw new InvalidDataException(
                    entityName + " IDs must not contain null"
            );
        }

        List<Long> sortedIds = ids.stream()
                .distinct()
                .sorted()
                .toList();

        List<T> entities = new ArrayList<>();

        for (Long id : sortedIds) {
            entities.add(
                    resolveForUpdate(id, repository, entityName)
            );
        }

        return entities;
    }

    public <T extends BaseEntity> List<T> lockRelationChanges(
            List<Long> currentIds,
            List<Long> desiredIds,
            BaseRepository<T> repository,
            String entityName
    ) {
        List<Long> requestedIds = desiredIds == null
                ? List.of()
                : desiredIds;

        List<Long> allIds = new ArrayList<>(currentIds);
        allIds.addAll(requestedIds);

        List<T> lockedEntities = resolveAllForUpdate(
                allIds, repository, entityName
        );

        Set<Long> desiredIdSet = new HashSet<>(requestedIds);

        return lockedEntities.stream()
                .filter(entity -> desiredIdSet.contains(entity.getId()))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    public <T extends BaseEntity> T lockAndVerifyRelations(
            Long id,
            List<Long> expectedIds,
            BaseRepository<T> repository,
            Function<Long, List<Long>> relationIdsProvider,
            String entityName
    ) {
        T entity = resolveForUpdate(
                id, repository, entityName
        );

        List<Long> actualIds = relationIdsProvider.apply(id);

        if (!new HashSet<>(expectedIds)
                .equals(new HashSet<>(actualIds))) {
            throw new BusinessConflictException(
                    entityName + " groups were changed concurrently. Retry the request"
            );
        }

        return entity;
    }
}