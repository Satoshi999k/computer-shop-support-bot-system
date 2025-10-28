package com.computershop.strategy;

import com.computershop.dto.SupportRequest;
import java.util.List;

public class SkillBasedStrategy implements RoutingStrategy {
    @Override
    public String assign(SupportRequest req, List<String> availableAgents) {
        String t = req.text.toLowerCase();
        if (t.contains("billing") || t.contains("invoice")) {
            for (String a : availableAgents) if (a.toLowerCase().contains("billing")) return "ASSIGN:" + a;
        }
        if (t.contains("hack") || t.contains("security")) {
            for (String a : availableAgents) if (a.toLowerCase().contains("security")) return "ASSIGN:" + a;
        }
        // prefer hardware specialists for hardware category
        if (req.category != null && req.category.equalsIgnoreCase("hardware")) {
            for (String a : availableAgents) if (a.toLowerCase().contains("hardware") || a.toLowerCase().contains("tech")) return "ASSIGN:" + a;
        }
        return (availableAgents == null || availableAgents.isEmpty()) ? null : "ASSIGN:" + availableAgents.get(0);
    }
    @Override public String name() { return "SKILL_BASED"; }
}
