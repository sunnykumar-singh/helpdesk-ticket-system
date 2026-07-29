# Helpdesk Ticket Management System

<p align="center">

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge&logo=openjdk)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=for-the-badge&logo=mysql)
![JDBC](https://img.shields.io/badge/JDBC-Database-green?style=for-the-badge)
![Status](https://img.shields.io/badge/Project-Completed-success?style=for-the-badge)

</p>

A **console-based Helpdesk Ticket Management System** built using **Java, JDBC, and MySQL**. The project demonstrates complete CRUD operations, database connectivity, input validation, modular programming, and object-oriented design principles.

This project was developed to strengthen Java backend fundamentals and demonstrate practical experience with relational databases using JDBC.

---

# 📖 Table of Contents

- About
- Features
- Technologies Used
- Project Structure
- Database Schema
- Application Workflow
- Installation
- Database Setup
- How to Run
- Screenshots
- Demo
- Future Enhancements
- Author
- License

---

# 📌 About

The Helpdesk Ticket Management System is designed to simulate a basic ticket management application where users can create, manage, search, update, and delete support tickets.

Instead of storing data in memory, the application uses a **MySQL database** through **JDBC**, making it a practical CRUD application.

The project follows a clean architecture by separating:

- User Interface
- Business Logic
- Database Operations
- Database Connection
- Data Model

This makes the project easy to understand, maintain, and extend.

---

# ✨ Features

## Ticket Management

- Create Ticket
- View All Tickets
- Search Ticket by ID
- Delete Ticket

---

## Update Ticket

Users can update only the required field.

- Update Title
- Update Description
- Update Status

---

## Status Management

Available Ticket Status

- OPEN
- IN_PROGRESS
- RESOLVED

Users can also filter tickets based on their current status.

---

## Input Validation

The application validates:

- Ticket ID
- Duplicate Ticket IDs
- Menu choices
- Status selection
- Invalid numeric input

---

## Database Operations

Supports complete CRUD operations.

- INSERT
- SELECT
- UPDATE
- DELETE

using JDBC PreparedStatement.

---

# 🛠 Technologies Used

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| JDBC | Database Connectivity |
| MySQL | Database |
| IntelliJ IDEA | IDE |
| Git | Version Control |
| GitHub | Code Hosting |

---

# 📂 Project Structure

```
Helpdesk-Ticket-Management-System
│
├── src
│   ├── Main.java
│   ├── Ticket.java
│   ├── TicketDAO.java
│   ├── TicketStatus.java
│   └── DBConnection.java
│
├── screenshots
│
├── assets
│
├── helpdesk.sql
│
├── README.md
│
└── .gitignore
```

---

# 🗄 Database Schema

Database Name

```sql
helpdesk
```

Table

```sql
CREATE TABLE tickets(

    id INT PRIMARY KEY,

    title VARCHAR(100) NOT NULL,

    description TEXT,

    status VARCHAR(20) NOT NULL

);
```

---

# 🏗 Project Architecture

```
                User

                  │

                  ▼

             Main.java

                  │

                  ▼

            TicketDAO.java

                  │

                  ▼

          DBConnection.java

                  │

                  ▼

              MySQL Database
```

---

# ⚙ Class Responsibilities

## Main.java

Responsible for

- Displaying menu
- Reading user input
- Input validation
- Calling DAO methods

---

## Ticket.java

Represents the Ticket object.

Stores

- Ticket ID
- Title
- Description
- Status

---

## TicketDAO.java

Responsible for all database operations.

Contains methods for

- createTicket()
- viewTickets()
- getTicketById()
- updateTitle()
- updateDescription()
- updateStatus()
- deleteTicket()
- filterByStatus()
- ticketExists()

---

## TicketStatus.java

Enum containing

- OPEN
- IN_PROGRESS
- RESOLVED

---

## DBConnection.java

Responsible for creating MySQL database connections using JDBC.

---

# 🔄 Application Workflow

```
Start Program

↓

Display Menu

↓

User Selects Option

↓

Validate Input

↓

Execute DAO Method

↓

Update Database

↓

Display Result

↓

Return to Menu
```

---

# 💾 Database Setup

Create the database.

```sql
CREATE DATABASE helpdesk;
```

Use database.

```sql
USE helpdesk;
```

Create table.

```sql
CREATE TABLE tickets(

    id INT PRIMARY KEY,

    title VARCHAR(100) NOT NULL,

    description TEXT,

    status VARCHAR(20) NOT NULL

);
```

---

# ⚙ Configure Database

Open

```
DBConnection.java
```

Update

```java
private static final String URL =
"jdbc:mysql://localhost:3306/helpdesk";

private static final String USER = "root";

private static final String PASSWORD = "your_password";
```

Replace

```
your_password
```

with your own MySQL password.

---

# ▶ How to Run

1. Clone the repository

```
git clone https://github.com/yourusername/helpdesk-ticket-management-system.git
```

2. Open the project in IntelliJ IDEA.

3. Create the MySQL database.

4. Execute the SQL file.

5. Update database credentials.

6. Run

```
Main.java
```

---

# 📸 Screenshots

## 🏠 Main Menu

![Main Menu](screenshots/main-menu.png)

---

## ➕ Create Ticket

![Create Ticket](screenshots/create-ticket.png)

---

## 📋 View Tickets

![View Tickets](screenshots/view-tickets.png)

---

## 🔍 Search Ticket

![Search Ticket](screenshots/search-ticket.png)

---

## ✏️ Update Ticket

![Update Ticket](screenshots/update-ticket.png)

---

## 🗑️ Delete Ticket

![Delete Ticket](screenshots/delete-ticket.png)

---

## 📂 Filter Tickets by Status

![Filter Tickets by Status](screenshots/filter-status.png)

[//]: # (# 🎥 Demo)

[//]: # ()
[//]: # (Coming Soon)

[//]: # ()
[//]: # (```)

[//]: # (assets/demo.gif)

[//]: # (```)

[//]: # ()
[//]: # (---)

# 🚀 Future Enhancements

Some planned improvements include:

- Login System
- Admin/User Roles
- Ticket Priority
- Ticket Categories
- File Attachments
- Search by Title
- Pagination
- Sorting
- Export Tickets to PDF
- Email Notifications
- Spring Boot REST API
- React Frontend
- JWT Authentication

---

# 📚 Concepts Demonstrated

- Object-Oriented Programming
- JDBC
- MySQL
- CRUD Operations
- PreparedStatement
- Exception Handling
- Input Validation
- Enums
- DAO Design Pattern
- Modular Programming

---

# 👨‍💻 Author

**Sunny Kumar Singh**

GitHub

https://github.com/sunnykumar-singh

LinkedIn

https://www.linkedin.com/in/sunnykumarsingh045/

---

# ⭐ If you like this project

Please consider giving it a ⭐ on GitHub.

---

[//]: # (# 📄 License)

[//]: # ()
[//]: # (This project is licensed under the MIT License.)