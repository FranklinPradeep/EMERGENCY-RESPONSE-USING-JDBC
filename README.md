# Emergency Response Database — Java JDBC Project

## Project Description
A console-based Java application that manages emergency incidents, response teams, and dispatch assignments using **Java JDBC** and **MySQL**. Built for a college Database / Java Programming course to demonstrate real-world CRUD operations, relational database design, and object-oriented programming.

---

## Technologies
| Technology | Purpose |
|---|---|
| Java 8+ | Application logic |
| JDBC | Database connectivity |
| MySQL 8+ | Relational database |
| PreparedStatement | Safe parameterized queries |
| Scanner | Console user input |

---

## Folder Structure
```
JDBC project/
├── src/
│   └── emergency/
│       ├── DBConnection.java   ← JDBC connection manager
│       ├── Incident.java       ← Incident model
│       ├── ResponseTeam.java   ← ResponseTeam model
│       ├── IncidentDAO.java    ← Incident CRUD operations
│       ├── TeamDAO.java        ← Team & dispatch operations
│       └── Main.java           ← Menu-driven entry point
├── sql/
│   └── setup.sql               ← Database + table creation + sample data
├── lib/
│   └── mysql-connector-j.jar   ← Place MySQL JDBC driver here
└── README.md
```

---

## Step-by-Step Setup & Run Instructions

### Step 1 — Install Prerequisites
- Java JDK 8 or higher: https://adoptium.net
- MySQL 8+: https://dev.mysql.com/downloads/mysql/
- MySQL JDBC Driver (Connector/J): https://dev.mysql.com/downloads/connector/j/

### Step 2 — Set Up the Database
1. Open MySQL Workbench or the MySQL command-line client.
2. Run the SQL script:
   ```sql
   SOURCE /path/to/JDBC project/sql/setup.sql;
   ```
   Or paste the contents of `setup.sql` directly into MySQL Workbench and execute.

### Step 3 — Add the JDBC Driver
Download `mysql-connector-j-x.x.x.jar` and place it in the `lib/` folder.

### Step 4 — Configure the Database Connection
Open `src/emergency/DBConnection.java` and update:
```java
private static final String USER     = "root";      // your MySQL username
private static final String PASSWORD = "password";  // your MySQL password
```

### Step 5 — Compile the Project
From the project root directory:
```bash
javac -cp "lib/mysql-connector-j.jar" -d out src/emergency/*.java
```

### Step 6 — Run the Application
```bash
java -cp "out:lib/mysql-connector-j.jar" emergency.Main
```
> On Windows, replace `:` with `;` in the classpath:
> ```cmd
> java -cp "out;lib/mysql-connector-j.jar" emergency.Main
> ```

---

## Sample Program Output

```
╔══════════════════════════════════════════╗
║   EMERGENCY RESPONSE DATABASE SYSTEM     ║
╚══════════════════════════════════════════╝
------------------------------------------
 1. Add Emergency Incident
 2. View All Incidents
 3. Search Incident by ID
 4. Update Incident Details
 5. Delete Incident
 6. Add Response Team
 7. Assign Team to Incident
 8. View Assigned Teams
 9. Exit
------------------------------------------
Enter choice: 2

[DB] Connected to emergency_response_db.
+-------+------------------------+------------+----------------------+------------+
| ID    | Location               | Type       | Date & Time          | Severity   |
+-------+------------------------+------------+----------------------+------------+
| 1     | 123 Main St            | Fire       | 2024-01-15 08:30:00  | High       |
| 2     | 456 Oak Ave            | Medical    | 2024-01-16 14:15:00  | Critical   |
| 3     | 789 Pine Rd            | Police     | 2024-01-17 22:45:00  | Medium     |
+-------+------------------------+------------+----------------------+------------+
```

---

## Error Handling Examples

| Scenario | Message Shown |
|---|---|
| Duplicate Incident ID | `✘ Incident ID already exists. Choose a different ID.` |
| Invalid Incident/Team ID in dispatch | `✘ Invalid Incident ID or Team ID. Please verify both exist.` |
| Non-numeric menu input | `Please enter a valid number.` |
| Wrong date format | `Invalid format. Example: 2024-06-15 14:30:00` |
| DB connection failure | `SQLException` message with cause |

---

## How JDBC Works in This Project

```
Java App  →  DriverManager.getConnection()  →  MySQL Server
              ↓
         Connection object
              ↓
         PreparedStatement  →  SQL query with ? placeholders
              ↓
         executeUpdate() / executeQuery()
              ↓
         ResultSet  →  Java objects (Incident / ResponseTeam)
              ↓
         Display to console
```

1. `DBConnection.getConnection()` loads the MySQL driver and opens a TCP connection to the database server.
2. Every DAO method creates a `PreparedStatement` with `?` placeholders — values are bound with `setInt()` / `setString()`, preventing SQL injection.
3. `executeUpdate()` is used for INSERT / UPDATE / DELETE; `executeQuery()` returns a `ResultSet` for SELECT.
4. Try-with-resources (`try (... ps = ...) {}`) automatically closes statements even if an exception occurs.

---

## Future Enhancements
- Add a `users` table with login/authentication
- Generate incident reports as PDF or CSV exports
- Add a JavaFX or Swing GUI front-end
- Implement incident status tracking (Open / In Progress / Resolved)
- Add timestamps for dispatch assignments
- REST API layer using Spring Boot

---

## Short Project Description (for submission)
> This project implements an **Emergency Response Database System** using Java JDBC and MySQL. It provides a menu-driven console interface to add, view, search, update, and delete emergency incidents; manage response teams; and assign teams to incidents via a dispatch table. The system demonstrates core database concepts including relational table design, foreign key constraints, and parameterized SQL queries through Java's JDBC API.
