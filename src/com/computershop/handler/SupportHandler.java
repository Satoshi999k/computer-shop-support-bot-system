package com.computershop.handler;

import com.computershop.dto.SupportRequest;
import com.computershop.observer.EventManager;

public abstract class SupportHandler {
    protected SupportHandler next;
    protected final EventManager events;
    public SupportHandler(EventManager events) { this.events = events; }
    public SupportHandler setNext(SupportHandler next) { this.next = next; return next; }

    public void handle(SupportRequest req) {
        if (!check(req)) {
            events.publish(this.getClass().getSimpleName() + ":SKIP", req, "skipped");
            if (next != null) next.handle(req);
            else events.publish("UNHANDLED", req, "no further handlers");
        } else {
            events.publish(this.getClass().getSimpleName() + ":RUN", req, "handling");
            act(req);
            if (!req.handled && next != null) next.handle(req);
        }
    }

    protected abstract boolean check(SupportRequest req);
    protected abstract void act(SupportRequest req);
}
