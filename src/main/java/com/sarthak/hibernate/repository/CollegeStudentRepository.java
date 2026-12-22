package com.sarthak.hibernate.repository;

import org.springframework.stereotype.Repository;
import com.sarthak.hibernate.model.CollegeStudent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Repository
public class CollegeStudentRepository {

	
	@PersistenceContext
	private EntityManager manager;
	
	// CREATE
	
	public void createCollegeStudent(CollegeStudent collegeStudent) {
		manager.persist(collegeStudent);
	}
	
	// READ
	
	public CollegeStudent readCollegeStudent(Long id) {
		return manager.find(CollegeStudent.class, id);
	}
	
	// DELETE
	
	public void deleteCollegeStudent(CollegeStudent collegeStudent) {
		manager.remove(collegeStudent);
	}
}
