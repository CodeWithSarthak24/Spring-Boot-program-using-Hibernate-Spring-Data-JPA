package com.sarthak.hibernate.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.sarthak.hibernate.model.Tutor;
import com.sarthak.hibernate.service.TutorService;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/tutor")
public class TutorController {

	private final TutorService service;
	
	// CREATE
	
	@PostMapping
	public ResponseEntity<String> createTutor(@RequestBody Tutor tutor){
		
		service.createTutor(tutor);
		return ResponseEntity.ok("Ok");
	}
	
	// READ
	
	@GetMapping
	public ResponseEntity<Tutor> readTutor(@RequestParam Long id){
		
		Tutor tutor = service.readTutor(id);
		return ResponseEntity.ok(tutor);
	}
	
	// UPDATE
	
	@PutMapping
	public ResponseEntity<String> updateTutor(@RequestParam Long id,
			@RequestBody Tutor tutor){
		
		service.updateTutor(id, tutor);
		return ResponseEntity.ok("Ok");
	}
	
	// DELETE
	
	@DeleteMapping
	public ResponseEntity<String> createTutor(@RequestParam Long id){
		
		service.deleteTutor(id);
		return ResponseEntity.ok("Ok");
	}
	
	// PAGINATION
	
	@GetMapping("/pagination")
	public ResponseEntity<List<Tutor>> findAll(
			@RequestParam (defaultValue = "0") int page,
			@RequestParam (defaultValue = "2") int size){
		
		List<Tutor> listOfTutor = service.findAll(page, size);
		
		return ResponseEntity.ok(listOfTutor);
	
	}
	
	// TOTAL STUDENT
	
	@GetMapping("/total-student")
	public ResponseEntity<Long> countTotalStudent(){
		
		Long total = service.countTotalStudent();
		return ResponseEntity.ok(total);
	}		
}
