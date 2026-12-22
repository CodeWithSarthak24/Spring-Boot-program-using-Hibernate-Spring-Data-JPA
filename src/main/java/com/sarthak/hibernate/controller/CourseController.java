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
import com.sarthak.hibernate.model.Course;
import com.sarthak.hibernate.service.CourseService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/course")
public class CourseController {

	CourseService service;
	
	// CREATE

	@PostMapping
	public ResponseEntity<String> createCourse(
			@RequestBody Course course){
	
		service.createCourse(course);
		
		return ResponseEntity.ok("Done");
	}
	
	// READ
	
	@GetMapping
	public ResponseEntity<Course> readCourse(
			@RequestParam Long id){
		
		Course course = service.readCourse(id);
		
		return ResponseEntity.ok(course);
	}
	
	// UPDATE
	
	@PutMapping
	public ResponseEntity<String> updateCourse(
			@RequestBody Course course,
			@RequestParam Long id){
		
		service.updateCourse(course, id);
		
		return ResponseEntity.ok("Ok");
	}
	
	// DELETE
	
	@DeleteMapping
	public ResponseEntity<String> deleteCourse(
			@RequestParam Long id){
		
		service.deleteCourse(id);
		
		return ResponseEntity.ok("Ok");
	}
}
