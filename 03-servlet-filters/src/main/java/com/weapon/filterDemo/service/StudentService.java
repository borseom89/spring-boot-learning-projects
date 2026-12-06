package com.weapon.filterDemo.service;

import com.weapon.filterDemo.dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public void create(Student student) {
        System.out.println("Student Created Successfully!");
        System.out.println("Name: "+student.getName());
        System.out.println("Email: "+student.getEmail());
        System.out.println("Age: "+student.getAge());
        try {
            Thread.sleep(5000);
        }
        catch (Exception e) {
            System.out.println("Hello World!");
        }
    }
}
