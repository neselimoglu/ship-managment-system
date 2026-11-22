DROP DATABASE IF EXISTS CruiseManagement;
CREATE DATABASE CruiseManagement;
USE CruiseManagement;

CREATE TABLE Region (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    region_id INT AUTO_INCREMENT PRIMARY KEY,
    region_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE Country (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    country_id INT AUTO_INCREMENT PRIMARY KEY,
    region_id INT NOT NULL,
    country_name VARCHAR(100) NOT NULL UNIQUE,
    FOREIGN KEY (region_id) REFERENCES Region(region_id)
);

CREATE TABLE City (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    city_id INT AUTO_INCREMENT PRIMARY KEY,
    country_id INT NOT NULL,
    city_name VARCHAR(100) NOT NULL,
    UNIQUE KEY uq_city_country (country_id, city_name),
    FOREIGN KEY (country_id) REFERENCES Country(country_id)
);

CREATE TABLE Port_Type (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    port_type_id INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE Port (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    port_id INT AUTO_INCREMENT PRIMARY KEY,
    country_id INT NOT NULL,
    port_type_id INT NOT NULL,
    port_name VARCHAR(255) NOT NULL,
    city_id INT NOT NULL,
    capacity INT NOT NULL,
    CHECK (capacity > 0),
    FOREIGN KEY (country_id) REFERENCES Country(country_id),
    FOREIGN KEY (port_type_id) REFERENCES Port_Type(port_type_id),
    FOREIGN KEY (city_id) REFERENCES City(city_id)
);

CREATE TABLE Ship_Model (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    ship_model_id INT AUTO_INCREMENT PRIMARY KEY,
    model_name VARCHAR(255) NOT NULL UNIQUE,
    production_year INT NOT NULL,
    max_passenger INT NOT NULL,
    max_crew INT NOT NULL,
    CHECK (production_year > 1900 AND max_passenger > 0 AND max_crew > 0)
);

CREATE TABLE Cabin_Type (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    cabin_type_id INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(100) NOT NULL UNIQUE,
    base_price DECIMAL(10,2) NOT NULL,
    CHECK (base_price > 0)
);

CREATE TABLE Ship (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    ship_id INT AUTO_INCREMENT PRIMARY KEY,
    ship_model_id INT NOT NULL,
    ship_name VARCHAR(255) NOT NULL,
    registry_number VARCHAR(100) NOT NULL UNIQUE,
    FOREIGN KEY (ship_model_id) REFERENCES Ship_Model(ship_model_id)
);

CREATE TABLE Ship_Maintenance (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    ship_maintenance_id INT AUTO_INCREMENT PRIMARY KEY,
    ship_id INT NOT NULL,
    maintenance_date DATE NOT NULL,
    description TEXT NOT NULL,
    cost DECIMAL(10,2) NOT NULL,
    CHECK (cost >= 0),
    FOREIGN KEY (ship_id) REFERENCES Ship(ship_id)
);

CREATE TABLE Cabin (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    cabin_id INT AUTO_INCREMENT PRIMARY KEY,
    ship_id INT NOT NULL,
    cabin_type_id INT NOT NULL,
    door_number VARCHAR(50) NOT NULL,
    floor INT NOT NULL,
    bed_count INT NOT NULL,
    CHECK (floor > 0 AND bed_count > 0),
    FOREIGN KEY (ship_id) REFERENCES Ship(ship_id),
    FOREIGN KEY (cabin_type_id) REFERENCES Cabin_Type(cabin_type_id),
    UNIQUE (ship_id, door_number)
);

CREATE TABLE Role (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    role_id INT AUTO_INCREMENT PRIMARY KEY,
    role_name VARCHAR(100) NOT NULL UNIQUE,
    department VARCHAR(100) NOT NULL
);

CREATE TABLE Person (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    person_id INT AUTO_INCREMENT PRIMARY KEY,
    nationality_id INT NOT NULL,
    national_id VARCHAR(50) UNIQUE,
    passport_number VARCHAR(50) UNIQUE,
    email VARCHAR(255) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    gender VARCHAR(20) NOT NULL,
    birth_date DATE NOT NULL,
    FOREIGN KEY (nationality_id) REFERENCES Country(country_id)
);

CREATE TABLE Person_Phone (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    person_phone_id INT AUTO_INCREMENT PRIMARY KEY,
    person_id INT NOT NULL,
    phone_number VARCHAR(20) NOT NULL UNIQUE,
    line_type VARCHAR(50) NOT NULL,
    FOREIGN KEY (person_id) REFERENCES Person(person_id) ON DELETE CASCADE
);

CREATE TABLE Person_Address (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    person_address_id INT AUTO_INCREMENT PRIMARY KEY,
    person_id INT NOT NULL,
    country_id INT NOT NULL,
    full_address TEXT NOT NULL,
    postal_code VARCHAR(20),
    FOREIGN KEY (person_id) REFERENCES Person(person_id) ON DELETE CASCADE,
    FOREIGN KEY (country_id) REFERENCES Country(country_id)
);

-- Alt tablolar (1:1): person_id hem PRIMARY KEY hem FOREIGN KEY
CREATE TABLE Employee (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    person_id INT PRIMARY KEY,
    role_id INT NOT NULL,
    hire_date DATE NOT NULL,
    salary DECIMAL(10,2) NOT NULL,
    CHECK (salary > 0),
    FOREIGN KEY (person_id) REFERENCES Person(person_id) ON DELETE CASCADE,
    FOREIGN KEY (role_id) REFERENCES Role(role_id)
);

CREATE TABLE Passenger_Type (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    passenger_type_id INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(100) NOT NULL UNIQUE,
    discount_rate DECIMAL(5,2) NOT NULL,
    CHECK (discount_rate >= 0 AND discount_rate <= 100)
);

CREATE TABLE Passenger (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    person_id INT PRIMARY KEY,
    passenger_type_id INT NOT NULL,
    FOREIGN KEY (person_id) REFERENCES Person(person_id) ON DELETE CASCADE,
    FOREIGN KEY (passenger_type_id) REFERENCES Passenger_Type(passenger_type_id)
);

CREATE TABLE Admin (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    person_id INT PRIMARY KEY,
    admin_level VARCHAR(50) NOT NULL DEFAULT 'Standard',
    FOREIGN KEY (person_id) REFERENCES Person(person_id) ON DELETE CASCADE
);

CREATE TABLE Voyage_Type (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    voyage_type_id INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE Route (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    route_id INT AUTO_INCREMENT PRIMARY KEY,
    route_name VARCHAR(255) NOT NULL UNIQUE
);

CREATE TABLE Route_Stop (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    route_stop_id INT AUTO_INCREMENT PRIMARY KEY,
    route_id INT NOT NULL,
    port_id INT NOT NULL,
    stop_order INT NOT NULL,
    CHECK (stop_order > 0),
    FOREIGN KEY (route_id) REFERENCES Route(route_id),
    FOREIGN KEY (port_id) REFERENCES Port(port_id),
    UNIQUE (route_id, stop_order)
);

CREATE TABLE Voyage (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    voyage_id INT AUTO_INCREMENT PRIMARY KEY,
    voyage_type_id INT NOT NULL,
    route_id INT NOT NULL,
    ship_id INT NOT NULL,
    departure_time DATETIME NOT NULL,
    estimated_arrival DATETIME NOT NULL,
    status VARCHAR(20) DEFAULT 'Scheduled',
    CHECK (estimated_arrival > departure_time),
    CHECK (status IN ('Scheduled', 'Boarding', 'In Transit', 'Completed', 'Cancelled')),
    FOREIGN KEY (voyage_type_id) REFERENCES Voyage_Type(voyage_type_id),
    FOREIGN KEY (route_id) REFERENCES Route(route_id),
    FOREIGN KEY (ship_id) REFERENCES Ship(ship_id)
);

CREATE TABLE Voyage_Stop (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    voyage_stop_id INT AUTO_INCREMENT PRIMARY KEY,
    voyage_id INT NOT NULL,
    route_stop_id INT NOT NULL,
    arrival_time DATETIME NOT NULL,
    departure_time DATETIME NOT NULL,
    CHECK (departure_time >= arrival_time),
    FOREIGN KEY (voyage_id) REFERENCES Voyage(voyage_id),
    FOREIGN KEY (route_stop_id) REFERENCES Route_Stop(route_stop_id),
    UNIQUE (voyage_id, route_stop_id)
);

CREATE TABLE Voyage_Crew (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    voyage_crew_id INT AUTO_INCREMENT PRIMARY KEY,
    voyage_id INT NOT NULL,
    employee_id INT NOT NULL,
    task_details VARCHAR(255) NOT NULL,
    FOREIGN KEY (voyage_id) REFERENCES Voyage(voyage_id),
    FOREIGN KEY (employee_id) REFERENCES Employee(person_id),
    UNIQUE (voyage_id, employee_id)
);

CREATE TABLE Ticket_Type (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    ticket_type_id INT AUTO_INCREMENT PRIMARY KEY,
    type_name VARCHAR(100) NOT NULL UNIQUE,
    price_multiplier DECIMAL(5,2) NOT NULL,
    baggage_allowance_kg INT NOT NULL,
    CHECK (price_multiplier > 0 AND baggage_allowance_kg >= 0)
);

CREATE TABLE Agency (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    agency_id INT AUTO_INCREMENT PRIMARY KEY,
    agency_name VARCHAR(255) NOT NULL UNIQUE,
    contact_person VARCHAR(255) NOT NULL,
    commission_rate DECIMAL(5,2) NOT NULL,
    CHECK (commission_rate >= 0 AND commission_rate <= 100)
);

CREATE TABLE Ticket (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    ticket_id INT AUTO_INCREMENT PRIMARY KEY,
    voyage_id INT NOT NULL,
    passenger_id INT NOT NULL,
    cabin_id INT NOT NULL,
    ticket_type_id INT NOT NULL,
    agency_id INT,
    pnr_code VARCHAR(20) NOT NULL UNIQUE,
    sale_date DATETIME NOT NULL,
    ticket_price DECIMAL(10,2) NOT NULL,
    status VARCHAR(20) DEFAULT 'Active',
    CHECK (ticket_price > 0),
    CHECK (status IN ('Active', 'Completed', 'Cancelled', 'Expired')),
    FOREIGN KEY (voyage_id) REFERENCES Voyage(voyage_id),
    FOREIGN KEY (passenger_id) REFERENCES Passenger(person_id),
    FOREIGN KEY (cabin_id) REFERENCES Cabin(cabin_id),
    FOREIGN KEY (ticket_type_id) REFERENCES Ticket_Type(ticket_type_id),
    FOREIGN KEY (agency_id) REFERENCES Agency(agency_id)
);

CREATE TABLE Baggage (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    baggage_id INT AUTO_INCREMENT PRIMARY KEY,
    ticket_id INT NOT NULL,
    weight_kg DECIMAL(5,2) NOT NULL,
    CHECK (weight_kg > 0),
    is_delivered BOOLEAN NOT NULL DEFAULT FALSE,
    FOREIGN KEY (ticket_id) REFERENCES Ticket(ticket_id)
);

CREATE TABLE Payment_Method (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    payment_method_id INT AUTO_INCREMENT PRIMARY KEY,
    method_name VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE Invoice (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    invoice_id INT AUTO_INCREMENT PRIMARY KEY,
    ticket_id INT NOT NULL UNIQUE,
    invoice_number VARCHAR(50) NOT NULL UNIQUE,
    total_amount DECIMAL(10,2) NOT NULL,
    CHECK (total_amount > 0),
    issue_date DATETIME NOT NULL,
    FOREIGN KEY (ticket_id) REFERENCES Ticket(ticket_id)
);

CREATE TABLE Payment (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    payment_id INT AUTO_INCREMENT PRIMARY KEY,
    invoice_id INT NOT NULL,
    payment_method_id INT NOT NULL,
    payment_date DATETIME NOT NULL,
    amount DECIMAL(10,2) NOT NULL,
    CHECK (amount > 0),
    transaction_reference VARCHAR(100),
    FOREIGN KEY (invoice_id) REFERENCES Invoice(invoice_id),
    FOREIGN KEY (payment_method_id) REFERENCES Payment_Method(payment_method_id)
);

-- ===================== Sepet (Cart) =====================
CREATE TABLE Cart (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    cart_id INT AUTO_INCREMENT PRIMARY KEY,
    passenger_id INT NOT NULL,
    created_date DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) NOT NULL DEFAULT 'Active',  -- Active, Completed, Abandoned
    CHECK (status IN ('Active', 'Completed', 'Abandoned')),
    FOREIGN KEY (passenger_id) REFERENCES Passenger(person_id)
);

CREATE TABLE Cart_Item (
    is_active BOOLEAN NOT NULL DEFAULT TRUE,
    cart_item_id INT AUTO_INCREMENT PRIMARY KEY,
    cart_id INT NOT NULL,
    voyage_id INT NOT NULL,
    cabin_id INT NOT NULL,
    ticket_type_id INT NOT NULL,
    passenger_type_id INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    CHECK (unit_price > 0),
    FOREIGN KEY (cart_id) REFERENCES Cart(cart_id) ON DELETE CASCADE,
    FOREIGN KEY (voyage_id) REFERENCES Voyage(voyage_id),
    FOREIGN KEY (cabin_id) REFERENCES Cabin(cabin_id),
    FOREIGN KEY (ticket_type_id) REFERENCES Ticket_Type(ticket_type_id),
    FOREIGN KEY (passenger_type_id) REFERENCES Passenger_Type(passenger_type_id)
);

CREATE TABLE Voyage_Ticket_Quota (
    voyage_ticket_quota_id INT AUTO_INCREMENT PRIMARY KEY,
    voyage_id INT NOT NULL,
    ticket_type_id INT NOT NULL,
    max_quantity INT NOT NULL,
    CHECK (max_quantity > 0),
    FOREIGN KEY (voyage_id) REFERENCES Voyage(voyage_id),
    FOREIGN KEY (ticket_type_id) REFERENCES Ticket_Type(ticket_type_id),
    UNIQUE (voyage_id, ticket_type_id),
    is_active BOOLEAN NOT NULL DEFAULT TRUE
);