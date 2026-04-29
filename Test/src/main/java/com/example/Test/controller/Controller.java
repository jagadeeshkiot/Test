package com.example.Test.controller;

import com.example.Test.dto.DtoStudent;
import com.example.Test.model.Student;

import com.example.Test.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins="*")
@RequestMapping("/students")
public class Controller {
    @Autowired
    private StudentService serviceobj;

    @GetMapping("/{id}")
    public DtoStudent getStudentById(
            @PathVariable Long id) {

        return serviceobj.findById(id);
    }

    @PostMapping
    public void createStudent(
            @RequestBody DtoStudent dtoStudent) {
        DtoStudent student = serviceobj.createStudent(dtoStudent);
    }
    @GetMapping
    public List<DtoStudent> getAllStudents() {
        return serviceobj.findAllStudent();
    }
    @PutMapping("/{id}")
    public DtoStudent updateStudent(
            @PathVariable Long id,
            @RequestBody DtoStudent updatedStudent) {

        return serviceobj.updateStudent(
                id,
                updatedStudent
        );
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(
            @PathVariable Long id) {
        serviceobj.deleteStudent(id);
        return "Student deleted successfully";
    }
}
