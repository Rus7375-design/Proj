package com.example.mapper;

import org.mapstruct.Mapper;
import com.example.dto.TeacherDto;
import com.example.entity.TeacherEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    TeacherDto toDto(TeacherEntity entity);

    TeacherEntity toEntity(TeacherDto dto);

    List<TeacherDto> toDtoList(List<TeacherEntity> entities);
}
