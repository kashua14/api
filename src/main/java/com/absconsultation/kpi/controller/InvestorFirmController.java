package com.absconsultation.kpi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.absconsultation.kpi.payload.APIResponse;
import com.absconsultation.kpi.payload.InvestorFirmPayload;
import com.absconsultation.kpi.security.CurrentUser;
import com.absconsultation.kpi.security.UserPrincipal;
import com.absconsultation.kpi.service.InverstorFirmService;
import com.absconsultation.kpi.utils.ApplicationStatus;

@RestController
@RequestMapping("/api/investor-firms")
//@CrossOrigin(origins = "http://localhost:5173")
@CrossOrigin(origins = "*")
public class InvestorFirmController {
	
	@Autowired
	private InverstorFirmService applicationService;

	@PostMapping
	public ResponseEntity<APIResponse> saveApplication(@RequestBody InvestorFirmPayload payload) {
		return applicationService.saveApplication(payload);
		
	}
	
	@GetMapping
	public List<InvestorFirmPayload> getApplicationsByStatus(@RequestParam(name = "status", required = false) ApplicationStatus status) {
		return applicationService.getAllInvestorFirms(status);
	}
	
	@GetMapping("/my-applications")
	public List<InvestorFirmPayload> getApplicationsByStatus(@CurrentUser UserPrincipal currentUser) {
		return applicationService.getMyApplications(currentUser);
	}

}
