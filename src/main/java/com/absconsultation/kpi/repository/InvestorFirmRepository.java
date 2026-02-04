package com.absconsultation.kpi.repository;

import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.absconsultation.kpi.model.InvestorFirm;
import com.absconsultation.kpi.model.User;
import com.absconsultation.kpi.utils.ApplicationStatus;

@Repository
public interface InvestorFirmRepository extends JpaRepository<InvestorFirm, Long> {

	Set<InvestorFirm> findByApplicationStatus(ApplicationStatus status);
	
	Set<InvestorFirm> findByContactPerson(User user);
}
