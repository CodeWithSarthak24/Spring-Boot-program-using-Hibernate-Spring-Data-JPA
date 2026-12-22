package com.sarthak.hibernate.model;

import java.util.HashSet;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
@Entity
@Table(name = "course_table")
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "course_id")
	private Long enrollmentNumber;
	
	@NotBlank(message = "Course Name is required")
	@Size(min = 3, max = 100, 
			message = "Course Name must be between 3 and 100 characters")
	@Column(name = "course_name",
			 nullable = false, length = 100)
	private String name;
	
	@ManyToMany(mappedBy = "listOfCourse")
//	@JsonIgnore
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private Set<CollegeStudent> listOfCollegeStudent
				= new HashSet<>();

	public Course(String name) {
		this.name = name;
	}
// When creating a new course, we generally don't need to provide all the students immediately.
}
