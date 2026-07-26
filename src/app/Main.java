package app;

import dao.TicketDAO;
import model.Ticket;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TicketDAO dao = new TicketDAO();

        while (true) {
            System.out.println("\n--- Helpdesk System ---");
            System.out.println("1. Create ticket");
            System.out.println("2. View Tickets");
            System.out.println("3. Update Ticket Status");
            System.out.println("4. Exit");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Description: ");
                    String desc = sc.nextLine();

                    Ticket t = new Ticket(title, desc);
                    dao.createTicket(t);
                    break;

                case 2:
                    List<Ticket> tickets = dao.getTickets();

                    for (Ticket ticket : tickets) {
                        System.out.println(ticket);
                    }
                    break;

                case 3:
                    System.out.print("Enter model.Ticket ID: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Enter New Status: ");
                    String status = sc.nextLine();

                    dao.updateStatus(id, status);
                    break;

                case 4:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
