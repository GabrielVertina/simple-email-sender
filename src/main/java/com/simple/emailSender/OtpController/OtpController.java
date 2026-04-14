package com.simple.emailSender.OtpController;

import com.simple.emailSender.Service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/otp")
public class OtpController {
@Autowired
    private EmailService emailService;
@PostMapping("/send")
public String sendOtp(@RequestParam String email){
    String otp= emailService.SendOtpEmail(email);
return "Otp sent to "+ email+"(for demo, OTP" + otp +")";



}
}
