package com.weapon.filterDemo.service;

import com.weapon.filterDemo.dto.Student;
import com.weapon.filterDemo.dto.StudentResponceDTO;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public StudentResponceDTO create(Student student) {
        System.out.println("Student Created Successfully!");
        System.out.println("Name: "+student.getName());
        System.out.println("Email: "+student.getEmail());
        System.out.println("Age: "+student.getAge());

        StudentResponceDTO studentResponceDTO = new StudentResponceDTO(student.getName(),student.getEmail());
        return studentResponceDTO;
    }
}
