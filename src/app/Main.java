package app;

import dao.TicketDAO;
import model.Ticket;
import model.TicketStatus;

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

            int choice;

            while (true) {

                System.out.print("Enter your choice: ");

                try {

                    choice = Integer.parseInt(sc.nextLine().trim());

                    if (choice >= 1 && choice <= 4) {
                        break;
                    }

                    System.out.println("Please enter a number between 1 and 4.");

                } catch (NumberFormatException e) {

                    System.out.println("Invalid input. Please enter a valid number.");

                }
            }

            switch (choice) {

                case 1:
                    String title;

                    while (true) {

                        System.out.print("Enter Title: ");
                        title = sc.nextLine().trim();

                        if (!title.isEmpty()) {
                            break;
                        }

                        System.out.println("Title cannot be empty. Please try again.");
                    }

                    String desc;

                    while (true) {

                        System.out.print("Enter Description: ");
                        desc = sc.nextLine().trim();

                        if (!desc.isEmpty()) {
                            break;
                        }

                        System.out.println("Description cannot be empty. Please try again.");
                    }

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

                    int id;

                    while (true) {

                        System.out.print("Enter Ticket ID: ");

                        try {

                            id = Integer.parseInt(sc.nextLine().trim());

                            if (id > 0) {
                                break;
                            }

                            System.out.println("Ticket ID must be greater than 0.");

                        } catch (NumberFormatException e) {

                            System.out.println("Invalid input. Please enter a valid number.");

                        }
                    }

                    TicketStatus status;;

                    while (true) {

                        System.out.println("Available Status:");
                        System.out.println("1. Open");
                        System.out.println("2. In Progress");
                        System.out.println("3. Resolved");
                        System.out.print("Choose Status: ");

                        String input = sc.nextLine().trim();

                        switch (input) {

                            case "1":
                                status = TicketStatus.OPEN;
                                break;

                            case "2":
                                status = TicketStatus.IN_PROGRESS;
                                break;

                            case "3":
                                status = TicketStatus.RESOLVED;
                                break;

                            default:
                                System.out.println("Invalid choice. Please select 1, 2, or 3.");
                                continue;
                        }

                        break;
                    }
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
