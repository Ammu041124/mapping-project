package com.example.async.controller;

import com.example.async.service.EmailService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailController {

    private final EmailService emailService;

    public EmailController(EmailService emailService) {
        this.emailService = emailService;
    }

    @GetMapping("/send")
    public String sendEmail() {

        emailService.sendEmail();

        return "Email request received:"+Thread.currentThread().getName();
    }
}