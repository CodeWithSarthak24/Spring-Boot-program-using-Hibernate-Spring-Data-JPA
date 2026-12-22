package com.sarthak.hibernate.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sarthak.hibernate.model.User;

import com.sarthak.hibernate.service.UserService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/user")
public class UserController {

		UserService service;
	
	// CREATE
	
	@PostMapping
	public ResponseEntity<String> createUser(
			@RequestBody User user){
		
		service.createUser(user);
		return ResponseEntity.ok("Ok");
	}
	
	// READ
	
	@GetMapping
	public ResponseEntity<User> createUser(
			@RequestParam Long id){
		
		User user = service.readUser(id);
		return ResponseEntity.ok(user);
	}
	
	// UPDATE
	
	@PutMapping
	public ResponseEntity<String> updateUser(
			@RequestBody User user,
			@RequestParam Long id){
		
		 service.updateUser(user, id);
		 return ResponseEntity.ok("Ok");
	}
	
	// DELETE
	
	@DeleteMapping
	public ResponseEntity<String> deleteUser(
			@RequestParam Long id){
		
		 service.deleteUser(id);
		 return ResponseEntity.ok("Ok");
	}
}
