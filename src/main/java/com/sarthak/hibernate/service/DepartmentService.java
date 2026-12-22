package com.sarthak.hibernate.service;

import org.springframework.stereotype.Service;

import com.sarthak.hibernate.model.Department;
import com.sarthak.hibernate.model.Person;
import com.sarthak.hibernate.repository.DepartmentRepository;
import com.sarthak.hibernate.repository.PersonRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;


@AllArgsConstructor

@Service
public class DepartmentService {
	
	DepartmentRepository repository;
	PersonRepository personRepository;

	// CREATE
	
	@Transactional
	public void createDepartment(Department department) {
		repository.createDepartment(department);
	}
	
	@Transactional
	public void createDepartmentWithPerson(
			Department department, String name, String email, String location,
			String contact) {
		
		   // 1. Save Department FIRST so it gets an ID in MySQL
	    repository.createDepartment(department);
		
		// Create new Student and then add name into it and then save it
		Person person = new Person();
		person.setName(name);
		person.setEmail(email);
		person.setLocation(location);
		person.setContact(contact);
		person.setDepartment(department);
		personRepository.createPerson(person);
		
		// Add that student into department
		if (department.getListOfPerson() != null) {
	        department.getListOfPerson().add(person);
	    }
		// This code checks whether the department's list container exists in memory before adding person, and 
		// does not check if that person is already inside the list
		
	}
	
	// READ
	
	@Transactional
	public Department readDepartment(Long id) {
		
		Department department = repository.readDepartment(id);
		
		if(department == null) {
			return null;
		}
		
		else return department;
	}
	
	// UPDATE
	
	@Transactional
	public void updateDepartment(Department department, Long id) {
		
		Department updateDepartment = repository.readDepartment(id);
		
		updateDepartment.setName(department.getName());	
	}
	
	// DELETE
	
	@Transactional
	public void deleteDepartment(Long id) {
		
		Department department = repository.readDepartment(id);
		
		if(department == null) {
			throw new RuntimeException("Department not found");
		}
		
		repository.deleteDepartment(department);
	}
}
