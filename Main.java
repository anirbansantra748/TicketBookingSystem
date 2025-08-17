import TicketBookingSystem.models.*;
import TicketBookingSystem.services.*;

import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        UserService userService = new UserService();
        EventService eventService = new EventService();
        TicketService ticketService = new TicketService();

        // Preloaded Events
        eventService.createEvent("Music Concert", "2025-08-20", "Kolkata Stadium", 500.0, 100);
        eventService.createEvent("Tech Conference", "2025-09-15", "Bangalore Expo", 1000.0, 200);
        eventService.createEvent("Film Festival", "2025-10-01", "Mumbai Theater", 300.0, 150);

        System.out.println(" Welcome to the Ticket Booking System ");

        User currentUser = null;

        // Step 1: Force user creation
        while (currentUser == null) {
            System.out.print(" Enter your name: ");
            String name = scanner.nextLine().trim();
            System.out.print(" Enter your email: ");
            String email = scanner.nextLine().trim();

            currentUser = userService.createUser(name, email);
            System.out.println(" User created: " + currentUser.getName() + " (" + currentUser.getUserId() + ")");
        }

        boolean running = true;
        while (running) {
            System.out.println("\n========= MENU =========");
            System.out.println("1. View All Events");
            System.out.println("2. Create New Event");
            System.out.println("3. Book a Ticket");
            System.out.println("4. View My Tickets");
            System.out.println("5. Exit");
            System.out.println("========================");
            System.out.print(" Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(" Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1: // View Events
                    List<Event> events = eventService.getAllEvents();
                    if (events.isEmpty()) {
                        System.out.println(" No events available.");
                    } else {
                        System.out.println(" Available Events:");
                        for (Event e : events) {
                            System.out.println(" - " + e.getEventId() + ": " + e.getEventName() +
                                    " at " + e.getLocation() + " on " + e.getEventDate() +
                                    " | Price: " + e.getPrice() + " | Seats: " + e.getTotalSeats());
                        }
                    }
                    break;

                case 2: // Create Event
                    System.out.print("Enter event name: ");
                    String eventName = scanner.nextLine().trim();
                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String date = scanner.nextLine().trim();
                    System.out.print("Enter location: ");
                    String location = scanner.nextLine().trim();

                    double price = 0;
                    int seats = 0;
                    try {
                        System.out.print("Enter ticket price: ");
                        price = Double.parseDouble(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println(" Invalid price. Defaulting to 0.");
                    }

                    try {
                        System.out.print("Enter total seats: ");
                        seats = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println(" Invalid seat number. Defaulting to 0.");
                    }

                    Event newEvent = eventService.createEvent(eventName, date, location, price, seats);
                    System.out.println(" Event created: " + newEvent.getEventName());
                    break;

                case 3: // Book Ticket
                    try {
                        System.out.print("Enter Event ID to book: ");
                        int eventId = Integer.parseInt(scanner.nextLine().trim());

                        System.out.print("Enter Seat Number: ");
                        String seat = scanner.nextLine().trim();

                        System.out.print("Enter Price: ");
                        double ticketPrice = Double.parseDouble(scanner.nextLine().trim());

                        Ticket ticket = ticketService.bookTicket(eventId, currentUser.getUserId(), seat, ticketPrice);
                        if (ticket != null) {
                            System.out.println(" Ticket booked! Ticket ID: " + ticket.getTicketId() +
                                    " for seat " + ticket.getSeatNumber());
                        } else {
                            System.out.println(" Failed to book ticket. Check event ID.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println(" Invalid input. Booking failed.");
                    }
                    break;

                case 4: // View My Tickets
                    Ticket myTicket = ticketService.getTicket(currentUser.getUserId());
                    if (myTicket == null) {
                        System.out.println(" No tickets booked yet.");
                    } else {
                        System.out.println(" Your Ticket:");
                        Event e = eventService.getEvent(myTicket.getEventId());
                        if (e != null) {
                            System.out.println(" - Ticket " + myTicket.getTicketId() + " for " + e.getEventName() +
                                    " (Seat " + myTicket.getSeatNumber() + ")");
                        }
                    }
                    break;

                case 5: // Exit
                    running = false;
                    System.out.println(" Thank you for using the Ticket Booking System!");
                    break;

                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}
