package com.ashish.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = "EMPLOYEE_DATA")
@AllArgsConstructor
@NoArgsConstructor
@Data
@RequiredArgsConstructor
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer eid;
	@NonNull
	@Column(name = "ENAME")
	private String ename;
	@NonNull
	@Column(name = "ECOMPANY")
	private String ecompany;
	@NonNull
	@Column(name="ESAL")
	private Double esal;
}
