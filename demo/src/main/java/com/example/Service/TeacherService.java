package com.example.Service;

import com.example.dto.TeacherDto;
import com.example.entity.TeacherEntity;
import com.example.mapper.TeacherMapper;
import com.example.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    public List<TeacherDto> getAll() {
        return teacherMapper.toDtoList(teacherRepository.findAll());
    }

    public TeacherDto getById(Long id) {
        TeacherEntity entity = teacherRepository.findById(id).orElseThrow();
        return teacherMapper.toDto(entity);
    }

    public TeacherDto create(TeacherDto dto) {
        TeacherEntity saved = teacherRepository.save(teacherMapper.toEntity(dto));
        return teacherMapper.toDto(saved);
    }

    public TeacherDto update(Long id, TeacherDto dto) {
        TeacherEntity entity = teacherRepository.findById(id).orElseThrow();
        entity.setName(dto.getName());
        entity.setExperience(dto.getExperience());
        TeacherEntity updated = teacherRepository.save(entity);
        return teacherMapper.toDto(updated);
    }

    public void delete(Long id) {
        teacherRepository.deleteById(id);
    }
}
