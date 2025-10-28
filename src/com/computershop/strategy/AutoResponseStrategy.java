package com.computershop.strategy;

import com.computershop.dto.SupportRequest;
import java.util.List;

public class AutoResponseStrategy implements RoutingStrategy {
    @Override
    public String assign(SupportRequest req, List<String> availableAgents) {
        String t = req.text.toLowerCase();
        if (t.contains("how to") || t.contains("reset") || t.contains("password") || t.contains("warranty")) {
            return "AUTO_REPLY: Please check our help center at /help or FAQ for common instructions.";
        }
        return null;
    }
    @Override public String name() { return "AUTO_RESPONSE"; }
}
