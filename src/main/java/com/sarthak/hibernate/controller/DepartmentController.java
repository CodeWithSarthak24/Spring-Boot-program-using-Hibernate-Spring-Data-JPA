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

import com.sarthak.hibernate.model.Department;
import com.sarthak.hibernate.service.DepartmentService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/department")
public class DepartmentController {

	DepartmentService service;
	
		// CREATE
	
		@PostMapping
		public ResponseEntity<String> createDepartment(@RequestBody Department department){
		
			service.createDepartment(department);
			
			return ResponseEntity.ok("Done");
		}
		
		@PostMapping("/with-person")
		public ResponseEntity<String> createDepartmentWithPerson(
				@RequestBody Department department,
				@RequestParam String name,
				@RequestParam String email,
				@RequestParam String location,
				@RequestParam String contact){
		
			service.createDepartmentWithPerson(
					department, name, email, location, contact);
			
			return ResponseEntity.ok("Done");
		}
		
		// READ
		
		@GetMapping
		public ResponseEntity<Department> readDepartment(@RequestParam Long id){
			
			Department department = service.readDepartment(id);
			
			return ResponseEntity.ok(department);
		}
		
		// UPDATE
		
		@PutMapping
		public ResponseEntity<String> updatePerson(@RequestBody Department department,
				@RequestParam Long id){
			
			service.updateDepartment(department, id);
			
			return ResponseEntity.ok("Ok");
		}
		
		// DELETE
		
		@DeleteMapping
		public ResponseEntity<String> deleteDepartment(@RequestParam Long id){
			
			service.deleteDepartment(id);
			
			return ResponseEntity.ok("Ok");
		}
}
