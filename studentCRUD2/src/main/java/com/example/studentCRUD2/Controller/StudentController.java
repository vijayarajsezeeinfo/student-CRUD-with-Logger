package com.example.studentCRUD2.Controller;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentCRUD2.Service.StudentService;
import com.example.studentCRUD2.Model.Student;

@RestController
public class StudentController {
 @Autowired
 StudentService service;
 
 private final Logger log=LoggerFactory.getLogger(StudentController.class);
 
 @GetMapping("/")
 public List<Student> getAllStudents(){
	 log.info("Received Request: getAllStudents");
	 return service.getAllStudents();
 }
 
 @GetMapping("/{id}")
 public Student getStudentById(@PathVariable("id")long id) {
	 log.info("Received Request: getStudentById with id={}",id);
	 return service.getStudentById(id);
 }
 
 @PostMapping("/")
 public Student addStudent(@RequestBody Student student) {
	 log.info("Received Request: addStudent with payload {}",student);
	 return service.addStudent(student);
 }
 
 @PutMapping("/")
 public Student updateStudent(@RequestBody Student student) {
	 log.info("Received Request: updateStudent with payload {}",student);
	 return service.updateStudent(student);
 }
 
 @DeleteMapping("/")
 public Student deleteStudent(@RequestBody Student student) {
	 log.info("Received Request: deleteStudent with payload {}",student);
	 return service.deleteStudent(student);
 }
}
