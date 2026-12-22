package com.sarthak.hibernate.model;


import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "department_table")
public class Department {

	@Id
	@Column(name = "department_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Size(min = 3, max = 100, 
			message = "Department Name must be between 3 and 100 characters")
	@NotBlank(message = "Name is required")
	@Column(name = "department_name",
			 nullable = false, length = 100)
	private String name;
	
	@OneToMany(mappedBy = "department")
	@JsonIgnore
	private List<Person> listOfPerson = new ArrayList<>();
	
	// listOfPerson exists in your Java object, not as a physical column in your department_table.

	public Department(String name, List<Person> listOfPerson) {
		this.name = name;
		this.listOfPerson = listOfPerson;
	}	

}
