package ru.chatbot.bo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class ChatbotBoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChatbotBoApplication.class, args);
	}

}
