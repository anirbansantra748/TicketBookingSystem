package TicketBookingSystem.models;

public class Event {
    private int eventId;
    private String eventName;
    private String eventDate;
    private String location;
    private int totalSeats;
    private double price;

    public Event(int eventId, String eventName, String eventDate, String location, double price, int totalSeats) {
        this.eventId = eventId;
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.location = location;
        this.price = price;
        this.totalSeats = totalSeats;
    }

    public int getEventId() {
        return eventId;
    }

    public String getEventName() {
        return eventName;
    }

    public String getEventDate() {
        return eventDate;
    }

    public String getLocation() {
        return location;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    //get vanue and set
    public String getVenue() {
        return location;
    }
}
