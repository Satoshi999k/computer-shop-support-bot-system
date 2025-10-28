package com.computershop.handler;

import com.computershop.dto.SupportRequest;
import com.computershop.observer.EventManager;
import com.computershop.strategy.RoutingStrategy;
import java.util.List;

public class TriageHandler extends SupportHandler {
    private RoutingStrategy routingStrategy;
    private final List<String> agents;
    public TriageHandler(EventManager events, RoutingStrategy strategy, List<String> agents) {
        super(events); this.routingStrategy = strategy; this.agents = agents;
    }
    public void setRoutingStrategy(RoutingStrategy s) { this.routingStrategy = s; events.publish("ROUTING_STRATEGY_CHANGED", null, s.name()); }
    @Override protected boolean check(SupportRequest req) { return !req.handled; }
    @Override protected void act(SupportRequest req) {
        String assigned = routingStrategy.assign(req, agents);
        if (assigned != null) {
            if (assigned.startsWith("AUTO_REPLY") || assigned.startsWith("BOT_REPLY")) {
                req.handled = true; req.assignment = "AUTO"; req.result = assigned.substring(assigned.indexOf(":") + 1).trim();
                events.publish("AUTO_RESPONDED", req, req.result);
            } else if (assigned.startsWith("ASSIGN:")) {
                req.assignment = assigned.substring("ASSIGN:".length());
                events.publish("ROUTED", req, "to " + req.assignment + " via " + routingStrategy.name());
            } else {
                req.assignment = "UNASSIGNED"; events.publish("ROUTING_UNKNOWN", req, assigned);
            }
        } else {
            events.publish("NO_ROUTE", req, "no assignment made");
        }
    }
}
