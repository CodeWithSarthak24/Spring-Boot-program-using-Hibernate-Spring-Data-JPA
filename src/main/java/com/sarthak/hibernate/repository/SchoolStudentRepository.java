package com.sarthak.hibernate.repository;


import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.stereotype.Repository;
import com.sarthak.hibernate.model.SchoolStudent;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Repository
public class SchoolStudentRepository {

	@PersistenceContext
	private EntityManager manager;
	
	// CREATE
	
	public void createSchoolStudent(SchoolStudent student) {
		manager.persist(student);
	}
	
	// READ
	
	@EntityGraph(attributePaths = "schoolClass")
//	@EntityGraph(attributePaths = {"schoolClass", "profile"})
	// fetch all data lazy but fetch this department and profile eager
	public SchoolStudent readSchoolStudent(Long id) {
		return manager.find(SchoolStudent.class, id);
	}
	
	// DELETE
	
	public void deleteSchoolStudent(SchoolStudent student) {
		manager.remove(student);
	}
	
}
