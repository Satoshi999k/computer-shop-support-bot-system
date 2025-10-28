package com.computershop.observer;

import com.computershop.dto.SupportRequest;
import java.util.*;

public class EventManager {
    private final List<EventObserver> observers = new ArrayList<>();
    public void register(EventObserver o) { observers.add(o); }
    public void unregister(EventObserver o) { observers.remove(o); }
    public void publish(String eventType, SupportRequest req, String info) {
        for (EventObserver o : new ArrayList<>(observers)) o.onEvent(eventType, req, info);
    }
}
