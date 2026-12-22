package com.sarthak.hibernate.service;

import org.springframework.stereotype.Service;
import com.sarthak.hibernate.model.SchoolClass;
import com.sarthak.hibernate.model.SchoolStudent;
import com.sarthak.hibernate.repository.SchoolClassRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class SchoolClassService {

	SchoolClassRepository repository;
	
	
	// CREATE
	
	@Transactional
	public void createSchoolClass(SchoolClass schoolClass) {
		

	    for (SchoolStudent student : schoolClass.getSchoolStudent()) {
	        student.setSchoolClass(schoolClass);
	    }
		repository.createSchoolClass(schoolClass);
	}
	
	// READ
	
	@Transactional
	public SchoolClass readSchoolClass(Long id) {
		SchoolClass schoolClass = repository.readSchoolClass(id);
		if (schoolClass == null) {
			throw new RuntimeException("Data not found");
		}
		return schoolClass;
	}
	
	// UPDATE
	
	@Transactional
	public void updateSchoolClass(SchoolClass schoolClass, Long id) {
		SchoolClass updateSchoolClass = repository.readSchoolClass(id);
		
		updateSchoolClass.setName(schoolClass.getName());
	}
	
	// DELETE
	
	@Transactional
	public void deleteSchoolClass(Long id) {
		SchoolClass schoolClass = repository.readSchoolClass(id);
		if (schoolClass == null) {
			throw new RuntimeException("Data not found");
		}
		repository.deleteSchoolClass(schoolClass);
	}
	
	
}
