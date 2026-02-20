package com.example.eventplanner;

public class Wedding extends Event {

    private String decoration;

    public Wedding(String name, String date, int guests, String decoration) {
        super(name, date, guests);
        this.decoration = decoration;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " | Decoración: " + decoration;
    }
}