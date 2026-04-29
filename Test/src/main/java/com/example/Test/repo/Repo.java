package com.example.Test.repo;

import com.example.Test.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Repo extends JpaRepository<Student,Long> {
}
