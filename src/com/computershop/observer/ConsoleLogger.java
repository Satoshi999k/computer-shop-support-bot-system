package com.computershop.observer;

import com.computershop.dto.SupportRequest;

public class ConsoleLogger implements EventObserver {
    @Override
    public void onEvent(String eventType, SupportRequest req, String info) {
        System.out.println("[LOG] " + eventType + " -> " + (req != null ? req.id : "null") + " : " + info);
    }
}
