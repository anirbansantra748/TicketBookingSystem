package TicketBookingSystem.services;
import TicketBookingSystem.models.Ticket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class TicketService {
    private Map<String, Ticket> tickets = new HashMap<>();

    public Ticket bookTicket(int eventId, String userId, String seatNumber, double price) {
        Ticket ticket = new Ticket("T" + (tickets.size()+1), eventId, userId, seatNumber, price);
        tickets.put(ticket.getTicketId(), ticket);
        return ticket;
    }

    public Ticket getTicket(String ticketId) {
        return tickets.get(ticketId);
    }
    public List<Ticket> getTicketsByUser(String userId) {
    List<Ticket> userTickets = new ArrayList<>();
    for (Ticket t : tickets.values()) {
        if (t.getUserId().equals(userId)) {
            userTickets.add(t);
        }
    }
    return userTickets;
}
}
