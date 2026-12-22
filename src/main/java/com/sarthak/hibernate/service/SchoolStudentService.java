package com.sarthak.hibernate.service;


import org.springframework.stereotype.Service;
import com.sarthak.hibernate.model.SchoolStudent;
import com.sarthak.hibernate.repository.SchoolStudentRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class SchoolStudentService {

	SchoolStudentRepository repository;
	
	// CREATE
	
	@Transactional
	public void createSchoolStudent(SchoolStudent student) {
		repository.createSchoolStudent(student);
	}
	
	// READ
	
	@Transactional
	public SchoolStudent readSchoolStudent(Long id) {
		SchoolStudent student =	repository.readSchoolStudent(id);
		if (student == null) {
			throw new RuntimeException("Data not found");
		}
		return student;
	}
	
	// UPDATE
	
	@Transactional
	public void updateSchoolStudent(SchoolStudent student, Long id) {
		SchoolStudent updateStudent = repository.readSchoolStudent(id);
		
		updateStudent.setName(student.getName());
	}
	
	// DELETE
	
	@Transactional
	public void deleteSchoolStudent(Long id) {
		SchoolStudent student =	repository.readSchoolStudent(id);
		if (student == null) {
			throw new RuntimeException("Data not found");
		}
		repository.deleteSchoolStudent(student);
	}
	
	
}
