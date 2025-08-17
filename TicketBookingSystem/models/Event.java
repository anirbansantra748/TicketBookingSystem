package TicketBookingSystem.models;

public class Event {
    private String eventId;
    private String eventName;
    private String eventDate;
    private String venue;
    private int totalSeats;
    private double price;

    public Event(String eventName, String eventDate, String venue, int totalSeats, double price) {
        this.eventId = java.util.UUID.randomUUID().toString();
        this.eventName = eventName;
        this.eventDate = eventDate;
        this.venue = venue;
        this.totalSeats = totalSeats;
        this.price = price;
    }

    public String getEventId() { return eventId; }
    public String getEventName() { return eventName; }
    public String getEventDate() { return eventDate; }
    public String getVenue() { return venue; }

    public int getTotalSeats() { return totalSeats; }
    public void setTotalSeats(int totalSeats) { this.totalSeats = totalSeats; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
