package com.sarthak.hibernate.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)

@Entity
@Table(name = "person_table")
public class Person {
	
	@Id
	@Column(name = "person_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Size(min = 3, max = 100, 
			message = "Name must be between 3 and 100 characters")
	@NotBlank(message = "Name is required")
	@Column(name = "person_name",
			 nullable = false, length = 100)
	private String name;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Please enter a valid email")
	@Column(name = "person_email", 
			unique = true, nullable = false, length = 100)
	private String email;
	
	@NotBlank(message = "Location is required")
	@Column(name = "person_location",
			nullable = false, length = 100)
	private String location;
	
	@NotBlank(message = "Contact number is required")
	@Pattern(regexp = "^[0-9]{10}$", 
	message = "Contact must be a valid 10-digit number")
	@Column(name = "person_contact", 
			unique = true, nullable = false, length = 10)
	private String contact;
	
	@Version
	private Long version;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "department_id", nullable = false)
	private Department department;
	
	public Person(String name, String email,
            	String location, String contact, Department department) {
		this.name = name;
		this.email = email;
		this.location = location;
		this.contact = contact;
		this.department = department;
		}	
	}

/*
Remember: 
	
Protected constructor = Hibernate can use it, 
but unrelated application classes cannot directly create empty Person objects.

- Inside the same package: You can call new Person().
- Outside the package: You cannot directly call new Person().
- Hibernate: Can still use the protected constructor to create the entity.

 
@ManyToOne(optional = false)
@JoinColumn(name = "department_id", nullable = false)
private Department department;

mean : Now every Person must have a Department.

- optional = false expresses the relationship requirement at the JPA level.
- nullable = false expresses the constraint at the database level.

*/