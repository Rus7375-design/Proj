package com.example.entity;

import jakarta.persistence.*;
import lombok.Data;
import com.example.entity.TeacherEntity;

@Entity
@Data
@Table(name = "courses")
public class CourseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private int duration;
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private TeacherEntity teacher;
}
