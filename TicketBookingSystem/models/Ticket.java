package TicketBookingSystem.models;

public class Ticket {
    private String ticketId;
    private int eventId;
    private String userId;
    private String seatNumber;
    private double price;

    public Ticket(String ticketId, int eventId2, String userId, String seatNumber, double price) {
        this.ticketId = ticketId;
        this.eventId = eventId2;
        this.userId = userId;
        this.seatNumber = seatNumber;
        this.price = price;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
