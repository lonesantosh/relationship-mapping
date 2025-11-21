package com.nt.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nt.model.Applicant;
import com.nt.model.Resume;
import com.nt.repo.IApplicantRepository;
import com.nt.repo.IResumeRepository;

@Component
public class ResumeServiceImpl implements IResumeService {

	@Autowired
	private IResumeRepository repo;
	@Autowired
	private IApplicantRepository iApplicantRepository;
	
	@Override
	public Resume addResume(int id,Resume resume) {
		Optional<Applicant> opt=iApplicantRepository.findById(id);
		if(opt.isPresent()) {
			
			Applicant ap=opt.get();
			resume.setApplicant(ap);
			return repo.save(resume);
		}else {
	  throw new RuntimeException("Applicant not found with id "+id);
		}	
	}
	@Override
	public Resume getResumeById(int id) {
		Resume rr=repo.findById(id).get();
		return rr ;
	}
}
