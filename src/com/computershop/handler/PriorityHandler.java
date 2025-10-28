package com.computershop.handler;

import com.computershop.dto.SupportRequest;
import com.computershop.observer.EventManager;

public class PriorityHandler extends SupportHandler {
    public PriorityHandler(EventManager events) { super(events); }
    @Override protected boolean check(SupportRequest req) { return !req.handled; }
    @Override protected void act(SupportRequest req) {
        String t = req.text.toLowerCase();
        if (t.contains("urgent") || t.contains("asap") || t.contains("account hacked")) {
            req.priority = 1; events.publish("PRIORITY_HIGH", req, "marked HIGH");
        } else if (t.contains("billing")) {
            req.priority = 2; events.publish("PRIORITY_MEDIUM", req, "marked MEDIUM");
        } else {
            events.publish("PRIORITY_LOW", req, "left LOW");
        }
    }
}
