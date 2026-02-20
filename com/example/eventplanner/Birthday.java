package com.example.eventplanner;

public class Birthday extends Event {

    private String theme;

    public Birthday(String name, String date, int guests, String theme) {
        super(name, date, guests);
        this.theme = theme;
    }

    @Override
    public String getInfo() {
        return super.getInfo() + " | Tema: " + theme;
    }
}