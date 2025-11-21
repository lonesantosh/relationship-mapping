package com.nt.service;

import org.springframework.stereotype.Service;

import com.nt.model.Applicant;

@Service
public interface IApplicantService {

	public Applicant addApplicant(Applicant app);
	public Applicant getApplicantById(int id);
	
}
