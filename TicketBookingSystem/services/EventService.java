package TicketBookingSystem.services;

import TicketBookingSystem.models.Event;
import java.util.*;

public class EventService {
    private Map<Integer, Event> events = new HashMap<>();
    private int eventCounter = 1;

    public Event createEvent(String name, String date, String location, double price, int seats) {
    Event event = new Event(eventCounter++, name, date, location, price, seats);
    events.put(event.getEventId(), event);
    return event;
}


    public Event getEvent(int eventId) {
        return events.get(eventId);
    }

    // FIXED: implement this
    public List<Event> getAllEvents() {
        return new ArrayList<>(events.values());
    }
}
