package TicketBookingSystem.services;
import TicketBookingSystem.models.Ticket;
import java.util.HashMap;
import java.util.Map;
public class TicketService {
    private Map<String, Ticket> tickets = new HashMap<>();

    public Ticket bookTicket(String eventId, String userId, String seatNumber, double price) {
        Ticket ticket = new Ticket("T" + (tickets.size()+1), eventId, userId, seatNumber, price);
        tickets.put(ticket.getTicketId(), ticket);
        return ticket;
    }

    public Ticket getTicket(String ticketId) {
        return tickets.get(ticketId);
    }
}
