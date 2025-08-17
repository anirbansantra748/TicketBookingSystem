import TicketBookingSystem.models.Event;
import TicketBookingSystem.models.User;
import java.util.ArrayList;
import java.util.List;


import TicketBookingSystem.models.Ticket;
import TicketBookingSystem.models.User;
import TicketBookingSystem.models.*;
import TicketBookingSystem.services.*;
import TicketBookingSystem.services.EventService;
import TicketBookingSystem.services.TicketService;
import TicketBookingSystem.services.UserService;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserService();
        EventService eventService = new EventService();
        TicketService ticketService = new TicketService();

        // 1. Create a User
        User user1 = userService.createUser("Anirban", "anirban@email.com");
        System.out.println("User created: " + user1.getName() + " (" + user1.getUserId() + ")");

        // 2. Create an Event
        Event event1 = eventService.createEvent("Music Concert", "2025-08-20", "Kolkata Stadium", 0, 0);
        System.out.println("Event created: " + event1.getEventName() + " (" + event1.getEventId() + ")");

        // 3. Book a Ticket
        Ticket ticket1 = ticketService.bookTicket(event1.getEventId(), user1.getUserId(), "A12", 500.0);
        System.out.println("Ticket booked: " + ticket1.getTicketId() + " for seat " + ticket1.getSeatNumber());

        // 4. Fetch Ticket Details
        Ticket fetchedTicket = ticketService.getTicket(ticket1.getTicketId());
        System.out.println("Fetched Ticket → Event ID: " + fetchedTicket.getEventId() + ", User ID: " + fetchedTicket.getUserId());
    }
}
