package com.sarthak.hibernate.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.sarthak.hibernate.model.CollegeStudent;
import com.sarthak.hibernate.model.Course;
import com.sarthak.hibernate.repository.CollegeStudentRepository;
import com.sarthak.hibernate.repository.CourseRepository;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class CourseService {

	
	CourseRepository repository;
	CollegeStudentRepository studentRepository;
	
	// CREATE
	
//	@Transactional
//	public void createCourse(Course course) {
//		repository.createCourse(course);
//	}
	
	   // CREATE
    @Transactional
    public void createCourse(Course course) {

        Set<CollegeStudent> students = new HashSet<>();

        for (CollegeStudent student : course.getListOfCollegeStudent()) {

            CollegeStudent existingStudent =
                    studentRepository.readCollegeStudent(
                            student.getEnrollmentNumber());

            if (existingStudent == null) {
                throw new RuntimeException(
                        "Student not found: " + student.getEnrollmentNumber());
            }

            students.add(existingStudent);
        }

	 // Assign actual database students to the course
        course.setListOfCollegeStudent(students);

        // Save the course
        repository.createCourse(course);

        // Update the owning side
        for (CollegeStudent student : students) {
            student.getListOfCourse().add(course);
        }
        
        // Synchronize inverse side
//        course.setListOfCollegeStudent(students);
    }
	
	
	// READ
	
	@Transactional
	public Course readCourse(Long id) {
		
		Course course = 
				repository.readCourse(id);
		
		if(course == null) {
		 throw new RuntimeException("Data not found");
		}
		return course;
	}
	
	// UPDATE
	
	@Transactional
	public void updateCourse(Course course, Long id) {
		
		Course updateCourse = repository.readCourse(id);
		
		updateCourse.setName(course.getName());

	}
	
	// DELETE
	
	@Transactional
	public void deleteCourse(Long id) {
		
		Course course = 
				repository.readCourse(id);
		
		if(course == null) {
		 throw new RuntimeException("Data not found");
		}
		repository.deleteCourse(course);	
	}

}
