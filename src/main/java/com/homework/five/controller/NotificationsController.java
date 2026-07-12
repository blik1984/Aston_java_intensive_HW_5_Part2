package com.homework.five.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.homework.five.event.UserNotificationEvent;
import com.homework.five.service.UserEventService;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/notifications")

public class NotificationsController {

	private final UserEventService service;

	@Operation
	(summary = "Отправить событие на емейл",
	description = "Отправляет переданное событие на указанный емейл")

	@PostMapping("/email")
	public ResponseEntity<Void> sendEmail(@RequestBody UserNotificationEvent event) {

		service.handle(event);

		return ResponseEntity.ok().build();
	}
}
