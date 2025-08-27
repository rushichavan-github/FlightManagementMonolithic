package com.RoyalAirways.FlightManagement.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender mailSender;
	
	@Async
	public void sendRegistrationEmail(String to, String firstName, String password) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Welcome to Royal Airlines – Your Journey Begins Here!");
        message.setText("Dear " + firstName + ",\n\n"
                + "Thank you for registering with Royal Airlines.\n\n"
                + "Here are your login credentials:\n"
                + "Username: " + to + "\n"
                + "Password: " + password + "\n\n"
                + "For your security, please change your password after your first login.\n\n"
                + "Regards,\nRoyalAirlines Team");

        mailSender.send(message);
    }

}
