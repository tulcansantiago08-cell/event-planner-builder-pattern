package com.example.eventplanner;

public interface EventBuilder {
    void buildEvent(String name, String date, int guests);
    Event getEvent();
}