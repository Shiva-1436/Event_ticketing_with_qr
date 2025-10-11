package model;

public class Ticket {
    private int ticketId;
    private Event event;
    private User user;

    public Ticket(int ticketId, Event event, User user) {
        this.ticketId = ticketId;
        this.event = event;
        this.user = user;
    }

    public int getTicketId() { return ticketId; }
    public Event getEvent() { return event; }
    public User getUser() { return user; }

    public String getTicketData() {
        return "TicketID: " + ticketId + ", Event: " + event.getName() +
                ", Event venue: "+ event.getVenue() +
                ", User: " + user.getName() + ", Email: " + user.getEmail();
    }

    public void displayInfo() {
        System.out.println(getTicketData());
    }
}
