package com.demo.kafka.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.kafka.service.KafkaProducerService;

@RestController
public class MessageController {

	private final KafkaProducerService kafkaProducerService;
	
	public MessageController(KafkaProducerService kafkaProducerService) {
		this.kafkaProducerService = kafkaProducerService;
	}
	
	@GetMapping("/publish")
	public String publish(@RequestParam String message) {
		kafkaProducerService.sendMessage(message);
		return "Message published : " + message;
	}
}
