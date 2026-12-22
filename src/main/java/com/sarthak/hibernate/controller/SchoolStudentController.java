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
import com.sarthak.hibernate.model.SchoolStudent;
import com.sarthak.hibernate.service.SchoolStudentService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/schoolstudent")
public class SchoolStudentController {

	SchoolStudentService service;
	

	// CREATE

	@PostMapping
	public ResponseEntity<String> createSchoolStudent(
			@RequestBody SchoolStudent schoolStudent){
	
		service.createSchoolStudent(schoolStudent);
		
		return ResponseEntity.ok("Done");
	}
	
	// READ
	
	@GetMapping
	public ResponseEntity<SchoolStudent> readSchoolStudent(
			@RequestParam Long id){
		
		 SchoolStudent schoolStudent = service.readSchoolStudent(id);
		
		return ResponseEntity.ok(schoolStudent);
	}
	
	// UPDATE
	
	@PutMapping
	public ResponseEntity<String> updateSchoolStudent(
			@RequestBody SchoolStudent schoolStudent,
			@RequestParam Long id){
		
		service.updateSchoolStudent(schoolStudent, id);
		
		return ResponseEntity.ok("Ok");
	}
	
	// DELETE
	
	@DeleteMapping
	public ResponseEntity<String> deleteSchoolStudent(
			@RequestParam Long id){
		
		service.deleteSchoolStudent(id);
		
		return ResponseEntity.ok("Ok");
	}
}
