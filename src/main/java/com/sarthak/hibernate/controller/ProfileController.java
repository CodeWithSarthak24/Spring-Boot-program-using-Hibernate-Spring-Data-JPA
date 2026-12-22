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

import com.sarthak.hibernate.model.Profile;
import com.sarthak.hibernate.service.ProfileService;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@RestController
@RequestMapping("/api/profile")
public class ProfileController {

	ProfileService service;
	
	// CREATE
	
//	@PostMapping
//	public ResponseEntity<String> createProfile(
//			@RequestBody Profile profile){
//		
//		service.createProfile(profile);
//		return ResponseEntity.ok("Ok");
//	}

	@PostMapping
	public ResponseEntity<String> createProfile(
			@RequestBody Profile profile, 
			@RequestParam Long id){
		
		service.createProfile(profile, id);
		return ResponseEntity.ok("Ok");
	}
	
	// READ
	
	@GetMapping
	public ResponseEntity<Profile> createProfile(
			@RequestParam Long id){
		
		Profile profile = service.readProfile(id);
		return ResponseEntity.ok(profile);
	}
	
	// UPDATE
	
	@PutMapping
	public ResponseEntity<String> updateProfile(
			@RequestBody Profile profile,
			@RequestParam Long id){
		
		service.updateProfile(profile, id);
		 return ResponseEntity.ok("Ok");
	}
	
	// DELETE
	
	@DeleteMapping
	public ResponseEntity<String> deleteProfile(
			@RequestParam Long id){
		
		service.deleteProfile(id);
		 return ResponseEntity.ok("Ok");
	}
}
