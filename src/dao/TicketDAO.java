package dao;

import database.DBConnection;
import model.Ticket;
import model.TicketStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    public void createTicket(Ticket ticket) {

        String query = "INSERT INTO tickets (title, description, status) VALUES (?, ?, ?)";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setString(1, ticket.getTitle());
            ps.setString(2, ticket.getDescription());
            ps.setString(3, ticket.getStatus().name());

            ps.executeUpdate();

            System.out.println("Ticket created successfully!");

        } catch (SQLException e) {
            System.out.println("Error creating ticket: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public List<Ticket> getTickets() {

        List<Ticket> tickets = new ArrayList<>();
        String query = "SELECT * FROM tickets";

        try (
                Connection conn = DBConnection.getConnection();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(query)
        ) {

            while (rs.next()) {

                Ticket ticket = new Ticket(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        TicketStatus.valueOf(rs.getString("status"))
                );

                tickets.add(ticket);
            }

        } catch (SQLException e) {
            System.out.println("Error fetching tickets: " + e.getMessage());
            e.printStackTrace();
        }

        return tickets;
    }

    public void updateStatus(int id, TicketStatus status) {

        String query = "UPDATE tickets SET status=? WHERE id=?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setString(1, status.name());
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Status Updated!");

        } catch (SQLException e) {
            System.out.println("Error updating ticket status: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
