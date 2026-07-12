package com.homework.five;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import com.homework.five.event.UserNotificationEvent;
import com.homework.five.service.KafkaTopics;
import com.homework.five.service.UserEventService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@Slf4j
@RequiredArgsConstructor
public class UserEventListener {

	private final UserEventService service;

	@KafkaListener(topics = KafkaTopics.USER_NOTIFICATIONS, groupId = "user-events-group")
	public void listen(UserNotificationEvent event) {
		log.info("Получено событие: {}", event);
		service.handle(event);
	}
}
