package com.example.demo3.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo3.model.Student;

public interface StudentRepository extends JpaRepository<Student,Integer>{
    
}
