package com.example.user_service.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.user_service.service.MailService;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;



@Service
public class MailSenderServiceImpl implements MailService {

    @Autowired
    private JavaMailSender mailSender;

    // @Autowired
    // public MailSenderServiceImpl(JavaMailSender mailSender) {
    //     this.mailSender = mailSender;
    // }

    public void sendVerificationEmail(String to, String token) {
        String subject = "Email Verification";
        String confirmationUrl = "http://localhost:8080/api/auth/verify?token=" + token;
        String body = "Please click the following link to verify your email: " + confirmationUrl;

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(body);
        mailSender.send(message);
    }
}
