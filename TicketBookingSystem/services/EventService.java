package TicketBookingSystem.services;

import TicketBookingSystem.models.Event;
import java.util.HashMap;
import java.util.Map;

public class EventService {
     private Map<String, Event> events = new HashMap<>();

    public Event createEvent(String name, String date, String venue, int totalSeats, double price) {
        Event event = new Event(name, date, venue, totalSeats, price);
        events.put(event.getEventId(), event);
        return event;
    }

    public Event getEvent(String eventId) {
        return events.get(eventId);
    }
}
