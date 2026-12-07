package com.weapon.filterDemo.controller;

import com.weapon.filterDemo.dto.Student;
import com.weapon.filterDemo.dto.StudentResponceDTO;
import com.weapon.filterDemo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponceDTO> create(@RequestBody Student student) {
        StudentResponceDTO dto = studentService.create(student);
        return ResponseEntity.ok(dto);
    }
}
