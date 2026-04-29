package com.example.Test.service;

import com.example.Test.dto.DtoStudent;
import com.example.Test.mapper.StudentMapper;
import com.example.Test.model.Student;
import com.example.Test.repo.Repo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
@Autowired
    private Repo repoobj;
    public DtoStudent createStudent(DtoStudent dtoStudent) {
        Student student = StudentMapper.mapToStudent(dtoStudent);
        Student savedStudent = repoobj.save(student);
        return StudentMapper.mapToDtoStudent(savedStudent);
    }
    public List<DtoStudent> findAllStudent() {

        return repoobj.findAll()
                .stream()
                .map(StudentMapper::mapToDtoStudent)
                .toList();

    }
    public DtoStudent findById(Long id){

        Student student=
                repoobj.findById(id)
                        .orElseThrow(
                                ()->new RuntimeException(
                                        "Student not found"
                                ));

        return StudentMapper
                .mapToDtoStudent(student);

    }

    public DtoStudent updateStudent(Long id,
                                    DtoStudent updatedStudent) {
        Student student =
                repoobj.findById(id).orElseThrow(
                        () -> new RuntimeException("Student not found")
                );
        student.setName(updatedStudent.getName());
        student.setMobile(updatedStudent.getMobile());
        student.setGender(updatedStudent.getGender());
        student.setEmail(updatedStudent.getEmail());
        student.setAddress(updatedStudent.getAddress());
        student.setDob(updatedStudent.getDob());
        student.setStudentClass(updatedStudent.getStudentClass());
        student.setFatherName(updatedStudent.getFatherName());
        student.setMotherName(updatedStudent.getMotherName());
        Student savedStudent = repoobj.save(student);
        return StudentMapper.mapToDtoStudent(savedStudent);
    }
    public void deleteStudent(Long id) {
        repoobj.deleteById(id);
    }
}
