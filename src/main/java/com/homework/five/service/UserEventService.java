package com.homework.five.service;

import org.springframework.stereotype.Service;

import com.homework.five.event.UserNotificationEvent;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserEventService {
	private final EmailService emailService;

	public void handle(UserNotificationEvent event) {
		switch (event.eventName()) {
		case CREATED -> handleCreated(event);
		case DELETED -> handleDeleted(event);
		default -> log.warn("Unknown event type: {}", event.eventName());
		}
	}

	private void handleCreated(UserNotificationEvent event) {
		emailService.send(event.email(), "Welcome to our service!",
				"Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан.");
		log.info("Sending email to {}", event.email());
	}

	private void handleDeleted(UserNotificationEvent event) {
		emailService.send(event.email(), "Account removal confirmation", "Здравствуйте! Ваш аккаунт был удалён");
		log.info("Sending email to {}", event.email());
	}
}
