package com.jecrc.CRUDSpringDemo.controller;

import com.jecrc.CRUDSpringDemo.entity.Student;
import com.jecrc.CRUDSpringDemo.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService;
    public StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }
    @PostMapping("/create")
//    public String createStudent(@RequestBody Student student)
   // public Student createStudent(@RequestBody Student student)
    public ResponseEntity<Student> createStudent(@RequestBody Student student)


    {
//        System.out.println(student.getId());
//        System.out.println(student.getEmail());
//        System.out.println("Inside Student Controller");
//        System.out.println("Exit Student Controller");

        Student createStudent = studentService.createStudent(student);
        //return "Student Created";
        return ResponseEntity.status(201).body(createStudent);
        //return ResponseEntity.ok(createStudent);
    }
}
