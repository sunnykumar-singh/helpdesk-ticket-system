package dao;

import database.DBConnection;
import model.Ticket;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    public void createTicket(Ticket ticket) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "INSERT INTO tickets (title, description, status) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, ticket.getTitle());
            ps.setString(2, ticket.getDescription());
            ps.setString(3, ticket.getStatus());
            ps.executeUpdate();
            ps.close();
            conn.close();
            System.out.println("model.Ticket Created!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Ticket> getTickets() {
        List<Ticket> tickets = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            String query = "SELECT * FROM tickets";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                Ticket ticket = new Ticket(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getString("status")
                );

                tickets.add(ticket);
            }

            rs.close();
            st.close();
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return tickets;
    }

    public void updateStatus(int id, String status) {
        try {
            Connection conn = DBConnection.getConnection();
            String query = "UPDATE tickets SET status=? WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
            ps.close();
            conn.close();
            System.out.println("Status Updated!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
