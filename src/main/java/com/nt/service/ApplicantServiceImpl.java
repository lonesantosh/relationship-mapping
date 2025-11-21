package com.nt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nt.model.Applicant;
import com.nt.model.Resume;
import com.nt.repo.IApplicantRepository;

@Component
public class ApplicantServiceImpl implements IApplicantService {

	@Autowired
	private IApplicantRepository repo;
	
	@Override
	public Applicant addApplicant(Applicant  app) {
		Resume resume=app.getResume();
		if(resume!=null) {
			resume.setApplicant(app);
		}
	//	int id=repo.save(app).getId();
		//return "student is saved with id "+id;
		return repo.save(app);
	}
	
	@Override
	public Applicant getApplicantById(int id) {
		
		return repo.findById(id).orElse(null);
	}	
}
