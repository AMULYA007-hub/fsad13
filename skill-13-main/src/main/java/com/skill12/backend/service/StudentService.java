package com.skill12.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.skill12.backend.model.Student;

import com.skill12.backend.repository.StudentRepository;

@Service

public class StudentService {

@Autowired

StudentRepository repo;

public Student addStudent(Student s){

return repo.save(s);

}

public List<Student> getStudents(){

return repo.findAll();

}

public Student updateStudent(Long id,Student s){

Student st=repo.findById(id).get();

st.setName(s.getName());

st.setEmail(s.getEmail());

st.setCourse(s.getCourse());

return repo.save(st);

}

public void deleteStudent(Long id){

repo.deleteById(id);

}

}