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
public class CollegeStudentService {
	
	CollegeStudentRepository repository;
	CourseRepository courseRepository;
	
	// CREATE
	
//	@Transactional
//	public void createCollegeStudent(CollegeStudent collegeStudent) {
//		repository.createCollegeStudent(collegeStudent);
//	}
	
	 // CREATE
    @Transactional
    public void createCollegeStudent(CollegeStudent collegeStudent) {

        Set<Course> courses = new HashSet<>();

        for (Course course : collegeStudent.getListOfCourse()) {

            Course existingCourse =
                    courseRepository.readCourse(course.getEnrollmentNumber());

            if (existingCourse == null) {
                throw new RuntimeException(
                        "Course not found: " + course.getEnrollmentNumber());
            }

            courses.add(existingCourse);
        }

        collegeStudent.setListOfCourse(courses);

        repository.createCollegeStudent(collegeStudent);
    }

	
	
	
	
	// READ
	
	@Transactional
	public CollegeStudent readCollegeStudent(Long id) {
		
		CollegeStudent collegeStudent = 
				repository.readCollegeStudent(id);
		
		if(collegeStudent == null) {
		 throw new RuntimeException("Data not found");
		}
		return collegeStudent;
	}
	
	// UPDATE
	
	@Transactional
	public void updateCollegeStudent(
			CollegeStudent collegeStudent, Long id) {
		
		CollegeStudent updateCollegeStudent = repository.readCollegeStudent(id);
		
		updateCollegeStudent.setName(collegeStudent.getName());
		updateCollegeStudent.setLocation(collegeStudent.getLocation());
	}
	
	// DELETE
	
	@Transactional
	public void deleteCollegeStudent(Long id) {
		
		CollegeStudent collegeStudent = 
				repository.readCollegeStudent(id);
		
		if(collegeStudent == null) {
		 throw new RuntimeException("Data not found");
		}
		repository.deleteCollegeStudent(collegeStudent);	
	}

}
