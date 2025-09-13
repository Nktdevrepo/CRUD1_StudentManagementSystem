package com.backend.StudentManagement.Service;

import com.backend.StudentManagement.Model.Student;
import com.backend.StudentManagement.Repository.StudentReposatory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServcie {
    @Autowired
    StudentReposatory repo;

    public List<Student> getStudents() {
//        System.out.println("Hello Get is running");
        return repo.findAll();
    }

    public Student getStudentbyId(int id) {
        return repo.findById(id).orElse(new Student());
    }

    public void addStudent(Student st) {
        repo.save(st);
    }

    public void UpdateStudent(Student st) {
        repo.save(st);
    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }
}
