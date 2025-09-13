package com.backend.StudentManagement.Repository;

import com.backend.StudentManagement.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentReposatory extends JpaRepository<Student,Integer> {
}
