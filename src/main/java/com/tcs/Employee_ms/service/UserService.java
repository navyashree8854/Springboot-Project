package com.tcs.Employee_ms.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.tcs.Employee_ms.dto.RegisterRequest;
import com.tcs.Employee_ms.entity.User;
import com.tcs.Employee_ms.repository.UserRepository;
import com.tcs.Employee_ms.util.OtpGenerator;

@Service
public class UserService {

    private UserRepository userRepository;
    private EmailService emailService;
   


    public UserService(UserRepository userRepository, EmailService emailService, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.emailService = emailService;
		
	}


	public String register(RegisterRequest registerRequest) {

        Optional<User> optionalUser =
                userRepository.findByEmail(registerRequest.getEmail());

        if (optionalUser.isPresent()) {
            return "Email Already Exists";
        }else {
        	
        

        User user = new User();

        user.setName(registerRequest.getName());
        user.setEmail(registerRequest.getEmail());
        user.setPassword(registerRequest.getPassword());
        user.setRole("USER_ROLE");
        user.setVerified(false);

        String otp = OtpGenerator.generateOtp();

        user.setOtp(otp);
        user.setOtpexpirytime(LocalDateTime.now().plusMinutes(5));

        userRepository.save(user);

        emailService.sendOtp(registerRequest.getEmail(), otp);
		return "please check your email for otp";

        }
    }
}