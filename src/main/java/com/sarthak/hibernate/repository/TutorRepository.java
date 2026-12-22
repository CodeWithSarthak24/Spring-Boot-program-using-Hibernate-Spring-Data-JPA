package com.sarthak.hibernate.repository;


import java.util.List;

import org.springframework.stereotype.Repository;
import com.sarthak.hibernate.model.Tutor;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Repository
public class TutorRepository {
	
	@PersistenceContext
	private final EntityManager manager;
	
	// CREATE
	
	public void createStudent(Tutor tutor) {
		manager.persist(tutor);
	}
	
	// READ
	
	public Tutor readStudent(Long id) {
		return manager.find(Tutor.class, id);
	}
	
	// DELETE
	
	public void deleteStudent(Tutor tutor) {
		manager.remove(tutor);
	}
	
	// PAGINATION
	
	public List<Tutor> findAll(int page, int size){
		return manager.createQuery
				("select s from Tutor s order by s.id", Tutor.class)
				.setFirstResult(page * size)
				.setMaxResults(size)
				.getResultList();
	}
	
	// TOTAL STUDENT
	
	public Long countTotalStudent() {
		return manager.createQuery
				("select count(c) from Tutor c", Long.class)
				.getSingleResult();
	}
}
