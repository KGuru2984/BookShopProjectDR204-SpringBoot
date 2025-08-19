package com.online.bookshop.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.online.bookshop.DTO.UserDetails;
import com.online.bookshop.Service.CaptchaService;
import com.online.bookshop.Service.UserRegistrationService;

@CrossOrigin(origins="*")
@RestController
public class UserRegistrationController 
{
	@Autowired
	UserRegistrationService userService;
	
	@Autowired
	CaptchaService captchaService;
	
	@PostMapping("/newuser")
	public String newAddition(@RequestParam String p_username,@RequestParam String p_useremail,@RequestParam String p_userpassword,@RequestParam int p_usertype)
	{
		return userService.newUserRegistration(p_username, p_useremail, p_userpassword, p_usertype);
	}
	
	@PostMapping("/loginvalid")
	public ResponseEntity<String> login_validation(@RequestParam String p_useremail,@RequestParam String p_userpassword)
	{
		String message=userService.loginValidation(p_useremail, p_userpassword);
		if(message.startsWith("AV:"))
		{
			String[] m=message.split(":");
			return ResponseEntity.status(HttpStatus.OK).body(m[1]);
		}
		else if(message.startsWith("TL:"))
		{
			String[] m=message.split(":");
			return ResponseEntity.status(HttpStatus.LOCKED).body(m[1]);
		}
		else if(message.startsWith("EX:"))
		{
			String[] m=message.split(":");
			return ResponseEntity.status(HttpStatus.FORBIDDEN).body(m[1]);
		}
		else if(message.startsWith("NV:"))
		{
			String[] m=message.split(":");
			return ResponseEntity.status(HttpStatus.REQUEST_TIMEOUT).body(m[1]);
		}
		else if(message.startsWith("UE:"))
		{
			String[] m=message.split(":");
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(m[1]);
		}
		else if(message.startsWith("IP:"))
		{
			String[] m=message.split(":");
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(m[1]);
		}
		else
		{
		return null;
		}
	}
	
	@GetMapping("/getallusers")
	public List<UserDetails> view_allusers()
	{
		return userService.showAllUsers();
	}
	
	@GetMapping("/getalluserspage")
	public Page<UserDetails> view_user_pages(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size)
	{
		return userService.viewDetailsPaginating(page, size);
	}
	
	@PostMapping("/verify-captcha")
    public String verifyCaptcha(@RequestBody Map<String, String> request) {
        // Expecting JSON like: { "token": "CAPTCHA_RESPONSE" }
        String captchaResponse = request.get("token");

        if (captchaResponse == null || captchaResponse.trim().isEmpty()) {
            return "Captcha token missing";
        }

        boolean isValid = captchaService.verifyCaptcha(captchaResponse);

        return isValid ? "Captcha verified successfully" : "Captcha verification failed";
    }
	
	@PostMapping("/verify-otp")
	public String verify_otp(@RequestParam String p_useremail, @RequestParam int p_otpvalue)
	{
		return userService.VerifyOTP(p_useremail, p_otpvalue);
	}
	
	@PostMapping("/resend-otp")
	public String otpregenerate(@RequestParam String p_useremail)
	{
		return userService.ResendOTP(p_useremail);
	}
}
