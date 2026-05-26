package com.security.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "employee")
@ToString
@Getter
@Setter
public class EmployeeModel {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(nullable = false)
	private Integer patient_id;
	
	@Column(nullable = false)
	private String name;
	
	@Column(nullable = false)
	@ToString.Exclude
	private LocalDate dateOfBirth;
	
	@Column(nullable = false, unique = true)
	private String email;
	
	@Column(nullable = false)
	private String gender;
	
	
}
