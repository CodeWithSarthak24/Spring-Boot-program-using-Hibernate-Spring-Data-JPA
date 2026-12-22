package com.sarthak.hibernate.service;

import org.springframework.stereotype.Service;

import com.sarthak.hibernate.model.User;
import com.sarthak.hibernate.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor

@Service
public class UserService {
	
	UserRepository repository;
	
	// CREATE
	
	@Transactional
	public void createUser(User user) {
		repository.createUser(user);
	}
	
	// READ
	
	@Transactional
	public User readUser(Long id) {
		
		User user = repository.readUser(id);
		
		if(user == null) {
		 throw new RuntimeException("Data not found");
		}
		return user;
	}
	
	// UPDATE
	
	@Transactional
	public void updateUser(User user, Long id) {
		
		User updateUser = repository.readUser(id);
		
		updateUser.setName(user.getName());
	}
	
	// DELETE
	
	@Transactional
	public void deleteUser(Long id) {
		
		User user = repository.readUser(id);
		
		if(user == null) {
		 throw new RuntimeException("Data not found");
		}
		repository.deleteUser(user);	
	}

}
