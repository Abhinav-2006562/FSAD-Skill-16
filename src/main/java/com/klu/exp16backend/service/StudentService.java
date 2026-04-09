package com.klu.exp16backend.service;

import com.klu.exp16backend.model.Student;
import com.klu.exp16backend.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student addStudent(Student student) {
        return repo.save(student);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public Student getStudentById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Student updateStudent(Long id, Student newStudent) {
        Student student = repo.findById(id).orElse(null);
        if (student != null) {
            student.setName(newStudent.getName());
            student.setEmail(newStudent.getEmail());
            student.setCourse(newStudent.getCourse());
            return repo.save(student);
        }
        return null;
    }

    public String deleteStudent(Long id) {
        repo.deleteById(id);
        return "Student deleted successfully";
    }
}