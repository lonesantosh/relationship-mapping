package com.nt.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Resume {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer id;
	private String content;
	

//	@JoinColumn(name="applicantId",nullable = false)//mean applicantId can't be null
	@OneToOne(mappedBy = "resume")
	@JsonIgnore
	private Applicant applicant;// applicant replace by applicantId when storing
}
