package com.ecoquest.pattern.observer;

import org.springframework.stereotype.Component;

@Component
public class ConsoleNotificationObserver implements QuestObserver {
    @Override
    public void update(String message) {
        System.out.println("[NOTIFICATION] " + message);
    }
}
