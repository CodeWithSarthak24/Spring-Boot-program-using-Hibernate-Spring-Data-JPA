package com.sarthak.hibernate.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
@Table(name = "school_class")
public class SchoolClass {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "class_id")
	private Long id;
	
	@NotBlank(message = "Class Name field must require")
	@Size(min = 5, max = 50, message = "{field.size.invalid}")
	@Column(name = "class_name", nullable = false, length = 50)
	private String name;
	
	@OneToMany(mappedBy = "schoolClass", cascade = CascadeType.PERSIST,
			fetch = FetchType.LAZY)
	@JsonManagedReference("schoolStudent")
	private List<SchoolStudent> schoolStudent = new ArrayList<>();

	public SchoolClass(String name, List<SchoolStudent> schoolStudent) {
		this.name = name;
		this.schoolStudent = schoolStudent;
	}
	
	// Helper Methods
	
	public void addStudentInDepartment(SchoolStudent student) {
		schoolStudent.add(student);
		// Add student into the list of class
		student.setSchoolClass(this);
		// Add department into the student
		// Here, this means the current Department object.
	}
	
	public void removeStudentFromDepartment(SchoolStudent student) {
		schoolStudent.remove(student);
		student.setSchoolClass(null);
	}
}
