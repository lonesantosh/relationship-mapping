package com.nt.service;

import org.springframework.stereotype.Service;

import com.nt.model.Resume;

@Service
public interface IResumeService {

	public Resume addResume(int id,Resume resume);
	public Resume getResumeById(int id);
}
