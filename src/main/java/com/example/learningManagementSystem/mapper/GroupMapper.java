package com.example.learningManagementSystem.mapper;

import com.example.learningManagementSystem.dto.request.GroupRequest;
import com.example.learningManagementSystem.dto.response.GroupResponse;
import com.example.learningManagementSystem.entity.Group;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GroupMapper extends BaseMapper<
        Group,
        GroupRequest,
        GroupResponse
        > {

    @Override
    @Mapping(target = "students", ignore = true)
    @Mapping(target = "courses", ignore = true)
    Group toEntity(GroupRequest request);
}