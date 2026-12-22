package com.sarthak.hibernate.service;

import org.springframework.stereotype.Service;

import com.sarthak.hibernate.model.Student;
import com.sarthak.hibernate.repository.StudentRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class StudentService {
	
	 StudentRepository repository;
	
	// CREATE
	
	 @Transactional
	public void createStudent(Student student) {
		repository.addStudent(student);
	}
	
	// FETCH/READ
	
	 @Transactional
	public Student readStudent(long id) {
		return repository.fetchStudent(id);
	}
	
	// UPDATE
	
	 @Transactional
	public void updateStudent(long id, Student student) {
		
		Student updateStudent = repository.fetchStudent(id);
		
		 if(updateStudent == null) {
	            throw new RuntimeException("Student not found");
	        }
		
		student.setName(updateStudent.getName());
		student.setCourse(updateStudent.getCourse());
		student.setEmail(updateStudent.getEmail());
	}
	
	
	// DELETE
	
	 @Transactional
	public void deleteStudent(long id) {
		
		 Student student = repository.fetchStudent(id);
		 
		 if(student == null) {
	            throw new RuntimeException("Student not found");
	        }
		 
		 repository.deleteStudent(student);
		 
	}
}
