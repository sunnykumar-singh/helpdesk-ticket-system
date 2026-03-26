# 🎫 Helpdesk Ticket Management System

A simple **Java + MySQL based Helpdesk Ticket System** that simulates real-world **Application Functional Support workflows** such as incident tracking, issue resolution, and ticket lifecycle management.

---

## 🚀 Features

* Create support tickets
* View all tickets
* Update ticket status (Open → In Progress → Resolved)
* Simple console-based interface
* MySQL database integration

---

## 🧠 Project Objective

This project is designed to demonstrate:

* Incident Management
* User Query Handling
* Ticket Lifecycle Tracking
* Basic Database Operations (CRUD)
* Functional Support Workflow

---

## 🛠️ Tech Stack

* Java (Core Java)
* MySQL
* JDBC (Java Database Connectivity)

---

## 📁 Project Structure

```
helpdesk-ticket-system/
│
├── src/
│   ├── DBConnection.java
│   ├── Ticket.java
│   ├── TicketDAO.java
│   └── Main.java
│
├── database/
│   └── schema.sql
│
├── README.md
└── .gitignore
```

---

## ⚙️ Setup Instructions

### 1️⃣ Clone the Repository

```
git clone https://github.com/your-username/helpdesk-ticket-system.git
cd helpdesk-ticket-system
```

---

### 2️⃣ Setup MySQL Database

* Open MySQL Workbench / XAMPP
* Run the SQL file:

```
database/schema.sql
```

---

### 3️⃣ Configure Database Connection

Edit `DBConnection.java`:

```java
conn = DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/helpdesk",
    "root",
    "your_password"
);
```

👉 Replace:

* `your_password` with your MySQL password

---

### 4️⃣ Add MySQL JDBC Driver

Download MySQL Connector J and add it to your project:

* In IntelliJ / Eclipse:

  * Add External JAR to Build Path

---

### 5️⃣ Run the Application

Run:

```
Main.java
```

---

## 💻 Sample Output

```
--- Helpdesk System ---
1. Create Ticket
2. View Tickets
3. Update Ticket Status
4. Exit
```

---

## 🔄 Ticket Lifecycle

* Open
* In Progress
* Resolved

---

## 🎯 Real-World Relevance

This project simulates real tasks performed in:

* Application Support Roles
* IT Helpdesk Systems
* Incident Management Teams

---

## 📌 Future Enhancements

* Web UI (Spring Boot + HTML/CSS)
* Login system (User/Admin roles)
* Email notifications
* Dashboard & analytics
* Logging system

---

## 👨‍💻 Author

Sunny Kumar Singh

---

## 📄 License

This project is open-source and available under the MIT License.
