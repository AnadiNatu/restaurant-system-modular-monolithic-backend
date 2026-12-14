package com.example.demo.modules.auth.controller;

import com.example.demo.infrastructure.email.EmailService;
import com.example.demo.modules.auth.domain.OtpStore;
import com.example.demo.modules.auth.dto.AuthDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/otp")
@RequiredArgsConstructor
public class OtpController {

    private final EmailService emailService;
    private final OtpStore otpStore;

    @PostMapping("/send")
    public ResponseEntity<String> sendOtp(@RequestParam String email) {
        emailService.sendOtpViaEmail(email);
        return ResponseEntity.ok("OTP sent to " + email);
    }

    @PostMapping("/verify")
    public ResponseEntity<String> verifyOtp(@Valid @RequestBody AuthDto.OtpVerifyRequest request) {
        boolean valid = emailService.validateOtp(request.getEmail(), request.getOtp());
        if (valid) {
            return ResponseEntity.ok("OTP verified successfully.");
        }
        return ResponseEntity.badRequest().body("Invalid or expired OTP.");
    }

}
