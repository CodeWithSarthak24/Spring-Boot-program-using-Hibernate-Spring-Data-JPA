package com.sarthak.hibernate.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.sarthak.hibernate.model.Tutor;
import com.sarthak.hibernate.repository.TutorRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class TutorService {

	private final TutorRepository repository;
	
	// CREATE
	
	@Transactional
	public void createTutor(Tutor tutor) {
		repository.createStudent(tutor);
	}
	
	// READ
	
	@Transactional
	public Tutor readTutor(Long id) {
		return repository.readStudent(id);
	}
	
	// UPDATE
	
		@Transactional
		public void updateTutor(Long id, Tutor tutor) {
		
		Tutor updateTutor = repository.readStudent(id);
		
		updateTutor.setName(tutor.getName());
		updateTutor.setEmail(tutor.getEmail());
		updateTutor.setNumber(tutor.getNumber());
		updateTutor.setCourse(tutor.getCourse());
		updateTutor.setFee(tutor.getFee());
		updateTutor.setCity(tutor.getCity());
		
	}
	
	// DELETE
	
	@Transactional
	public void deleteTutor(Long id) {
		
		Tutor tutor = repository.readStudent(id);
		if(tutor == null) {
		throw new RuntimeException("Data not found");
		}
		repository.deleteStudent(tutor);
	}
	
	// PAGINATION
	
	@Transactional
	public List<Tutor> findAll(int page, int size){
		
		return repository.findAll(page, size);
	}
	
	// TOTAL STUDENT
	
	@Transactional
	public Long countTotalStudent() {
		return repository.countTotalStudent();
	}
}
