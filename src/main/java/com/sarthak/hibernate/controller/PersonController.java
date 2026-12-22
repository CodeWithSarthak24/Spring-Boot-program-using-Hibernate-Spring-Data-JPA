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

import com.sarthak.hibernate.model.Person;
import com.sarthak.hibernate.service.PersonService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/person")
public class PersonController {

	// Using queryParam not taking value directly in url -: use RequestParam
	
	PersonService service;
	
	// CREATE
	
//	@PostMapping
//	public ResponseEntity<String> createPerson(@RequestBody Person person){
//	
//		service.createPerson(person);
//		
//		return ResponseEntity.ok("Done");
//	}
	
	
	@PostMapping
	public ResponseEntity<String> createPerson(@RequestBody Person person,
			@RequestParam Long id){
	
		service.createPerson(person, id);
		
		return ResponseEntity.ok("Done");
	}
	
	@PostMapping("/with-department")
	public ResponseEntity<String> createPersonWithDepartment(
			@RequestBody Person person,
			@RequestParam String name){
	
		service.createPersonWithDepartment(person, name);
		
		return ResponseEntity.ok("Done");
	}
	
	// READ
	
//	@GetMapping("/{id}")
//	public ResponseEntity<Person> readPerson(@PathVariable Long id){
//		
//		Person person = service.readPerson(id);
//		
//		return ResponseEntity.ok(person);
//	}
	
	@GetMapping
	public ResponseEntity<Person> readPerson(@RequestParam Long id){
		
		Person person = service.readPerson(id);
		
		return ResponseEntity.ok(person);
	}
	
	
	// UPDATE
	
	@PutMapping
	public ResponseEntity<String> updatePerson(@RequestBody Person person,
			@RequestParam Long id){
		
		service.updatePerson(person, id);
		
		return ResponseEntity.ok("Ok");
	}
	
	// DELETE
	
	@DeleteMapping
	public ResponseEntity<String> deletePerson(@RequestParam Long id){
		
		service.deletePerson(id);
		
		return ResponseEntity.ok("Ok");
	}
}
