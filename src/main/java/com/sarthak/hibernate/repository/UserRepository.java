package com.sarthak.hibernate.repository;

import org.springframework.stereotype.Repository;

import com.sarthak.hibernate.model.User;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Repository
public class UserRepository {

	@PersistenceContext
	private EntityManager manager;
	
	// CREATE
	
	public void createUser(User user) {
		manager.persist(user);
	}
	
	// READ
	
	public User readUser(Long id) {
		return manager.find(User.class, id);
	}
	
	// DELETE
	
	public void deleteUser(User user) {
		manager.remove(user);
	}
}
