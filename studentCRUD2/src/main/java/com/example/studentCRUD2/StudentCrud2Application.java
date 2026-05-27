package com.example.studentCRUD2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class StudentCrud2Application {

	public static void main(String[] args) {
		SpringApplication.run(StudentCrud2Application.class, args);
	}

}
