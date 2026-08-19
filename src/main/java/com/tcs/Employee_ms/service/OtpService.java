package com.tcs.Employee_ms.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.tcs.Employee_ms.dto.VerifyOtpRequest;
import com.tcs.Employee_ms.entity.User;
import com.tcs.Employee_ms.exception.InvalidOtpException;
import com.tcs.Employee_ms.exception.OtpExpiryException;
import com.tcs.Employee_ms.exception.UserNotFoundException;
import com.tcs.Employee_ms.repository.UserRepository;

@Service
public class OtpService {

    private UserRepository userRepository;

    public OtpService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String verifyOtp(VerifyOtpRequest verifyOtpRequest) {

        Optional<User> optionalUser =
                userRepository.findByEmail(verifyOtpRequest.getEmail());

        // USER DOES NOT EXIST
        if (optionalUser.isEmpty()) {
            throw new UserNotFoundException("User not found");
        }

        User user = optionalUser.get();

        // USER EXISTS BUT OTP IS NULL
        if (user.getOtp() == null) {
            throw new InvalidOtpException("OTP not found");
        }

        // OTP IS WRONG
        if (!user.getOtp().equals(verifyOtpRequest.getOtp())) {
            throw new InvalidOtpException("Invalid OTP");
        }

        // OTP IS EXPIRED
        if (user.getOtpexpirytime() == null ||
                LocalDateTime.now().isAfter(user.getOtpexpirytime())) {
            throw new OtpExpiryException("OTP is expired");
        }

        user.setVerified(true);
        user.setOtp(null);
        user.setOtpexpirytime(null);

        userRepository.save(user);

        return "OTP Verified Successfully";
    }
}