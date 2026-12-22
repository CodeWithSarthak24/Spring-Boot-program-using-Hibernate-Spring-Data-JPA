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

import com.sarthak.hibernate.model.CollegeStudent;
import com.sarthak.hibernate.service.CollegeStudentService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/collegestudent")
public class CollegeStudentController {

	CollegeStudentService service;
	
		// CREATE
	
		@PostMapping
		public ResponseEntity<String> createCollegeStudent(
				@RequestBody CollegeStudent collegeStudent){
		
			service.createCollegeStudent(collegeStudent);
			
			return ResponseEntity.ok("Done");
		}
		
		// READ
		
		@GetMapping
		public ResponseEntity<CollegeStudent> readCollegeStudent(
				@RequestParam Long id){
			
			CollegeStudent collegeStudent = service.readCollegeStudent(id);
			
			return ResponseEntity.ok(collegeStudent);
		}
		
		// UPDATE
		
		@PutMapping
		public ResponseEntity<String> updateCollegeStudent(
				@RequestBody CollegeStudent collegeStudent,
				@RequestParam Long id){
			
			service.updateCollegeStudent(collegeStudent, id);
			
			return ResponseEntity.ok("Ok");
		}
		
		// DELETE
		
		@DeleteMapping
		public ResponseEntity<String> deleteCollegeStudent(
				@RequestParam Long id){
			
			service.deleteCollegeStudent(id);
			
			return ResponseEntity.ok("Ok");
		}
}
