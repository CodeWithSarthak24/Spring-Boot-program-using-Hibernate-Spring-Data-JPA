package com.sarthak.hibernate.repository;

import org.springframework.stereotype.Repository;

import com.sarthak.hibernate.model.Department;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;



@Repository
public class DepartmentRepository {

	@PersistenceContext
	private EntityManager entityManager;
	
			// CREATE
	
		public void createDepartment(Department department) {
			
			entityManager.persist(department);
		}
		
			// READ
		
		public Department readDepartment(Long id) {
			
			return entityManager.find(Department.class, id);
		}
		
			// DELETE
		
		public void deleteDepartment(Department department) {
			
			entityManager.remove(department);
		}
	
}
