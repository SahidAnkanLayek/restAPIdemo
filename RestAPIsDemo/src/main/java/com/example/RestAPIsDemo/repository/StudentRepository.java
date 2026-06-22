package com.example.RestAPIsDemo.repository;

import com.example.RestAPIsDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
    // JpaRepository gives us findAll, findById, save, deleteById by default
}
