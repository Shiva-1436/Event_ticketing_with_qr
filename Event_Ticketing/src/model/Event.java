package model;
import model.Ticket;

import java.util.ArrayList;
import java.util.List;


public class Event {
    private int eventId;
    private String name;
    private String event_date;
    private  String venue;
    private List<Ticket> registrations;

    public Event(int eventId, String name, String event_date,String venue) {
        this.eventId = eventId;
        this.name = name;
        this.event_date = event_date;
        this.venue=venue;
        this.registrations=new ArrayList<>();
    }

    public int getEventId() { return eventId; }
    public String getName() { return name; }
    public String getDate() { return event_date; }
    public  String getVenue(){return venue; }

    public List<Ticket> getRegistrations() { return registrations; }

    public void addRegistration(Ticket ticket) {
        registrations.add(ticket);
    }


    public void displayInfo() {
        System.out.println("Event ID: " + eventId +
                ", Name: " + name +
                ", Date: " + event_date +
                ", Venue: " + venue);
        System.out.println("Registrations: " + registrations.size());
    }

}


