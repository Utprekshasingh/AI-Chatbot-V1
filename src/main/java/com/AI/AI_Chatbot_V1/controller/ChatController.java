package com.AI.AI_Chatbot_V1.controller;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.AI.AI_Chatbot_V1.dtos.ChatRequest;
import com.AI.AI_Chatbot_V1.dtos.ChatResponse;
import com.AI.AI_Chatbot_V1.service.AIService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

	private AIService aiService;
	
	public ChatResponse chat(@RequestBody ChatRequest chatRequest) {
		String reply = aiService.getAIResponse(chatRequest.getMessage());
		return new ChatResponse(reply);
	}
}
