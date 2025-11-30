package com.example.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "students")
public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name")
    private String firstNameEntity;
    @Column(name = "last_name")
    private String lastNameEntity;
    private int age;
    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
