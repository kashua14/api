package com.absconsultation.kpi.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.absconsultation.kpi.model.InvestorFirm;
import com.absconsultation.kpi.model.User;
import com.absconsultation.kpi.payload.APIResponse;
import com.absconsultation.kpi.payload.InvestorFirmPayload;
import com.absconsultation.kpi.repository.InvestorFirmRepository;
import com.absconsultation.kpi.repository.UserRepository;
import com.absconsultation.kpi.security.UserPrincipal;
import com.absconsultation.kpi.utils.ApplicationStatus;

@Service
public class InverstorFirmService {

	@Autowired
	private InvestorFirmRepository investorFirmRepository;

	@Autowired
	private UserRepository userRepository;

	public ResponseEntity<APIResponse> saveApplication(InvestorFirmPayload payload) {
		// check if the user has already applied

		try {
			Optional<User> existingApplication = payload.getContactPerson() != null
					&& payload.getContactPerson().getEmail() != null
							? userRepository.findByEmail(payload.getContactPerson().getEmail())
							: Optional.empty();

			InvestorFirm toSave = new InvestorFirm();
			if (!existingApplication.isPresent()) {
				// create new user
				User contactPerson = new User();
				contactPerson.setName(payload.getContactPerson().getName());
				contactPerson.setEmail(payload.getContactPerson().getEmail());
				contactPerson.setContact(payload.getContactPerson().getContact());
				contactPerson.setBackupContact(payload.getContactPerson().getBackupContact());

				userRepository.save(contactPerson);
				toSave.setContactPerson(contactPerson);
			}

			toSave.setName(payload.getName());
			toSave.setLocation(payload.getLocation());
			toSave.setDescription(payload.getDescription());
			investorFirmRepository.save(toSave);

			return ResponseEntity.ok(new APIResponse(true, "Application submitted successfully"));
		} catch (Exception e) {
			return ResponseEntity.ok(
					new APIResponse(false, "An error occurred while submitting the application: " + e.getMessage()));
		}

	}

	public List<InvestorFirmPayload> getAllInvestorFirms(ApplicationStatus status) {
		List<InvestorFirmPayload> result = new ArrayList<>();

		Set<InvestorFirm> firms = status != null ? investorFirmRepository.findByApplicationStatus(status)
				: investorFirmRepository.findAll().stream().collect(java.util.stream.Collectors.toSet());

		for (InvestorFirm firm : firms) {
			InvestorFirmPayload payload = new InvestorFirmPayload();
			payload.setId(firm.getId());
			payload.setName(firm.getName());
			payload.setLocation(firm.getLocation());
			payload.setDescription(firm.getDescription());
			payload.setApplicationStatus(firm.getApplicationStatus());

			User contactPerson = firm.getContactPerson();
			if (contactPerson != null) {
				com.absconsultation.kpi.payload.UserPayload contactPayload = new com.absconsultation.kpi.payload.UserPayload();
				contactPayload.setId(contactPerson.getId());
				contactPayload.setName(contactPerson.getName());
				contactPayload.setEmail(contactPerson.getEmail());
				contactPayload.setContact(contactPerson.getContact());
				contactPayload.setBackupContact(contactPerson.getBackupContact());

				payload.setContactPerson(contactPayload);
			}

			result.add(payload);

		}

		return result;

	}

	public ResponseEntity<APIResponse> updateInvestorFirmStatus(Long firmId, String status) {
		Optional<InvestorFirm> firmOpt = investorFirmRepository.findById(firmId);

		if (!firmOpt.isPresent()) {
			return ResponseEntity.ok(new APIResponse(false, "Investor firm not found"));
		}

		InvestorFirm firm = firmOpt.get();
		try {
			firm.setApplicationStatus(ApplicationStatus.valueOf(status));
			investorFirmRepository.save(firm);
			return ResponseEntity.ok(new APIResponse(true, "Investor firm status updated successfully"));
		} catch (Exception e) {
			return ResponseEntity
					.ok(new APIResponse(false, "An error occurred while updating status: " + e.getMessage()));
		}
	}

	public List<InvestorFirmPayload> getMyApplications(UserPrincipal userPrincipal) {
		List<InvestorFirmPayload> result = new ArrayList<>();

		Optional<User> userOpt = userRepository.findByEmail(userPrincipal.getEmail());
		if (!userOpt.isPresent()) {
			return result;
		}

		User user = userOpt.get();
		Set<InvestorFirm> firms = investorFirmRepository.findByContactPerson(user);

		for (InvestorFirm firm : firms) {
			InvestorFirmPayload payload = new InvestorFirmPayload();
			payload.setId(firm.getId());
			payload.setName(firm.getName());
			payload.setLocation(firm.getLocation());
			payload.setDescription(firm.getDescription());
			payload.setApplicationStatus(firm.getApplicationStatus());

			User contactPerson = firm.getContactPerson();
			if (contactPerson != null) {
				com.absconsultation.kpi.payload.UserPayload contactPayload = new com.absconsultation.kpi.payload.UserPayload();
				contactPayload.setId(contactPerson.getId());
				contactPayload.setName(contactPerson.getName());
				contactPayload.setEmail(contactPerson.getEmail());
				contactPayload.setContact(contactPerson.getContact());
				contactPayload.setBackupContact(contactPerson.getBackupContact());

				payload.setContactPerson(contactPayload);
			}

			result.add(payload);

		}

		return result;
		
	}
}
