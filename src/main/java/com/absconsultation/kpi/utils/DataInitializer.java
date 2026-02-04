package com.absconsultation.kpi.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.absconsultation.kpi.model.User;
import com.absconsultation.kpi.repository.UserRepository;

@Configuration
public class DataInitializer {
	
	@Autowired
	PasswordEncoder passwordEncoder;
    
    @Bean
    CommandLineRunner seedAdmin(UserRepository repo) {
    	
    	
    	
        return args -> {
            if (repo.count() == 0) {
                User admin = new User();
                admin.setName("Kasasira Joshua");
                admin.setEmail("joshkasasira@unoc.or.ug");
                admin.setPassword(passwordEncoder.encode("Admin@123"));
                admin.setRole(Role.ADMIN);
                admin.setContact("+256702123456");
                repo.save(admin);
            }
        };
    }
}