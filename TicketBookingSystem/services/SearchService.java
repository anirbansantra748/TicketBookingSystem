package TicketBookingSystem.services;
import java.util.ArrayList;
import java.util.List;

import TicketBookingSystem.models.Event;

public class SearchService {

    public List<Event> searchEvents(Event event,List<Event> events) {
        System.out.println("Searching for events: " + event.getEventName() + " on " + event.getEventDate() + " at " + event.getVenue());
        //search logic  like user give us a event name date and venue in the evnt object if any event matches the criteria we will return it
        ArrayList<Event> matchingEvents = new ArrayList<>();
        for(Event e:events){
            if(e.getEventName().equalsIgnoreCase(event.getEventName()) ||
               e.getEventDate().equals(event.getEventDate()) ||
               e.getVenue().equalsIgnoreCase(event.getVenue())) {
                System.out.println("Found matching event: " + e.getEventName() + " at " + e.getVenue() + " on " + e.getEventDate());
                //store it in a list return it
                matchingEvents.add(e);
            } else {
                System.out.println("No matching event found for: " + event.getEventName());
            }
        }
        return matchingEvents;
    }

    //all events
    public List<Event> getAllEvents(List<Event> events) {
        System.out.println("Getting all events");
        return events;
    }
}
