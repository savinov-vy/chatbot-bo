package ru.chatbot.bo;

import io.camunda.client.CamundaClient;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
@AllArgsConstructor
public class EventProcessStarter {

    private CamundaClient camundaClient;

    @Scheduled(fixedRate = 1, timeUnit = TimeUnit.MINUTES)
    public void publishUserRegistered() {
        String userId = "159";
        String email = "user@email.com";
        camundaClient.newPublishMessageCommand()
                .messageName("user-registered-event") // ← уникальное имя
                .correlationKey(userId)
                .variables(Map.of(
                        "userId", userId,
                        "email", email,
                        "registeredAt", LocalDateTime.now().toString()
                ))
                .send()
                .join();
        log.info("Message 'user-registered' published for user: {}", userId);
    }
}

