package com.skill12.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skill12.backend.model.Student;

public interface StudentRepository 
extends JpaRepository<Student,Long>{

}