package com.computershop.observer;

import com.computershop.dto.SupportRequest;

public class EmailNotifier implements EventObserver {
    @Override
    public void onEvent(String eventType, SupportRequest req, String info) {
        System.out.println("[EMAIL] " + eventType + " -> notify ops: " + info);
    }
}
