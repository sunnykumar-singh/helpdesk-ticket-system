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
            System.out.println("3. Update Ticket");
            System.out.println("4. Search Ticket by ID");
            System.out.println("5. Delete Ticket");
            System.out.println("6. Filter Tickets by Status");
            System.out.println("7. Exit");

            int choice;

            while (true) {

                System.out.print("Enter your choice: ");

                try {

                    choice = Integer.parseInt(sc.nextLine().trim());

                    if (choice >= 1 && choice <= 7) {
                        break;
                    }

                    System.out.println("Please enter a number between 1 and 7.");

                } catch (NumberFormatException e) {

                    System.out.println("Invalid input. Please enter a valid number.");

                }
            }

            switch (choice) {
                case 1: {
                    int id;

                    while (true) {

                        System.out.print("Enter Ticket ID: ");

                        try {

                            id = Integer.parseInt(sc.nextLine().trim());

                            if (id <= 0) {
                                System.out.println("Ticket ID must be greater than 0.");
                                continue;
                            }

                            if (dao.ticketExists(id)) {
                                System.out.println("Ticket ID already exists! Please enter another ID.");
                                continue;
                            }

                            break;

                        } catch (NumberFormatException e) {

                            System.out.println("Invalid input. Please enter a valid number.");
                        }
                    }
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

                    Ticket t = new Ticket(id, title, desc);
                    dao.createTicket(t);
                    break;
                }

                case 2: {

                    List<Ticket> tickets = dao.getTickets();

                    if (tickets.isEmpty()) {

                        System.out.println("No tickets found.");

                    } else {

                        System.out.println("\n===== All Tickets =====");

                        for (Ticket ticket : tickets) {
                            System.out.println(ticket);
                        }
                    }

                    break;
            }

                case 3: {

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

                    Ticket ticket = dao.getTicketById(id);

                    if (ticket == null) {

                        System.out.println("Ticket not found!");
                        break;
                    }

                    System.out.println("\n===== Update Ticket =====");
                    System.out.println("1. Update Title");
                    System.out.println("2. Update Description");
                    System.out.println("3. Update Status");
                    System.out.println("4. Back");

                    System.out.print("Enter Choice: ");

                    int updateChoice = Integer.parseInt(sc.nextLine());

                    switch (updateChoice) {

                        case 1:

                            System.out.print("Enter New Title: ");
                            String newTitle = sc.nextLine();

                            dao.updateTitle(id, newTitle);
                            break;

                        case 2:

                            System.out.print("Enter New Description: ");
                            String newDescription = sc.nextLine();

                            dao.updateDescription(id, newDescription);
                            break;

                        case 3:

                            System.out.println("1. Open");
                            System.out.println("2. In Progress");
                            System.out.println("3. Resolved");

                            System.out.print("Choose Status: ");

                            int statusChoice = Integer.parseInt(sc.nextLine());

                            TicketStatus status = null;

                            switch (statusChoice) {

                                case 1:
                                    status = TicketStatus.OPEN;
                                    break;

                                case 2:
                                    status = TicketStatus.IN_PROGRESS;
                                    break;

                                case 3:
                                    status = TicketStatus.RESOLVED;
                                    break;

                                default:
                                    System.out.println("Invalid Status!");
                                    break;
                            }

                            if (statusChoice >= 1 && statusChoice <= 3) {
                                dao.updateStatus(id, status);
                            }

                            break;

                        case 4:

                            break;

                        default:

                            System.out.println("Invalid Choice!");
                    }

                    break;
                }

                case 4: {

                    int searchId;

                    while (true) {

                        System.out.print("Enter Ticket ID: ");

                        try {

                            searchId = Integer.parseInt(sc.nextLine().trim());

                            if (searchId > 0) {
                                break;
                            }

                            System.out.println("Ticket ID must be greater than 0.");

                        } catch (NumberFormatException e) {

                            System.out.println("Invalid input. Please enter a valid number.");

                        }
                    }

                    Ticket foundTicket = dao.getTicketById(searchId);

                    if (foundTicket != null) {

                        System.out.println("\n===== Ticket Found =====");
                        System.out.println(foundTicket);

                    } else {

                        System.out.println("Ticket not found!");

                    }

                    break;
                }

                case 5: {

                    int deleteId;

                    while (true) {

                        System.out.print("Enter Ticket ID to delete: ");

                        try {

                            deleteId = Integer.parseInt(sc.nextLine().trim());

                            if (deleteId > 0) {
                                break;
                            }

                            System.out.println("Ticket ID must be greater than 0.");

                        } catch (NumberFormatException e) {

                            System.out.println("Invalid input. Please enter a valid number.");

                        }
                    }

                    dao.deleteTicket(deleteId);
                    break;
                }

                case 6: {

                    TicketStatus filterStatus;

                    while (true) {

                        System.out.println("Available Status:");
                        System.out.println("1. Open");
                        System.out.println("2. In Progress");
                        System.out.println("3. Resolved");
                        System.out.print("Choose Status: ");

                        String input = sc.nextLine().trim();

                        switch (input) {

                            case "1":
                                filterStatus = TicketStatus.OPEN;
                                break;

                            case "2":
                                filterStatus = TicketStatus.IN_PROGRESS;
                                break;

                            case "3":
                                filterStatus = TicketStatus.RESOLVED;
                                break;

                            default:
                                System.out.println("Invalid choice. Please select 1, 2, or 3.");
                                continue;
                        }

                        break;
                    }

                    List<Ticket> filteredTickets = dao.getTicketsByStatus(filterStatus);

                    if (filteredTickets.isEmpty()) {

                        System.out.println("No tickets found with status: " + filterStatus);

                    } else {

                        System.out.println("\n===== Filtered Tickets =====");

                        for (Ticket ticket : filteredTickets) {
                            System.out.println(ticket);
                        }
                    }

                    break;
                }

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
