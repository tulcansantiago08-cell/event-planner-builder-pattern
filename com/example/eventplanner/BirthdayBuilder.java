package com.example.eventplanner;

public class BirthdayBuilder implements EventBuilder {

    private Birthday birthday;

    @Override
    public void buildEvent(String name, String date, int guests) {
        birthday = new Birthday(name, date, guests, "Infantil");
    }

    @Override
    public Event getEvent() {
        return birthday;
    }
}