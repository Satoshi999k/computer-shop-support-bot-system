package com.computershop.strategy;

import com.computershop.dto.SupportRequest;
import java.util.List;

public interface RoutingStrategy {
    // returns instruction: e.g. "AUTO_REPLY:..." or "ASSIGN:agentName" or BOT_REPLY:...
    String assign(SupportRequest req, List<String> availableAgents);
    String name();
}
