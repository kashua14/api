package com.absconsultation.kpi.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.absconsultation.kpi.payload.APIResponse;
import com.absconsultation.kpi.payload.LoginRequest;
import com.absconsultation.kpi.service.AuthService;

@RestController
@RequestMapping("/api/auth")
//@CrossOrigin(origins = "http://localhost:5173")
@CrossOrigin(origins = "*")
public class AuthController {
	

	@Autowired
	private AuthService authService;
	
	@PostMapping("/login")
	public ResponseEntity<APIResponse> login(@RequestBody LoginRequest payload) {
		return authService.login(payload);
	}

}
