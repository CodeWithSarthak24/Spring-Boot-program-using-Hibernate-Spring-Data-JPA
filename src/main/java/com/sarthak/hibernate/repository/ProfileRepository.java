package com.sarthak.hibernate.repository;

import org.springframework.stereotype.Repository;

import com.sarthak.hibernate.model.Profile;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Repository
public class ProfileRepository {
	
	@PersistenceContext
	private EntityManager manager;
	
	// CREATE
	
	public void createProfile(Profile profile) {
		manager.persist(profile);
	}
	
	// READ
	
	public Profile readProfile(Long id) {
		return manager.find(Profile.class, id);
	}
	
	// DELETE
	
	public void deleteProfile(Profile profile) {
		manager.remove(profile);
	}
}
