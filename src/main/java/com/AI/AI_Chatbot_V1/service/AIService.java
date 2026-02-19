package com.AI.AI_Chatbot_V1.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AIService {
	
	//It is a spring boot annotation used to read values from application.yml or application.properties and store them in java variables
	@Value("${ai.api.url}")
	private String apiUrl;
	
	@Value("${ai.api.key}")
	private String apiKey;
	
	private final RestTemplate restTemplate = new RestTemplate();
	
	public String getAIResponse(String message) {
		
		//HttpHeaders-Tell API that request body is JSON and add Authorization bearer<apikey>
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.setBearerAuth(apiKey);
		
		//Creates JSON request body, %s is replaced by actual user message
		String body="""
				{
					"model":"gpt-4.1-mini",
					"message":[
					{"role":"user","content":"%s"}
					]
				}
				""".formatted(message);
		
		//combines headers+body makes HTTP request packet
		HttpEntity<String> request = new HttpEntity<>(body,headers);
		
		//This calls AI API - sends POST request to AI API URL, waits for response and stores full HTTP response
		ResponseEntity<String> response= restTemplate.postForEntity(apiUrl, request, String.class);
		
		//Extracts response JSON text from API
		return response.getBody();
	}

	
}
