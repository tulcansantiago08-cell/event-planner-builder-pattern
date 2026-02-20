package com.example.eventplanner;

import java.util.ArrayList;

public class EventManager {

    private ArrayList<Event> events = new ArrayList<>();

    public void addEvent(Event e) {
        events.add(e);
    }

    public Event getFirstEvent() {
        if (!events.isEmpty()) {
            return events.get(0);
        }
        return null;
    }
}