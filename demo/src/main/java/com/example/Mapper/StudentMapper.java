package com.example.Mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.example.dto.StudentDto;
import com.example.entity.StudentEntity;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "firstNameStudent", source = "firstNameEntity")
    @Mapping(target = "lastNameStudent", source = "lastNameEntity")
    StudentDto toDto(StudentEntity studentEntity);

    @Mapping(target = "firstNameEntity", source = "firstNameStudent")
    @Mapping(target = "lastNameEntity", source = "lastNameStudent")
    StudentEntity toEntity(StudentDto studentDto);

    List<StudentDto> toDtoList(List<StudentEntity> studentEntityList);
}
