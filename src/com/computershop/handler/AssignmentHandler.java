package com.computershop.handler;

import com.computershop.dto.SupportRequest;
import com.computershop.observer.EventManager;

public class AssignmentHandler extends SupportHandler {
    public AssignmentHandler(EventManager events) { super(events); }
    @Override protected boolean check(SupportRequest req) { return !req.handled; }
    @Override protected void act(SupportRequest req) {
        if (req.assignment != null && !req.assignment.isEmpty() && !req.assignment.equals("AUTO")) {
            req.handled = true; req.result = "TICKET_CREATED -> assigned to " + req.assignment;
            events.publish("REQUEST_HANDLED", req, "ticket created for " + req.assignment);
        } else if (req.assignment != null && req.assignment.equals("AUTO")) {
            // Already handled by bot
            events.publish("REQUEST_HANDLED", req, "auto handled");
        } else {
            req.handled = true; req.assignment = "general_support"; req.result = "TICKET_CREATED -> assigned to general_support";
            events.publish("REQUEST_HANDLED", req, "ticket created for general_support");
        }
    }
}
