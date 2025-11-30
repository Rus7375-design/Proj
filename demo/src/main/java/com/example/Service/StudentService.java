package com.example.Service;

import com.example.dto.StudentDto;
import com.example.entity.StudentEntity;
import com.example.Mapper.StudentMapper;
import com.example.repository.StudentRep;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRep studentRep;
    private final StudentMapper studentMapper;

    public List<StudentDto> getAll() {
        return studentMapper.toDtoList(studentRep.findAll());
    }

    public StudentDto getById(Long id) {
        StudentEntity entity = studentRep.findById(id).orElseThrow();
        return studentMapper.toDto(entity);
    }

    public StudentDto create(StudentDto dto) {
        StudentEntity saved = studentRep.save(studentMapper.toEntity(dto));
        return studentMapper.toDto(saved);
    }

    public StudentDto update(Long id, StudentDto dto) {
        StudentEntity entity = studentRep.findById(id).orElseThrow();
        entity.setFirstNameEntity(dto.getFirstNameStudent());
        entity.setLastNameEntity(dto.getLastNameStudent());
        entity.setAge(dto.getAge());
        StudentEntity updated = studentRep.save(entity);
        return studentMapper.toDto(updated);
    }

    public void delete(Long id) {
        studentRep.deleteById(id);
    }
}
