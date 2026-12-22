package com.sarthak.hibernate.repository;

import org.springframework.stereotype.Repository;

import com.sarthak.hibernate.model.SchoolClass;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Repository
public class SchoolClassRepository {


	@PersistenceContext
	private EntityManager manager;
	
	// CREATE
	
		public void createSchoolClass(SchoolClass schoolClass) {
			manager.persist(schoolClass);
		}
		
		// READ
		
		public SchoolClass readSchoolClass(Long id) {
			return manager.find(SchoolClass.class, id);
		}
		
		// DELETE
		
		public void deleteSchoolClass(SchoolClass schoolClass) {
			manager.remove(schoolClass);
		}
		
}
