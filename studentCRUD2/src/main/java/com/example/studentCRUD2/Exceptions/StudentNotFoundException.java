package com.example.studentCRUD2.Exceptions;

public class StudentNotFoundException extends RuntimeException{
  public StudentNotFoundException(Long id) {
	  super("Student "+id+" Not Found");
  }
  
}
