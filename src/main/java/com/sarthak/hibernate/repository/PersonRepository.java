package com.sarthak.hibernate.repository;

import org.springframework.stereotype.Repository;

import com.sarthak.hibernate.model.Person;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;



@Repository
public class PersonRepository {
	
	@PersistenceContext
	private EntityManager entityManager;
	
	// CREATE
	
	public void createPerson(Person person) {
		
		entityManager.persist(person);
	}
	
		// READ
	
	public Person readPerson(Long id) {
		
		return entityManager.find(Person.class, id);
	}
	
		// DELETE
	
	public void deletePerson(Person person) {
		
		entityManager.remove(person);
	}
}
