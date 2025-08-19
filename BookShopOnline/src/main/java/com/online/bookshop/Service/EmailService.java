package com.online.bookshop.Service;


import java.util.concurrent.CompletableFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailService 
{
	@Autowired
	private JavaMailSender mailSender;

	@Async
	public CompletableFuture<String> sendEmail(String to, String subject, String body)
	{
//		SimpleMailMessage message=new SimpleMailMessage();
//        message.setFrom("express2gk@gmail.com");
//        message.setTo(to);
//        message.setSubject(subject);
//        message.setText(body);
//        mailSender.send(message);
		try {
			MimeMessage message=mailSender.createMimeMessage();
			MimeMessageHelper helper =new MimeMessageHelper(message, true);
			
			helper.setFrom("express2gk@gmail.com");
			helper.setTo(to);
			helper.setSubject(subject);
			helper.setText(body, true);
			
			mailSender.send(message);
			//logMessage="Email sent successfully to "+ to;
			
			return CompletableFuture.completedFuture("Email sent successfully to " + to);	
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			//logMessage=e.getMessage();
			return CompletableFuture.completedFuture("Error sending email: " + e.getMessage());
		}
		
		
		
        
	}
}
