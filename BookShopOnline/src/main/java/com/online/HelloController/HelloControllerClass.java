package com.online.HelloController;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloControllerClass 
{

	@GetMapping("/MessageDetails")
	public String m1()  // Service or Business Logic Layer
	{
		return "Hello World!";
	}
	
}

// http://localhost:2911/MessageDetails