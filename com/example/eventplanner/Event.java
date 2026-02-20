package com.example.eventplanner;

public abstract class Event implements Cloneable {

    protected String name;
    protected String date;
    protected int guests;

    public Event(String name, String date, int guests) {
        this.name = name;
        this.date = date;
        this.guests = guests;
    }

    public void setGuests(int guests) {
        this.guests = guests;
    }

    public String getInfo() {
        return name + " | Fecha: " + date + " | Invitados: " + guests;
    }

    @Override
    public Event clone() {
        try {
            return (Event) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}