package com.tcs.Employee_ms.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tcs.Employee_ms.dto.RegisterRequest;
import com.tcs.Employee_ms.dto.VerifyOtpRequest;
import com.tcs.Employee_ms.service.OtpService;
import com.tcs.Employee_ms.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;
    private OtpService otpService;

    // CONSTRUCTOR INJECTION
    public UserController(UserService userService, OtpService otpService) {
        this.userService = userService;
        this.otpService = otpService;
    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest registerRequest) {
        return userService.register(registerRequest);
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestBody VerifyOtpRequest verifyOtpRequest) {
        return otpService.verifyOtp(verifyOtpRequest);
    }
}