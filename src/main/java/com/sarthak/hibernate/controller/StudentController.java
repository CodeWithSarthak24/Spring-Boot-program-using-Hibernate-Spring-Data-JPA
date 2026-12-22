package com.sarthak.hibernate.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sarthak.hibernate.model.Student;
import com.sarthak.hibernate.service.StudentService;

import lombok.AllArgsConstructor;
@AllArgsConstructor
@RestController
@RequestMapping("/api/student")
public class StudentController {
	
	StudentService service;
	
	// CREATE
	
	@PostMapping
	public ResponseEntity<String> addStudent(@RequestBody Student student){
		service.createStudent(student);
		return ResponseEntity.ok("DONE");
	}
	
	// UPDATE
	
	@PutMapping("/{id}")
	public ResponseEntity<String> updateStudent(@RequestBody Student student, @PathVariable long id){
		service.updateStudent(id, student);
		return ResponseEntity.ok("DONE");
	}
	
	// DELETE
	
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteStudent(@PathVariable long id){
		service.deleteStudent(id);
		return ResponseEntity.ok("DONE");
	}
	
	// FETCH/READ
	
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudent(@PathVariable long id){
		Student student = service.readStudent(id);
		return ResponseEntity.ok(student);
	}
	
	
}
