package com.backend.StudentManagement.Controller;

import com.backend.StudentManagement.Model.Student;
import com.backend.StudentManagement.Service.StudentServcie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentServcie servcie;

    @GetMapping("/students")
    List<Student> getStudents() {
       return servcie.getStudents();
    }

    @GetMapping("/students/{id}")
    public Student getStudentbyId(@PathVariable int id) {
       return servcie.getStudentbyId(id);
    }

    @PostMapping("/students")
    public void addStudent(@RequestBody Student st) {
        servcie.addStudent(st);
    }

    @PutMapping("/students")
    public void UpdateStudent(@RequestBody Student st) {
        servcie.UpdateStudent(st);
    }

    @DeleteMapping("/students/{id}")
    public void DeleteStudent(@PathVariable int id) {
        servcie.deleteStudent(id);
    }



}
