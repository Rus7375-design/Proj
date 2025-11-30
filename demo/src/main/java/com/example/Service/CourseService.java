package com.example.Service;

import com.example.dto.CourseDto;
import com.example.entity.CourseEntity;
import com.example.entity.TeacherEntity;
import com.example.mapper.CourseMapper;
import com.example.repository.CourseRepository;
import com.example.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final CourseMapper courseMapper;

    public List<CourseDto> getAll() {
        return courseMapper.toDtoList(courseRepository.findAll());
    }

    public CourseDto getById(Long id) {
        CourseEntity entity = courseRepository.findById(id).orElseThrow();
        return courseMapper.toDto(entity);
    }

    public CourseDto create(CourseDto dto) {
        CourseEntity entity = courseMapper.toEntity(dto);

        if (dto.getTeacherId() != null) {
            TeacherEntity teacher = teacherRepository.findById(dto.getTeacherId()).orElseThrow();
            entity.setTeacher(teacher);
        }

        CourseEntity saved = courseRepository.save(entity);
        return courseMapper.toDto(saved);
    }

    public CourseDto update(Long id, CourseDto dto) {
        CourseEntity entity = courseRepository.findById(id).orElseThrow();
        entity.setTitle(dto.getTitle());
        entity.setDuration(dto.getDuration());

        if (dto.getTeacherId() != null) {
            TeacherEntity teacher = teacherRepository.findById(dto.getTeacherId()).orElseThrow();
            entity.setTeacher(teacher);
        } else {
            entity.setTeacher(null);
        }

        CourseEntity updated = courseRepository.save(entity);
        return courseMapper.toDto(updated);
    }

    public void delete(Long id) {
        courseRepository.deleteById(id);
    }
}
