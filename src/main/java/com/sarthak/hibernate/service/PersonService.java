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
public class PersonService {
	
	PersonRepository repository;
	DepartmentRepository departmentRepository;
	
	// CREATE
	
	@Transactional
	public void createPerson(Person person, Long id) {
		
		Department department = departmentRepository.
				readDepartment(id);
		
		if (department == null) {
            throw new RuntimeException("Department not found");
        }
		
		// Puts the new Person object into the Department object's 
		// Java List right now in memory.
		department.getListOfPerson().add(person);
		
		// No need of departmentRepository.createDepartment(department);
		// because during update hibernate call flush
		
		person.setDepartment(department);
		repository.createPerson(person);
	}
	
	@Transactional
	public void createPersonWithDepartment(Person person, String name) {
		
		Department department = new Department();
		department.setName(name);
		
		person.setDepartment(department);
		
		department.getListOfPerson().add(person);
		
		departmentRepository.createDepartment(department);
	
		repository.createPerson(person);
	}
	
	// READ
	
	@Transactional
	public Person readPerson(Long id) {
		
		Person person = repository.readPerson(id);
		
		if(person == null) {
			return null;
		}
		
		else return person;
	}
	
	// UPDATE
	
	@Transactional
	public void updatePerson(Person person, Long id) {
		
		Person updatePerson = repository.readPerson(id);
		
		 if (updatePerson == null) {
		        throw new RuntimeException("Person not found with id: " + id);
		    }
		
		 updatePerson.setName(person.getName());
		 updatePerson.setEmail(person.getEmail());
		 updatePerson.setLocation(person.getLocation());
		 updatePerson.setContact(person.getContact());
//		updatePerson.setDepartment(person.getDepartment().getId());
		
		if(person.getDepartment() != null && 
				person.getDepartment().getId() != null) {
			
	// • Part 1 (getDepartment() != null): Did the user send a department?
	// • Part 2 (getDepartment().getId() != null): Does that department have an ID number?

			Long departmentId = person.getDepartment().getId();
			
			Department department = departmentRepository.
					readDepartment(departmentId);
		
			  if (department == null) {
		            throw new RuntimeException("Department not found");
		        }

			  updatePerson.setDepartment(department);
		}

	}
	
	
	// DELETE
	
	@Transactional
	public void deletePerson(Long id) {
		
		Person person = repository.readPerson(id);
		
		if(person == null) {
			throw new RuntimeException("Student not found");
		}
		
		repository.deletePerson(person);
	}

}
