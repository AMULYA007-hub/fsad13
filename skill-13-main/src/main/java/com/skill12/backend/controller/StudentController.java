package com.skill12.backend.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import com.skill12.backend.model.Student;

import com.skill12.backend.service.StudentService;

@RestController

@RequestMapping("/students")

@CrossOrigin(origins="http://localhost:3000")

public class StudentController {

private final StudentService service;

public StudentController(StudentService service){

this.service=service;

}

@PostMapping

public ResponseEntity<Student> addStudent(

@RequestBody Student s){

return ResponseEntity.ok(

service.addStudent(s));

}

@GetMapping

public ResponseEntity<List<Student>> getStudents(){

return ResponseEntity.ok(

service.getStudents());

}

@PutMapping("/{id}")

public ResponseEntity<Student> updateStudent(

@PathVariable Long id,

@RequestBody Student s){

return ResponseEntity.ok(

service.updateStudent(id,s));

}

@DeleteMapping("/{id}")

public ResponseEntity<String> deleteStudent(

@PathVariable Long id){

service.deleteStudent(id);

return ResponseEntity.ok("Deleted Successfully");

}

}