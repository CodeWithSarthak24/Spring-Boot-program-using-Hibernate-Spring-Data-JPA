package com.sarthak.hibernate.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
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
@Table(name = "student_two")
public class SchoolStudent {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "student_id")
	private Long id;
	
	@NotBlank(message = "Name field must require")
	@Size(min = 5, max = 100, message = "{field.size.invalid}")
	@Column(name = "student_name", nullable = false, length = 100)
	private String name;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "schoolClassId")
	@JsonBackReference("schoolStudent")
	private SchoolClass schoolClass;

	public SchoolStudent(String name, SchoolClass schoolClass) {
		this.name = name;
		this.schoolClass = schoolClass;
	}
	
	@JsonProperty("schoolClassId")
	public Long getSchoolClassId() {
//	    return schoolClass.getId();
		 return schoolClass != null ? schoolClass.getId() : null;
	}
	
	// Hibernate does not call this method. 
	// Jackson calls this getter automatically during JSON serialization.
}


// Spring Boot automatically converts your placeholder 
// "{field.size.invalid}" into "Please enter between 5 and 100 characters." 
// whenever validation fails.