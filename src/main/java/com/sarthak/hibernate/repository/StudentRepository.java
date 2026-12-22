package com.sarthak.hibernate.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.sarthak.hibernate.model.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;


@Repository
public class StudentRepository {
	
	@PersistenceContext
	private EntityManager manager;
	
	// CREATE
	
	public void addStudent(Student student) {
	
		manager.persist(student);
	}
	
	// ADD LIST OF STUDENT
	
	public void addListOfStudent(List<Student> student) {
		int counter = 0;
		
		for(Student s : student) {
			manager.persist(s);
			counter++;
			
			if(counter % 100 == 0) {
				manager.flush();
				manager.clear();
			}
		}
	
	}
	
	// FETCH/READ
	
	public Student fetchStudent(long id) {
		
		return manager.find(Student.class, id);
	}
	
	
	// DELETE
	
	public void deleteStudent(Student student) {
		
		manager.remove(student);
	}
	
	
}
