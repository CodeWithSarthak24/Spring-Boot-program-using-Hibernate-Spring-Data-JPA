package com.sarthak.hibernate.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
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
@Table(name = "profile_table")
public class Profile {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "profile_id")
	private Long id;
	
	// @Column(name = "user_bio", columnDefinition = "TEXT")
	@NotBlank(message = "Bio is must required")
	@Size(min = 3, max = 100, 
	message = "Bio must be between 3 and 100 characters")
	@Column(name ="user_bio", length = 100, nullable = false)
	private String bio;

	@OneToOne(cascade = CascadeType.ALL, optional = false)
	@JoinColumn(name = "user_id", nullable = false, unique = true)
	@JsonBackReference
	private User userId;

	public Profile(String bio, User userId) {
		this.bio = bio;
		this.userId = userId;
	}
}
