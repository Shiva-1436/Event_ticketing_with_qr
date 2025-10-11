//package service;
//
//import model.Event;
//import java.util.ArrayList;
//import java.util.List;
//
//public class EventService {
//    private List<Event> events = new ArrayList<>();
//    private int eventCounter = 1;
//
//    public Event addEvent(String name, String date,String venue) {
//        Event event = new Event(eventCounter++, name, date,venue);
//        events.add(event);
//        return event;
//    }
//
//    public List<Event> getAllEvents() {
//        return events;
//    }
//}
package service;

import model.Event;
import  model.Ticket;
import  model.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EventService {

    public Event addEvent(String name, String event_date, String venue) {
        Event event = null;
        String sql = "INSERT INTO events(name, event_date, venue) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, name);
            ps.setString(2, event_date);
            ps.setString(3, venue);

            int rowsInserted = ps.executeUpdate();
            if (rowsInserted > 0) {
                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    int eventId = rs.getInt(1);
                    event = new Event(eventId, name, event_date, venue);
                }
            }

        } catch (SQLException e) {
            System.out.println("❌ Error adding event: " + e.getMessage());
            e.printStackTrace();
        }
        return event;
    }


    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM events";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                events.add(new Event(rs.getInt("event_id"), rs.getString("name"), rs.getString("event_date"),rs.getString("venue")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return events;
    }

    public Event getEventById(int id) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM events WHERE event_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Event(rs.getInt("event_id"), rs.getString("name"), rs.getString("event_date"),rs.getString("venue"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public List<Ticket> getRegistrationsForEvent(int eventId) {
        List<Ticket> tickets = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT t.ticket_id, u.user_id, u.name, u.email " +
                    "FROM tickets t JOIN users u ON t.user_id = u.user_id " +
                    "WHERE t.event_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, eventId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                User user = new User(rs.getInt("user_id"), rs.getString("name"), rs.getString("email"));
                Event event = getEventById(eventId);
                tickets.add(new Ticket(rs.getInt("ticket_id"), event, user));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return tickets;
    }
}

