package com.example.demo.mapper;

import com.example.demo.dto.GroupDto;
import com.example.demo.models.Group;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface GroupMapper {
    GroupDto toDto(Group group);
    Group toEntity(GroupDto dto);
}
