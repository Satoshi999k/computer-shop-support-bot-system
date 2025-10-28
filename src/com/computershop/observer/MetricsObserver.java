package com.computershop.observer;

import com.computershop.dto.SupportRequest;

public class MetricsObserver implements EventObserver {
    private int handledCount = 0;
    @Override
    public void onEvent(String eventType, SupportRequest req, String info) {
        if ("REQUEST_HANDLED".equals(eventType)) {
            handledCount++;
            System.out.println("[METRICS] total_handled=" + handledCount);
        }
    }
}
