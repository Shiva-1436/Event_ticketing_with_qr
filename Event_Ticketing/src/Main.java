//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
//import model.Event;
//import model.User;
//import model.Ticket;
//import service.EventService;
//import service.TicketService;
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        EventService eventService = new EventService();
//        TicketService ticketService = new TicketService();
//
//        Scanner sc = new Scanner(System.in);
//
//        // Create an Event
//        System.out.print("Enter Event Name: ");
//        String eventName = sc.nextLine();
//        System.out.print("Enter Event Date: ");
//        String eventDate = sc.nextLine();
//        System.out.println("eneter place of event");
//        String venue=sc.nextLine();
//        Event event = eventService.addEvent(eventName, eventDate,venue);
//
//        // Register a User
//        System.out.print("Enter User Name: ");
//        String userName = sc.nextLine();
//        System.out.print("Enter User Email: ");
//        String userEmail = sc.nextLine();
//        User user = new User(1, userName, userEmail);
//
//        // Book Ticket
//        Ticket ticket = ticketService.bookTicket(event, user);
//
//        System.out.println("\n🎟 Ticket Booked Successfully!");
//        ticket.displayInfo();
//    }
//}




import model.Event;
import model.Ticket;
import model.User;
import model.Role;
import service.EventService;
import service.TicketService;
import service.UserService;
import service.QRCodeGenerator;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EventService eventService = new EventService();
        TicketService ticketService = new TicketService();
        UserService userService = new UserService();
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to Event Ticketing System!");
        System.out.print("Enter your role (ADMIN/USER): ");
        String roleInput = sc.nextLine().trim().toUpperCase();
        Role role;
        try {
            role = Role.valueOf(roleInput);
        } catch (Exception e) {
            System.out.println("Invalid role! Defaulting to USER.");
            role = Role.USER;
        }

        if (role == Role.ADMIN) {
            boolean adminExit = false;
            while (!adminExit) {
                System.out.println("\n--- ADMIN MENU ---");
                System.out.println("1. Add Event");
                System.out.println("2. View All Events");
                System.out.println("3. View Registrations for an Event");
                System.out.println("4. Exit");
                System.out.print("Choose option: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter Event Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Event Date: ");
                        String event_date = sc.nextLine();
                        System.out.print("Enter Event venue: ");
                        String venue = sc.nextLine();
                        Event event = eventService.addEvent(name, event_date,venue);
                        System.out.println("✅ Event added: " + event.getName());
                    }
                    case 2 -> {
                        List<Event> events = eventService.getAllEvents();
                        if (events.isEmpty()) System.out.println("No events available.");
                        else events.forEach(Event::displayInfo);
                    }
                    case 3 -> {
                        System.out.print("Enter Event ID to view registrations: ");
                        int id = Integer.parseInt(sc.nextLine());
                        Event event = eventService.getEventById(id);
                        if (event == null) System.out.println("Event not found.");
                        else {
//                            List<Ticket> regs = event.getRegistrations(); // fetch from DB

                            List<Ticket> regs = eventService.getRegistrationsForEvent(event.getEventId());
                            if (regs.isEmpty()) System.out.println("No registrations yet.");
                            else {
                                System.out.println("Registrations for " + event.getName() + ":");
                                regs.forEach(t -> System.out.println("Ticket ID: " + t.getTicketId() +
                                        ", User: " + t.getUser().getName() +
                                        ", Email: " + t.getUser().getEmail()));
                            }
                        }
                    }
                    case 4 -> adminExit = true;
                    default -> System.out.println("Invalid option!");
                }
            }
        } else { // USER
            System.out.print("Enter your name: ");
            String userName = sc.nextLine();
            System.out.print("Enter your email: ");
            String userEmail = sc.nextLine();
            User user = userService.addUser(userName, userEmail);

            boolean userExit = false;
            while (!userExit) {
                System.out.println("\n--- USER MENU ---");
                System.out.println("1. View Available Events");
                System.out.println("2. Book Ticket");
                System.out.println("3. Exit");
                System.out.print("Choose option: ");
                int choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1 -> {
                        List<Event> events = eventService.getAllEvents();
                        if (events.isEmpty()) System.out.println("No events available.");
                        else events.forEach(Event::displayInfo);
                    }
                    case 2 -> {
                        List<Event> events = eventService.getAllEvents();
                        if (events.isEmpty()) {
                            System.out.println("No events available to book.");
                            break;
                        }
                        events.forEach(Event::displayInfo);
                        System.out.print("Enter Event ID to book ticket: ");
                        int id = Integer.parseInt(sc.nextLine());
                        Event event = eventService.getEventById(id);
                        if (event == null) System.out.println("Invalid Event ID!");
                        else {
                            Ticket ticket = ticketService.bookTicket(event, user);
                            System.out.println("🎟 Ticket booked successfully!");
                            ticket.displayInfo();
                        }
                    }
                    case 3 -> userExit = true;
                    default -> System.out.println("Invalid option!");
                }
            }
        }

        System.out.println("Thank you for using Event Ticketing System!");
    }
}

