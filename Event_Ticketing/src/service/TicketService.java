//package service;

//import model.Event;
//import model.Ticket;
//import model.User;
//import java.util.ArrayList;
//import java.util.List;
//
//public class TicketService {
//    private List<Ticket> tickets = new ArrayList<>();
//    private int ticketCounter = 100;
//
//    public Ticket bookTicket(Event event, User user) {
//        Ticket ticket = new Ticket(ticketCounter++, event, user);
//        tickets.add(ticket);
//        // Generate QR code
//        String filePath = "ticket_" + ticket.getTicketId() + ".png";
//        QRCodeGenerator.generateQRCode(ticket.getTicketData(), "ticket_" + ticket.getTicketId());
//        return ticket;
//    }
//
//    public List<Ticket> getAllTickets() {
//        return tickets;
//    }
//}

package service;

import model.Event;
import model.Ticket;
import model.User;

import java.sql.*;

public class TicketService {
    public Ticket bookTicket(Event event, User user) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO tickets(event_id, user_id) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, event.getEventId());
            ps.setInt(2, user.getUserId());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                Ticket ticket = new Ticket(rs.getInt(1), event, user);
                // Generate QR code
                QRCodeGenerator.generateQRCode(ticket.getTicketData(), "ticket_" + ticket.getTicketId());
                return ticket;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
