package com.example.studentCRUD2.Service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;

import com.example.studentCRUD2.Exceptions.StudentNotFoundException;
import com.example.studentCRUD2.Model.Student;
import com.example.studentCRUD2.Repository.StudentRepository;

//logger import--------
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
//logger import--------

@Service
public class StudentService {
	
	private final Logger log=LoggerFactory.getLogger(StudentService.class);
	

	@Autowired
	StudentRepository repository;

//========================================================================
//GET ALL STUDENTS
//========================================================================
	
	@Cacheable(value="studentList")
	public List<Student> getAllStudents(){
		log.info("Hitting DB to access all students");
	    
	    long start=System.currentTimeMillis();
		List<Student> students= repository.findAll();
		long end=System.currentTimeMillis();
		log.info("Taken {}ms to get all students data",end-start);
		return students;
	}
	
//========================================================================
//GET ALL STUDENTS
//========================================================================
	
//========================================================================
//GET STUDENT BY ID
//========================================================================
	
	@Cacheable(value="studentById",key="#id")
	public Student getStudentById(Long id) {
		log.info("Hitting DB to access student (student id={})",id);
		long start=System.currentTimeMillis();
		Student student=	repository.findById(id)
				.orElseThrow(()->new StudentNotFoundException(id));
		long end=System.currentTimeMillis();
		log.info("Taken {}ms to get student {} ",end-start,id);
		
	return student;
	}
	
//========================================================================
//GET STUDENT BY ID
//========================================================================
	
//========================================================================
//ADD STUDENT
//========================================================================

	@CacheEvict(value="studentList", allEntries = true)
	public Student addStudent(Student student) {
		Student s= repository.save(student);
		log.info("Student {} is added",s.getId());
		log.info("StudentList allEntries removed");
		return s;
	}
	
//========================================================================
//ADD STUDENT
//========================================================================
	
//========================================================================
//UPDATE STUDENT
//========================================================================

	@CachePut(value="studentById", key="#student.id")
	@CacheEvict(value="studentList",allEntries = true)
	public Student updateStudent(Student student) {
		Student s= repository.save(student);
		log.info("Student {} is updated",s.getId());
		log.info("StudentList all entries removed");
		return s;
	}
	
//========================================================================
//UPDATE STUDENT
//========================================================================
	
//========================================================================
//DELETE STUDENT
//========================================================================
	
	@Caching(
			evict= {@CacheEvict(value = "studentList",allEntries = true),
					@CacheEvict(value="studentById", key ="#student.id")}
			)
	public Student deleteStudent(Student student) {
		repository.delete(student);
		log.info("Student {} is deleted",student.getId());
		log.info("StudentList all entries removed");
		
		return student;
	}
	
//========================================================================
//DELETE STUDENT
//========================================================================
}
