package com.demo.kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

	@KafkaListener(topics = "demo-topic", groupId = "learning-group")
	public void listen(String message) {
		System.out.println("Received: " + message);
	}
}
