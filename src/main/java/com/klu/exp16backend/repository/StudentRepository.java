package com.klu.exp16backend.repository;

import com.klu.exp16backend.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}