package com.computershop.strategy;

import com.computershop.dto.SupportRequest;
import java.util.List;

public class RoundRobinStrategy implements RoutingStrategy {
    private int idx = 0;
    @Override
    public String assign(SupportRequest req, List<String> availableAgents) {
        if (availableAgents == null || availableAgents.isEmpty()) return null;
        String a = availableAgents.get(idx % availableAgents.size());
        idx++;
        return "ASSIGN:" + a;
    }
    @Override public String name() { return "ROUND_ROBIN"; }
}
