package com.sarthak.hibernate.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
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
@Table(name = "user_table")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id")
	private Long id;
	
	@NotBlank(message = "User name is must required")
	@Size(min = 3, max = 100, 
	message = "Name must be between 3 and 100 characters")
	@Column(name ="user_name", length = 100, nullable = false)
	private String name;
	
	@OneToOne(mappedBy = "userId",cascade = CascadeType.ALL)
	@JsonManagedReference
	private Profile profile;

	public User(String name) {
		this.name = name;
	}	
}
