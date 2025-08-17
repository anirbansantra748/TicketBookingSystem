package TicketBookingSystem.models;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String userId;
    private String name;
    private String email;
    private List<Ticket> bookedTickets;

    public User(String name, String email) {
        this.userId = java.util.UUID.randomUUID().toString();
        this.name = name;
        this.email = email;
        this.bookedTickets = new ArrayList<>();
    }

    public String getUserId() { return userId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<Ticket> getBookedTickets() { return bookedTickets; }

    public void addTicket(Ticket ticket) {
        bookedTickets.add(ticket);
    }
}
