package com.vedant.demo.controller;

import com.vedant.demo.model.Student;
import com.vedant.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping("/add")
     public Student addStudent(@RequestBody Student student){
        return service.addStudent(student);
     }

    @GetMapping("/all")
    public List<Student> getAllStudent(){
        return service.getAllStudent();
    }

    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
    }


}
