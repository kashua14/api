package com.absconsultation.kpi.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.absconsultation.kpi.model.User;
import com.absconsultation.kpi.payload.APIResponse;
import com.absconsultation.kpi.payload.LoginRequest;
import com.absconsultation.kpi.repository.UserRepository;
import com.absconsultation.kpi.security.JwtTokenProvider;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtTokenProvider tokenProvider;

	public ResponseEntity<APIResponse> login(LoginRequest payload) {
		
		Optional<User> userOpt = userRepository.findByEmail(payload.getEmail());
		
		if (!userOpt.isPresent()) {
			return ResponseEntity.badRequest().body(new APIResponse(false, "Invalid email or password", null));
		}
		
		try {
			Authentication authentication = authenticationManager
                    .authenticate(new UsernamePasswordAuthenticationToken(payload.getEmail(), payload.getPassword()));
            SecurityContextHolder.getContext().setAuthentication(authentication);

            User user = userOpt.get();
            String jwt = tokenProvider.generateToken(user.getId(), payload.getEmail(), user.getRole().name());

            return ResponseEntity.ok(new APIResponse(true, "Login successful", jwt));

        } catch (BadCredentialsException ex) {
            return ResponseEntity.badRequest().body(new APIResponse(false, "Invalid email or password", null));
        } catch (DisabledException ex) {
			return ResponseEntity.badRequest().body(new APIResponse(false, "User account is disabled", null));
		} catch (LockedException ex) {
			return ResponseEntity.badRequest().body(new APIResponse(false, "User account is locked", null));
		}
	}
	
}
