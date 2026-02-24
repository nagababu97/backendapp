package com.example.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/webhook")
@CrossOrigin("http://localhost:4200")
public class WhatsappWebhookController {
	@GetMapping
	public String verifyWebhook(
			@RequestParam("hub.mode") String mode,
			@RequestParam("hub.verify_token") String token,
			@RequestParam("hub.challenge") String challenge) {
				
		String VERIFY_TOKEN = "myverifytoken";
		if("subscribe".equals(mode) && VERIFY_TOKEN.equals(token)) {
			return challenge;
		}
		return "verification failed";
	}
	@PostMapping
	public ResponseEntity<String> receiveMessage(@RequestBody String payload){
		System.out.println("Received payload: "+ payload);
		return ResponseEntity.ok("EVENT_RECEIVED");
	}
}
