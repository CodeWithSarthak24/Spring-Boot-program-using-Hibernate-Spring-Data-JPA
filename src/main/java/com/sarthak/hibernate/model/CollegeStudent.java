package com.sarthak.hibernate.model;

import java.util.HashSet;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
@ToString

@Entity
@Table(name = "college_student")
public class CollegeStudent {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "enrollment_id")
	private Long enrollmentNumber;
	
	@NotBlank(message = "Name is required")
	@Size(min = 10, max = 100, 
			message = "Name must be between 10 and 100 characters")
	@Column(name = "student_name",
			 nullable = false, length = 100)
	private String name;
	
	@NotBlank(message = "Location is required")
	@Size(min = 10, max = 100, 
	message = "Location must be between 10 and 100 characters")
	@Column(name = "person_location",
			nullable = false, length = 100)
	private String location;
	
	@ManyToMany
	@JoinTable(
		name = "student_enrolled",
		joinColumns = @JoinColumn(name = "student_id"),
		inverseJoinColumns = @JoinColumn(name = "course_id")
		)
	private Set<Course> listOfCourse = new HashSet<>();

    public CollegeStudent(String name, String location) {
        this.name = name;
        this.location = location;
    }
}
