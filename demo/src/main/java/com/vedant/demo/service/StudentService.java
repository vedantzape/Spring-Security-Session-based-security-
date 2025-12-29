package com.vedant.demo.service;


import com.vedant.demo.model.Student;

import com.vedant.demo.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo repo;


    @PreAuthorize("hasRole('ADMIN')")
    public Student addStudent(Student student) {
        return repo.save(student);
    }

    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public List<Student> getAllStudent() {
        return repo.findAll();
    }

    @PreAuthorize("hasRole('ADMIN')")
    public Student updateStudent(Long id, Student updated) {
        Student existing = repo.findById(Math.toIntExact(id))
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existing.setName(updated.getName());
        existing.setMarks(updated.getMarks());

        return repo.save(existing);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public void deleteStudent(Long id) {
        if (!repo.existsById(Math.toIntExact(id))) {
            throw new RuntimeException("Student not found");
        }
        repo.deleteById(Math.toIntExact(id));
    }
}
