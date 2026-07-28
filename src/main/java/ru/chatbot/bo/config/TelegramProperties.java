package ru.chatbot.bo.config;

import lombok.AccessLevel;
import lombok.Data;
import lombok.experimental.FieldDefaults;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "telegrambots")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TelegramProperties {
	/**
	 * уникальный токен бота
	 */
	String botToken;

	/**
	 * пароль админа
	 */
	String adminPassword;

	/**
	 * Включен, отключен бот
	 */
	Boolean isBotEnabled;
}
