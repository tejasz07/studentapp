package com.tejas.studentapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tejas.studentapp.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
    
}