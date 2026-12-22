package com.sarthak.hibernate.service;

import org.springframework.stereotype.Service;

import com.sarthak.hibernate.model.Profile;
import com.sarthak.hibernate.model.User;
import com.sarthak.hibernate.repository.ProfileRepository;
import com.sarthak.hibernate.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor

@Service
public class ProfileService {

	ProfileRepository repository;
	UserRepository repository2;
	
	// CREATE
	
//	@Transactional
//	public void createProfile(Profile profile) {
//		repository.createProfile(profile);
//	}
	
	@Transactional
	public void createProfile(Profile profile, Long id) {
		
		User user = repository2.readUser(id);
		
		if(user == null) {
			throw new RuntimeException("User not found");
		}
		profile.setUserId(user);
		repository.createProfile(profile);
	}
	
	// READ
	
	@Transactional
	public Profile readProfile(Long id) {
		
		Profile profile = repository.readProfile(id);
		
		if(profile == null) {
		 throw new RuntimeException("Data not found");
		}
		return profile;
	}
	
	// UPDATE
	
	@Transactional
	public void updateProfile(Profile profile, Long id) {
	
		Profile updateProfile = repository.readProfile(id);
		
		updateProfile.setBio(profile.getBio());
	}
	
	// DELETE
	
	@Transactional
	public void deleteProfile(Long id) {
		
		Profile profile = repository.readProfile(id);
		
		if(profile == null) {
		 throw new RuntimeException("Data not found");
		}
		repository.deleteProfile(profile);	
	}

}
