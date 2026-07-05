package com.homework.five.event;

public record UserNotificationEvent(UserEventName eventName, String email) {}
