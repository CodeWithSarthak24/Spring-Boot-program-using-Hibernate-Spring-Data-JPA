package com.sarthak.hibernate.repository;

import org.springframework.stereotype.Repository;
import com.sarthak.hibernate.model.Course;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Repository
public class CourseRepository {
	
	@PersistenceContext
	private EntityManager manager;
	
	// CREATE
	
	public void createCourse(Course course) {
		manager.persist(course);
	}
	
	// READ
	
	public Course readCourse(Long id) {
		return manager.find(Course.class, id);
	}
	
	// DELETE
	
	public void deleteCourse(Course course) {
		manager.remove(course);
	}
}
