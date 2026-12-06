# Cruise and Ship Management System

**SEN22321E – Database System Design | Academic Project**

## Overview

The Cruise and Ship Management System is a Java Swing desktop application developed as an academic project for the Database System Design course at Fatih Sultan Mehmet Vakıf University.

The project focuses primarily on relational database design and implementation. It combines a 34-table MySQL database normalized to Third Normal Form (3NF) with 37 stored procedures, JDBC transaction management, database constraints, and a role-based graphical interface.

The system covers various cruise management operations, including ships, cabins, ports, routes, voyages, passengers, employees, ticket reservations, invoices, and payments.

The Java application provides an interface for interacting with the database, while the main academic focus remains on database modeling, SQL, normalization, integrity constraints, and transaction management.

## Database Design

The database consists of 34 relational tables organized into the following functional areas:

| Category | Main Entities |
| :--- | :--- |
| Geography and Ports | Region, Country, City, Port |
| Fleet and Cabins | Ship, Ship_Model, Cabin, Cabin_Type, Ship_Maintenance |
| People and HR | Person, Employee, Passenger, Admin, Role |
| Routes and Voyages | Route, Route_Stop, Voyage, Voyage_Stop, Voyage_Crew |
| Ticketing and Reservations | Ticket, Ticket_Type, Cart, Cart_Item, Voyage_Ticket_Quota |
| Finance | Agency, Invoice, Payment, Payment_Method, Baggage |

### Normalization and Integrity

The database follows Third Normal Form (3NF) principles:

- Multi-valued attributes are separated into dedicated tables, such as Person_Phone and Person_Address.
- Single-column primary keys are used throughout the schema.
- Lookup and category entities are separated to reduce transitive dependencies.
- Primary keys, foreign keys, unique constraints, and check constraints maintain data integrity.
- All 34 tables support soft deletion through an `is_active` field.

### Entity Relationship Diagrams

The conceptual and physical database designs are documented through the following diagrams:

1. **Chen Notation ER Diagram**

   ![Chen Notation ER Diagram](images/Chen_ER_Diagram.png)

2. **ER Diagram with Cardinalities and Participation Constraints**

   ![ER Diagram with Cardinalities and Participation Constraints](images/Chen_ER_Diagram_NM.png)

3. **Relational Schema Diagram**

   ![Relational Schema Diagram](images/Relational_Schema_Diagram.png)

## Key Database Features

### Business Rules

The database implements several business rules to maintain consistency:

- A ship cannot be assigned to overlapping active voyages.
- Cabins cannot be double-booked across active tickets or active cart items.
- Route stops must follow a valid sequence.
- Ticket sales respect voyage ticket quotas.
- Ticket prices are calculated dynamically using cabin prices, ticket multipliers, and passenger discounts.
- Each ticket has exactly one invoice, while invoices support multiple payments.
- Super Admin operations are protected by permission and account-management rules.

### Stored Procedures

The project includes 37 MySQL stored procedures:

| SQL File | Procedures | Purpose |
| :--- | :---: | :--- |
| ScreenProcedures.sql | 28 | Administrative operations, HR, and financial reporting |
| SelectAllMethods.sql | 9 | Passenger operations, route queries, and validation |
| **Total** | **37** | — |

Stored procedures are called from Java using JDBC `CallableStatement`.

### JDBC Transaction Management

Transaction management is implemented in `DatabaseConnection.java` using a `ThreadLocal<Connection>` mechanism.

The implementation provides:

- `beginTransaction()`
- `commitTransaction()`
- `rollbackTransaction()`

Transactions are used in multi-table operations such as cart checkout, user registration, profile updates, and administrator account management.

## Application Features

The application contains 21 Java Swing screens, organized into three user roles:

| User Role | Screens | Main Functionality |
| :--- | :---: | :--- |
| Passenger | 6 | Registration, login, voyage browsing, booking, checkout, and ticket management |
| Admin | 14 | Ship, cabin, route, voyage, passenger, HR, and financial management |
| Super Admin | 1 | Administrator account management |

The passenger portal supports voyage searching, itinerary viewing, cabin availability, dynamic pricing, shopping cart operations, and ticket management.

The administrative interfaces provide management tools for the company's operational and financial data.

### Application Screenshots

- **Admin Panel**

  ![Admin Panel](images/adminpanel.jpeg)

- **Region, Country & City Management**

  ![Region, Country & City Management](images/regionscreen.jpeg)

- **Voyage & Ticket Booking Screen**

  ![Voyage & Ticket Booking Screen](images/ticketscreen.jpeg)

## Technologies Used

| Technology | Purpose |
| :--- | :--- |
| Java 17 | Application development |
| MySQL 8.x | Relational database |
| JDBC | Database connectivity |
| SQL | Queries and database operations |
| MySQL Stored Procedures | Database-side operations |
| Java Swing | Graphical user interface |
| Maven | Dependency management |
| Apache NetBeans | Development environment |
| draw.io | Database and UML diagrams |

## Project Architecture

The application follows a layered structure that separates database access, application logic, domain entities, and the graphical interface:

| Package | Responsibility |
| :--- | :--- |
| `back` | Application entry point |
| `classes` | 34 entity POJO classes |
| `database` | Database connection, SQL scripts, and data seeding |
| `database.crud` | 34 entity-specific CRUD classes |
| `functions` | 34 service classes and input validation |
| `gui` | 21 Java Swing screens |

### Domain Entity UML Diagram

![Domain Entity UML Diagram](images/Relational_Schema_Diagram.png)

### Layered Architecture UML Diagram

![Layered Architecture UML Diagram](images/Layered_Architecture_UML_Class_Diagram.png)

## Installation and Setup

### Prerequisites

- JDK 17 or later
- MySQL Server 8.x
- MySQL Workbench (recommended)
- Apache Maven
- Apache NetBeans IDE (recommended)

### 1. Clone the Repository

```bash
git clone https://github.com/neselimoglu/ship-managment-system.git
cd ship-managment-system
```

### 2. Configure Database Connection

Open:

```text
src/main/java/database/DatabaseConnection.java
```

Update the database URL, username, and password according to your local MySQL configuration.

### 3. Create the Database

Execute the following SQL scripts in MySQL Workbench, in the specified order:

1. `src/main/java/database/FirstCreation.sql`
2. `src/main/java/database/ScreenProcedures.sql`
3. `src/main/java/database/SelectAllMethods.sql`

The first script creates the `CruiseManagement` database and its 34 tables. The remaining scripts create the stored procedures.

> **Warning:** `FirstCreation.sql` contains `DROP DATABASE IF EXISTS CruiseManagement`. Running it again deletes the existing database and its data.

### 4. Generate Sample Data

Run the main method in:

```text
src/main/java/database/DataSeeder.java
```

Run the seeder once on a freshly created database to populate it with sample records.

### 5. Build the Project

```bash
mvn clean package
```

If Maven cannot resolve the included NetBeans AbsoluteLayout dependency, install its JAR locally:

```bash
mvn install:install-file \
  -Dfile=lib/unknown/binary/AbsoluteLayout/SNAPSHOT/AbsoluteLayout-SNAPSHOT.jar \
  -DgroupId=unknown.binary \
  -DartifactId=AbsoluteLayout \
  -Dversion=SNAPSHOT \
  -Dpackaging=jar
```

Then run the build command again.

### 6. Run the Application

Open the project in NetBeans and run the main method in:

```text
src/main/java/back/master.java
```

Make sure the MySQL server is running and the database has been initialized before launching the application.

## Demo Accounts

The following accounts are generated by `DataSeeder.java`:

| Role | Email | Password |
| :--- | :--- | :--- |
| Super Admin | admin@cruise.com | admin123 |
| Passenger | john@gmail.com | 12345 |

These credentials are for the local demonstration database only.

## Sample Data

The `DataSeeder.java` class generates interconnected sample records:

| Entity | Records |
| :--- | :---: |
| Regions | 5 |
| Countries | 12 |
| Ports | 13 |
| Ship Models | 3 |
| Ships | 4 |
| Cabins | 64 |
| Employees | 24 |
| Passengers | 40 |
| Voyages | 10 |
| Tickets | 52 |

The sample dataset also includes baggage, invoices, single and split payments, and a pre-loaded active shopping cart.

## Academic Information

- **Course:** SEN22321E – Database System Design
- **Institution:** Fatih Sultan Mehmet Vakıf University
- **Department:** Software Engineering
- **Project Type:** University Database Course Assignment
- **GitHub Repository:** [ship-managment-system](https://github.com/neselimoglu/ship-managment-system)

The primary objective of this project is to apply relational database design principles, normalization, SQL programming, stored procedures, database constraints, and transaction management to a practical application scenario.
