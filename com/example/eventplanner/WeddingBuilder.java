package com.example.eventplanner;

public class WeddingBuilder implements EventBuilder {

    private Wedding wedding;

    @Override
    public void buildEvent(String name, String date, int guests) {
        wedding = new Wedding(name, date, guests, "Elegante");
    }

    @Override
    public Event getEvent() {
        return wedding;
    }
}