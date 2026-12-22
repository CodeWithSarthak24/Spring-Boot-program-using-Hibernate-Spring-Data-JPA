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
import com.sarthak.hibernate.model.SchoolClass;
import com.sarthak.hibernate.service.SchoolClassService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/schoolclass")
public class SchoolClassController {

	SchoolClassService service;
	

	// CREATE

	@PostMapping
	public ResponseEntity<String> createSchoolClass(
			@RequestBody SchoolClass schoolClass){
	
		service.createSchoolClass(schoolClass);
		
		return ResponseEntity.ok("Done");
	}
	
	// READ
	
	@GetMapping
	public ResponseEntity<SchoolClass> readSchoolClass(
			@RequestParam Long id){
		
		SchoolClass schoolClass = service.readSchoolClass(id);
		
		return ResponseEntity.ok(schoolClass);
	}
	
	// UPDATE
	
	@PutMapping
	public ResponseEntity<String> updateSchoolClass(
			@RequestBody SchoolClass schoolClass,
			@RequestParam Long id){
		
		service.updateSchoolClass(schoolClass, id);
		
		return ResponseEntity.ok("Ok");
	}
	
	// DELETE
	
	@DeleteMapping
	public ResponseEntity<String> deleteSchoolClass(
			@RequestParam Long id){
		
		service.deleteSchoolClass(id);
		
		return ResponseEntity.ok("Ok");
	}
}
