package com.sarthak.hibernate.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

import com.sarthak.hibernate.booleanToStringConvertor.BooleanToStringConvertor;
import com.sarthak.hibernate.enumClass.StudentStatus;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.Convert;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "studnent")
public class Student {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long enrollmentNumber;
	private String name;
	@Column(name = "class")
	private String course;
	@Column(unique = true, nullable = false, length = 100, insertable = true, updatable = false)
	private String email;
	private LocalDate dob;
	private LocalDateTime admissionDate;
	@Column(name = "mark", nullable = false, precision = 5, scale = 2)
	private BigDecimal percentage;
	@Lob
	private String description;
	@Transient
	private String image;
	@Enumerated(EnumType.STRING)
	private StudentStatus status;
	@Convert(converter = BooleanToStringConvertor.class)
	private Boolean isMoniter;
	
	// Single student can have multiple address
	
	@Embedded
	@AttributeOverrides ({
		@AttributeOverride (
				name = "streetName",
				column = @Column(name = "current_streetName")
				),
		@AttributeOverride (
				name = "city",
				column = @Column(name = "current_city")
				),
		@AttributeOverride (
				name = "state",
				column = @Column(name = "current_state")
				),
		@AttributeOverride (
				name = "country",
				column = @Column(name = "current_country")
				),
		@AttributeOverride (
				name = "pincode",
				column = @Column(name = "current_pincode")
				)
	})
	private Address currentAddress;
	
	@Embedded
	@AttributeOverrides ({
		@AttributeOverride (
				name = "streetName",
				column = @Column(name = "permanent_streetName")
				),
		@AttributeOverride (
				name = "city",
				column = @Column(name = "permanent_city")
				),
		@AttributeOverride (
				name = "state",
				column = @Column(name = "permanent_state")
				),
		@AttributeOverride (
				name = "country",
				column = @Column(name = "permanent_country")
				),
		@AttributeOverride (
				name = "pincode",
				column = @Column(name = "permanent_pincode")
				)
	})
	private Address permanentAddress;
	
	// Collection of String
	// Student can have set of skills and in a skill section it have a student ID as a foreign key 
	
	@ElementCollection
	@CollectionTable(name = "studentSkill", 
	joinColumns = @JoinColumn(name = "enrollmentNumber"))
	private Set<String> skills;
	
	// Similarly we can create our collection of object 
}
