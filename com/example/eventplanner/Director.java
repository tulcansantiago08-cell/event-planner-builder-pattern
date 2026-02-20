package com.example.eventplanner;

public class Director {

    public void construct(EventBuilder builder, String name, String date, int guests) {
        builder.buildEvent(name, date, guests);
    }
}