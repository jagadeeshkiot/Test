package com.example.Test.mapper;

import com.example.Test.dto.DtoStudent;
import com.example.Test.model.Student;

public class StudentMapper {
        public static Student mapToStudent(DtoStudent dtoStudent) {

            return new Student(
                    dtoStudent.getId(),
                    dtoStudent.getName(),
                    dtoStudent.getMobile(),
                    dtoStudent.getGender(),
                    dtoStudent.getEmail(),
                    dtoStudent.getAddress(),
                    dtoStudent.getDob(),
                    dtoStudent.getStudentClass(),
                    dtoStudent.getFatherName(),
                    dtoStudent.getMotherName()
            );
        }

        public static DtoStudent mapToDtoStudent(Student student) {

            return new DtoStudent(
                    student.getId(),
                    student.getName(),
                    student.getMobile(),
                    student.getGender(),
                    student.getEmail(),
                    student.getAddress(),
                    student.getDob(),
                    student.getStudentClass(),
                    student.getFatherName(),
                    student.getMotherName()
            );
        }

}
