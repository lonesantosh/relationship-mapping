package com.nt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.model.Resume;

public interface IResumeRepository extends JpaRepository<Resume, Integer> {

}
