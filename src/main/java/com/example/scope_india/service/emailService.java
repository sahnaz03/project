package com.example.scope_india.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class emailService {

    @Autowired
    private JavaMailSender mailSender;

    // @Async makes the email send in the background so the user doesn't have to wait for the page to load
    @Async
    public void sendRegistrationConfirmation(String toEmail, String studentName, String courseName) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("sahnasbeham.a@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Registration Successful - Scope India");

        String body = "Dear " + studentName + ",\n\n"
                + "Thank you for registering at Scope India!\n"
                + "We have successfully received your registration for the " + courseName + " course.\n\n"
                + "Best Regards,\n"
                + "Scope India Team";

        message.setText(body);
        mailSender.send(message);
    }

    // Add this new method inside your existing EmailService
    @Async
    public void sendOtpEmail(String toEmail, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("your_email@gmail.com");
        message.setTo(toEmail);
        message.setSubject("Your OTP for First Time Login - Scope India");

        String body = "Hello,\n\n"
                + "Your One Time Password (OTP) for first-time login is: " + otp + "\n\n"
                + "Please use this to set up your new account password.\n\n"
                + "Best Regards,\n"
                + "Scope India Team";

        message.setText(body);
        mailSender.send(message);
    }
}