package dao;

import database.DBConnection;
import model.Ticket;
import model.TicketStatus;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    public void createTicket(Ticket ticket) {

        String query = "INSERT INTO tickets(id, title, description, status) VALUES (?, ?, ?, ?)";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setInt(1, ticket.getId());
            ps.setString(2, ticket.getTitle());
            ps.setString(3, ticket.getDescription());
            ps.setString(4, ticket.getStatus().name());

            ps.executeUpdate();

            System.out.println("Ticket created successfully!");

        } catch (SQLException e) {
            System.out.println("Error creating ticket: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public boolean ticketExists(int id) {

        String query = "SELECT id FROM tickets WHERE id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {

            System.out.println("Error checking ticket ID: " + e.getMessage());
            return false;
        }
    }

    //    <-- Method for Creating Tickets -->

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

//    <-- Method for Viewing Tickets -->

    public Ticket getTicketById(int id) {

        String query = "SELECT * FROM tickets WHERE id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Ticket(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        TicketStatus.valueOf(rs.getString("status"))
                );
            }

        } catch (SQLException e) {
            System.out.println("Error searching ticket: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    public void updateTitle(int id, String title) {

        String query = "UPDATE tickets SET title=? WHERE id=?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setString(1, title);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Title updated successfully!");
            } else {
                System.out.println("Ticket not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating title: " + e.getMessage());
        }
    }

    public void updateDescription(int id, String description) {

        String query = "UPDATE tickets SET description=? WHERE id=?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setString(1, description);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Description updated successfully!");
            } else {
                System.out.println("Ticket not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating description: " + e.getMessage());
        }
    }

    public void updateStatus(int id, TicketStatus status) {

        String query = "UPDATE tickets SET status=? WHERE id=?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setString(1, status.name());
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Status updated successfully!");
            } else {
                System.out.println("Ticket not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error updating status: " + e.getMessage());
        }
    }

    //    <-- Method for Deleting Tickets -->

    public void deleteTicket(int id) {

        String query = "DELETE FROM tickets WHERE id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setInt(1, id);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Ticket deleted successfully!");
            } else {
                System.out.println("Ticket not found!");
            }

        } catch (SQLException e) {
            System.out.println("Error deleting ticket: " + e.getMessage());
            e.printStackTrace();
        }
    }

    //    <-- Method for Get Ticket by Status -->

    public List<Ticket> getTicketsByStatus(TicketStatus status) {

        List<Ticket> tickets = new ArrayList<>();

        String query = "SELECT * FROM tickets WHERE status = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement ps = conn.prepareStatement(query)
        ) {

            ps.setString(1, status.name());

            ResultSet rs = ps.executeQuery();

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

            System.out.println("Error filtering tickets: " + e.getMessage());
            e.printStackTrace();

        }

        return tickets;
    }
}
