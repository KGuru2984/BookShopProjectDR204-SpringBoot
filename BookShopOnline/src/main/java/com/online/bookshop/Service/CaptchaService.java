package com.online.bookshop.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;

@Service
public class CaptchaService {
	
	 private final WebClient webClient;
	 
	  @Value("${google.recaptcha.secret}")
	  private String secretKey;
	  
	  public CaptchaService(WebClient.Builder webClientBuilder) {
	        this.webClient = webClientBuilder.baseUrl("https://www.google.com/recaptcha/api").build();
	  }
	  
	  public boolean verifyCaptcha(String captchaResponse) {
	        Map<String, Object> apiResponse = webClient.post()
	                .uri("/siteverify?secret={secret}&response={response}", secretKey, captchaResponse)
	                .retrieve()
	                .bodyToMono(new ParameterizedTypeReference<Map<String, Object>>() {}) // No DTO — directly parse into Map
	                .block();

	        if (apiResponse == null) {
	            return false;
	        }

	        Object success = apiResponse.get("success");
	        return success instanceof Boolean && (Boolean) success;
	    }
	 
}
