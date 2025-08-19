package com.online.bookshop.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.online.bookshop.DTO.UserDetails;
import com.online.bookshop.Repository.UserRegistrationRepository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

@Service
public class UserRegistrationService 
{
	@Autowired
	UserRegistrationRepository UserRegistrationRepo;
	
	@Autowired
	EmailService emails;
	
	public String newUserRegistration(String p_username,String p_useremail,String p_userpassword,int p_usertype)
	{
		String message=UserRegistrationRepo.newUser(p_username, p_useremail, p_userpassword, p_usertype);
		System.out.println(message);
		int uid=0;
		String logMessage="";
		if(message.contains("|") && message!=null)
		{
			String[] split_message=message.split("\\|");
			
			String to=split_message[2];
			String uname=split_message[1];
			String otp=split_message[3];
			uid=Integer.parseInt(split_message[4]); 
			String subject = "Welcome to Online Bookshop - Verify Your Email with OTP";
			String emailMessage = "Dear " + uname + ", <br><br>"
			        + "Thank you for registering with <strong>Online Bookshop</strong>.<br>"
			        + "Your registration was successful! <br><br>"
			        + "To complete your registration, please verify your email using the OTP provided below:<br><br>"
			        + "<strong>OTP: " + otp + "</strong><br><br>"
			        + "This OTP is valid for 2 minutes.<br><br>"
			        + "Happy Reading!<br>"
			        + "<em>Team Online Bookshop</em>";
			
			logMessage=emails.sendEmail(to, subject, emailMessage).join();
			UserRegistrationRepo.logEmail(uid,logMessage,"Y");
			return split_message[0].trim();
		}
		else
		{
			UserRegistrationRepo.logEmail(uid,logMessage,"N");
			return message;	
		}
		
	}
	
	public String loginValidation(String p_useremail,String p_userpassword)
	{
		return UserRegistrationRepo.userValidation(p_useremail, p_userpassword);
	}
	
	public List<UserDetails> showAllUsers()
	{
		return UserRegistrationRepo.viewAllUsers();
	}
	
	public Page<UserDetails> viewDetailsPaginating(int page,int size)
	{
		Pageable pageable = PageRequest.of(page, size,Sort.by("userid").descending());
		List<UserDetails> result=UserRegistrationRepo.viewAllUsers();
		
		
		
	    int start = (int) pageable.getOffset();
	    int end = Math.min(start + pageable.getPageSize(), result.size());
	    
	

	    if (start >= result.size()) {
	        return new PageImpl<>(List.of(), pageable, result.size());
	    }

	    List<UserDetails> pagedUsers = result.subList(start, end);
	    return new PageImpl<>(pagedUsers, pageable, result.size());
	}
	
	public String VerifyOTP(String p_useremail,int p_otpvalue)
	{
		return UserRegistrationRepo.otpValidation(p_useremail, p_otpvalue);
	}
	
	public String ResendOTP(String p_useremail)
	{
		String subject = "Verify Your Email – New OTP from Online Bookshop";
		String v_message=UserRegistrationRepo.otpRegeneration(p_useremail);
		String[] v_split_message=v_message.split(":");
		String resendOtpMessage = "Dear " + v_split_message[0] + ", <br><br>"
			    + "Your email address is not yet verified with <strong>Online Bookshop</strong>.<br><br>"
			    + "To complete your registration and access your account, please verify your email using the OTP below:<br><br>"
			    + "<strong>OTP: " + v_split_message[1] + "</strong><br><br>"
			    + "This OTP is valid for 2 minutes. A new OTP will be sent automatically until your email is successfully verified.<br><br>"
			    + "Happy Reading!<br>"
			    + "<em>Team Online Bookshop</em>";
		String logMessage=emails.sendEmail(p_useremail, subject, resendOtpMessage).join();
		return logMessage;
	}
}
