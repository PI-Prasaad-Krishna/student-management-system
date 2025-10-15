package com.example.studentmanagementsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.studentmanagementsystem.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    // JpaRepository provides all basic CRUD methods (findAll, findById, save, deleteById, etc.)
    // No need to write any implementation code!
}
