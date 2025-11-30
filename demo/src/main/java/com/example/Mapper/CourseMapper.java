package com.example.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.example.dto.CourseDto;
import com.example.entity.CourseEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "teacherId", source = "teacher.id")
    @Mapping(target = "teacherName", source = "teacher.name")
    CourseDto toDto(CourseEntity entity);

    @Mapping(target = "teacher.id", source = "teacherId")
    CourseEntity toEntity(CourseDto dto);

    List<CourseDto> toDtoList(List<CourseEntity> entities);
}
