package com.nt.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nt.model.Applicant;


public interface IApplicantRepository extends JpaRepository<Applicant, Integer> {

}
