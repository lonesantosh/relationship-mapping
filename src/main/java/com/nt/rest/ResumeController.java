package com.nt.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.model.Resume;
import com.nt.repo.IResumeRepository;
import com.nt.service.IResumeService;

@RestController
@RequestMapping("/resume")
public class ResumeController {

	@Autowired
	private IResumeService service;
	
	@PostMapping("/{id}/{resume}")
	public ResponseEntity<Resume> addResume(@PathVariable Integer id,@RequestBody Resume resume){
	
	return ResponseEntity.ok(service.addResume(id,resume));
	}
}
