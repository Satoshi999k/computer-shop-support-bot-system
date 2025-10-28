package com.computershop.observer;

import com.computershop.dto.SupportRequest;

public interface EventObserver {
    void onEvent(String eventType, SupportRequest req, String info);
}
