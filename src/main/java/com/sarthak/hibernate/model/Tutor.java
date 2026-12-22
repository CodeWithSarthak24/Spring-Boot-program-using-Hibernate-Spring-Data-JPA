package com.sarthak.hibernate.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Table(name = "grras_student")
public class Tutor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "student_id")
	private Long id;

	@NotBlank(message = "{field.required}")
	@Size(min = 3, max = 100, message = "{field.size.invalid}")
	@Column(name = "student_name", nullable = false, length = 100)
	private String name;
	
	@NotBlank(message = "{field.required}")
	@Email
	@Size(min = 10, max = 100, message = "{field.email.invalid}")
	@Column(name = "student_email", nullable = false, length = 100, unique = true)
	private String email;
	
	@NotBlank(message = "{field.required}")
	@Pattern(regexp = "^[0-9]{10}$", message = "{field.phone.invalid}")
	@Column(name = "phone_number", nullable = false, length = 10, unique = true)
	private String number;
	
	@NotBlank(message = "{field.required}")
	@Size(min = 3, max = 100, message = "{field.size.invalid}")
	@Column(name = "student_course", nullable = false, length = 100)
	private String course;
	
	@NotNull(message = "{field.required}")
	@DecimalMin(value = "100.0", message = "{field.size.invalid}") 
	@DecimalMax(value = "100000.0", message = "{field.size.invalid}")
	@Column(name = "course_fee", nullable = false)
	private Double fee;
	
	@NotBlank(message = "{field.required}")
	@Size(min = 3, max = 100, message = "{field.size.invalid}")
	@Column(name = "student_city", nullable = false, length = 100)
	private String city;

	public Tutor(
		String name, String email, String number, String course, 
		Double fee,String city) {
		this.name = name;
		this.email = email;
		this.number = number;
		this.course = course;
		this.fee = fee;
		this.city = city;
	}
}
