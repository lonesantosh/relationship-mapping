package com.nt.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Applicant;
import com.nt.service.IApplicantService;

@RestController
@RequestMapping("/app")
public class ApplicantController {

	@Autowired
	private IApplicantService service;
	
	@PostMapping("/add")
	public Applicant addApplicant(@RequestBody Applicant app) {
//		String res=service.addApplicant(app);
//		return res;
		return service.addApplicant(app);
	}
	
	@GetMapping("/get/{id}")
	public Applicant getApplicantByIdValue(@PathVariable int id) {
		Applicant st=service.getApplicantById(id);
		return st;
	}
}
