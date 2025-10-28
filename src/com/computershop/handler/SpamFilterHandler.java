package com.computershop.handler;

import com.computershop.dto.SupportRequest;
import com.computershop.observer.EventManager;
import java.util.*;

public class SpamFilterHandler extends SupportHandler {
    private final List<String> blacklist = Arrays.asList("buy now", "click here", "free money");
    public SpamFilterHandler(EventManager events) { super(events); }
    @Override protected boolean check(SupportRequest req) { return true; }
    @Override protected void act(SupportRequest req) {
        String t = req.text.toLowerCase();
        for (String bad : blacklist) if (t.contains(bad)) {
            req.handled = true; req.result = "REJECTED: spam";
            events.publish("SPAM_DETECTED", req, "rejected as spam");
            return;
        }
        events.publish("SPAM_OK", req, "no spam");
    }
}
