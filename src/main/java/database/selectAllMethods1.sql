
-----------------JOINLER------------------
-- 1. screenRegionCountry - Country ile Region birleştiren
CREATE PROCEDURE sp_screenRegionCountry
    @p_active BIT = NULL
AS
BEGIN
    SELECT c.country_id, c.country_name, c.is_active, r.region_name
    FROM Country c
    JOIN Region r ON c.region_id = r.region_id
    WHERE (@p_active IS NULL OR c.is_active = @p_active);
END;
GO

-- 2. screenPortType - Port ile Country ve Port_Type birleştiren
CREATE PROCEDURE sp_screenPortType
    @p_active BIT = NULL
AS
BEGIN
    SELECT p.port_id, p.port_name, p.capacity, p.is_active,
           co.country_name, pt.type_name AS port_type
    FROM Port p
    JOIN Country co ON p.country_id = co.country_id
    JOIN Port_Type pt ON p.port_type_id = pt.port_type_id
    WHERE (@p_active IS NULL OR p.is_active = @p_active);
END;
GO

-- 3. screenRoute - Route_Stop ile Route ve Port birleştiren
CREATE PROCEDURE sp_screenRoute
    @p_active BIT = NULL
AS
BEGIN
    SELECT rs.route_stop_id, rs.stop_order, rs.is_active,
           r.route_name, po.port_name
    FROM Route_Stop rs
    JOIN Route r ON rs.route_id = r.route_id
    JOIN Port po ON rs.port_id = po.port_id
    WHERE (@p_active IS NULL OR rs.is_active = @p_active);
END;
GO

-- 4. screenShipModels - Ship ile Ship_Model birleştiren
CREATE PROCEDURE sp_screenShipModels
    @p_active BIT = NULL
AS
BEGIN
    SELECT s.ship_id, s.ship_name, s.registry_number, s.is_active,
           sm.model_name, sm.production_year, sm.max_passenger, sm.max_crew
    FROM Ship s
    JOIN Ship_Model sm ON s.ship_model_id = sm.ship_model_id
    WHERE (@p_active IS NULL OR s.is_active = @p_active);
END;
GO

-- 5. screenCabinType - Cabin ile Ship ve Cabin_Type birleştiren
CREATE PROCEDURE sp_screenCabinType
    @p_active BIT = NULL
AS
BEGIN
    SELECT c.cabin_id, c.door_number, c.floor, c.bed_count, c.is_active,
           s.ship_name, ct.type_name AS cabin_type, ct.base_price
    FROM Cabin c
    JOIN Ship s ON c.ship_id = s.ship_id
    JOIN Cabin_Type ct ON c.cabin_type_id = ct.cabin_type_id
    WHERE (@p_active IS NULL OR c.is_active = @p_active);
END;
GO

-- 6. screenShipMaintenance - Ship_Maintenance ile Ship birleştiren
CREATE PROCEDURE sp_screenShipMaintenance
    @p_active BIT = NULL
AS
BEGIN
    SELECT sm.ship_maintenance_id, sm.maintenance_date, sm.description,
           sm.cost, sm.is_active, s.ship_name
    FROM Ship_Maintenance sm
    JOIN Ship s ON sm.ship_id = s.ship_id
    WHERE (@p_active IS NULL OR sm.is_active = @p_active);
END;
GO

-- 7. screenHumanResources (Employee) - Employee -> Person -> Country + Role
CREATE PROCEDURE sp_screenHumanResources_Employee
    @p_active BIT = NULL
AS
BEGIN
    SELECT e.person_id, p.first_name, p.last_name, p.birth_date,
           p.gender, p.national_id, co.country_name AS nationality,
           r.role_name, r.department, e.hire_date, e.salary, e.is_active
    FROM Employee e
    JOIN Person p ON e.person_id = p.person_id
    JOIN Country co ON p.nationality_id = co.country_id
    JOIN Role r ON e.role_id = r.role_id
    WHERE (@p_active IS NULL OR e.is_active = @p_active);
END;
GO

-- 8. screenHumanResources (Contact - Phone) - Person_Phone ile Person
CREATE PROCEDURE sp_screenHumanResources_ContactPhone
    @p_active BIT = NULL
AS
BEGIN
    SELECT pp.person_phone_id, pp.phone_number, pp.line_type, pp.is_active,
           p.first_name, p.last_name
    FROM Person_Phone pp
    JOIN Person p ON pp.person_id = p.person_id
    WHERE (@p_active IS NULL OR pp.is_active = @p_active);
END;
GO

-- 9. screenHumanResources (Contact - Address) - Person_Address ile Person + Country
CREATE PROCEDURE sp_screenHumanResources_ContactAddress
    @p_active BIT = NULL
AS
BEGIN
    SELECT pa.person_address_id, pa.full_address, pa.postal_code, pa.is_active,
           p.first_name, p.last_name, co.country_name
    FROM Person_Address pa
    JOIN Person p ON pa.person_id = p.person_id
    JOIN Country co ON pa.country_id = co.country_id
    WHERE (@p_active IS NULL OR pa.is_active = @p_active);
END;
GO

-- 10. screenHumanResources (Current Ship) - Employee -> Voyage_Crew -> Voyage -> Ship
CREATE PROCEDURE sp_screenHumanResources_CurrentShip
    @p_active BIT = NULL
AS
BEGIN
    SELECT e.person_id, s.ship_name, v.departure_time, v.status
    FROM Employee e
    JOIN Voyage_Crew vc ON e.person_id = vc.employee_id
    JOIN Voyage v ON vc.voyage_id = v.voyage_id
    JOIN Ship s ON v.ship_id = s.ship_id
    WHERE (@p_active IS NULL OR e.is_active = @p_active)
    ORDER BY 
        CASE v.status 
            WHEN 'In Transit' THEN 1 
            WHEN 'Boarding' THEN 2 
            WHEN 'Scheduled' THEN 3 
            ELSE 4 
        END,
        v.departure_time DESC;
END;
GO

-- 11. screenVoyage (Voyage listesi) - Voyage ile Route, Ship, Voyage_Type
CREATE PROCEDURE sp_screenVoyage_List
    @p_active BIT = NULL
AS
BEGIN
    SELECT v.voyage_id, v.departure_time, v.estimated_arrival, v.status, v.is_active,
           r.route_name, s.ship_name, vt.type_name AS voyage_type
    FROM Voyage v
    JOIN Route r ON v.route_id = r.route_id
    JOIN Ship s ON v.ship_id = s.ship_id
    JOIN Voyage_Type vt ON v.voyage_type_id = vt.voyage_type_id
    WHERE (@p_active IS NULL OR v.is_active = @p_active);
END;
GO

-- 12. screenVoyage (Duraklar) - Voyage_Stop ile Route_Stop ve Port
CREATE PROCEDURE sp_screenVoyage_Stops
    @p_active BIT = NULL,
    @p_voyage_id INT
AS
BEGIN
    SELECT vs.voyage_stop_id, vs.arrival_time, vs.departure_time, vs.is_active,
           rs.stop_order, po.port_name
    FROM Voyage_Stop vs
    JOIN Route_Stop rs ON vs.route_stop_id = rs.route_stop_id
    JOIN Port po ON rs.port_id = po.port_id
    WHERE (@p_active IS NULL OR vs.is_active = @p_active)
      AND vs.voyage_id = @p_voyage_id
    ORDER BY rs.stop_order;
END;
GO

-- 13. screenTicket - Voyage_Ticket_Quota ile Ticket_Type
CREATE PROCEDURE sp_screenTicket_Quota
    @p_active BIT = NULL
AS
BEGIN
    SELECT q.voyage_ticket_quota_id, q.max_quantity, q.is_active,
           t.type_name AS ticket_type
    FROM Voyage_Ticket_Quota q
    JOIN Ticket_Type t ON q.ticket_type_id = t.ticket_type_id
    WHERE (@p_active IS NULL OR q.is_active = @p_active);
END;
GO

-- 14. screenTicket - Voyage listesi - Voyage ile Route ve Ship
CREATE PROCEDURE sp_screenTicket_VoyageList
    @p_active BIT = NULL
AS
BEGIN
    SELECT v.voyage_id, v.departure_time, v.estimated_arrival, v.status, v.is_active,
           r.route_name, s.ship_name
    FROM Voyage v
    JOIN Route r ON v.route_id = r.route_id
    JOIN Ship s ON v.ship_id = s.ship_id
    WHERE (@p_active IS NULL OR v.is_active = @p_active);
END;
GO

-- 15. screenPassanger - Passenger ile Person ve Passenger_Type
CREATE PROCEDURE sp_screenPassanger
    @p_active BIT = NULL
AS
BEGIN
    SELECT pa.person_id, p.first_name, p.last_name, p.is_active,
           pt.type_name, pt.discount_rate
    FROM Passenger pa
    JOIN Person p ON pa.person_id = p.person_id
    JOIN Passenger_Type pt ON pa.passenger_type_id = pt.passenger_type_id
    WHERE (@p_active IS NULL OR pa.is_active = @p_active);
END;
GO

-- 16. screenPassanger (Voyage görünümü) - Ticket -> Voyage -> Route/Ship
CREATE PROCEDURE sp_screenPassanger_VoyageView
    @p_active BIT = NULL,
    @p_person_id INT
AS
BEGIN
    SELECT t.ticket_id, t.pnr_code, t.ticket_price, t.sale_date, t.status, t.is_active,
           v.voyage_id, v.departure_time, r.route_name, s.ship_name
    FROM Ticket t
    JOIN Voyage v ON t.voyage_id = v.voyage_id
    JOIN Route r ON v.route_id = r.route_id
    JOIN Ship s ON v.ship_id = s.ship_id
    WHERE (@p_active IS NULL OR t.is_active = @p_active)
      AND t.passenger_id = @p_person_id;
END;
GO

-- 17. screenFinancial (Invoice tarafı) - Invoice -> Ticket -> Voyage -> Route/Ship
CREATE PROCEDURE sp_screenFinancial_Invoice
    @p_active BIT = NULL,
    @p_start_date DATE = NULL,
    @p_end_date DATE = NULL
AS
BEGIN
    SELECT i.invoice_id, i.invoice_number, i.total_amount, i.issue_date, i.is_active,
           t.ticket_id, t.pnr_code, v.voyage_id, r.route_name, s.ship_name
    FROM Invoice i
    JOIN Ticket t ON i.ticket_id = t.ticket_id
    JOIN Voyage v ON t.voyage_id = v.voyage_id
    JOIN Route r ON v.route_id = r.route_id
    JOIN Ship s ON v.ship_id = s.ship_id
    WHERE (@p_active IS NULL OR i.is_active = @p_active)
      AND (@p_start_date IS NULL OR CAST(i.issue_date AS DATE) >= @p_start_date)
      AND (@p_end_date IS NULL OR CAST(i.issue_date AS DATE) <= @p_end_date);
END;
GO

-- 18. screenFinancial (Payment tarafı) - Payment -> Invoice -> Payment_Method -> Ticket -> Voyage
CREATE PROCEDURE sp_screenFinancial_Payment
    @p_active BIT = NULL,
    @p_start_date DATE = NULL,
    @p_end_date DATE = NULL
AS
BEGIN
    SELECT p.payment_id, p.amount, p.payment_date, p.transaction_reference, p.is_active,
           pm.method_name, i.invoice_id
    FROM Payment p
    JOIN Invoice i ON p.invoice_id = i.invoice_id
    JOIN Payment_Method pm ON p.payment_method_id = pm.payment_method_id
    JOIN Ticket t ON i.ticket_id = t.ticket_id
    JOIN Voyage v ON t.voyage_id = v.voyage_id
    WHERE (@p_active IS NULL OR p.is_active = @p_active)
      AND (@p_start_date IS NULL OR CAST(p.payment_date AS DATE) >= @p_start_date)
      AND (@p_end_date IS NULL OR CAST(p.payment_date AS DATE) <= @p_end_date);
END;
GO

------------------------AGRREGATELER------------------------
-- 19. screenHumanResources - Phone IDs kolonu (kişi başına telefon ID'leri)
CREATE PROCEDURE sp_screenHumanResources_PhoneIds
    @p_active BIT = NULL
AS
BEGIN
    SELECT p.person_id,
           STRING_AGG(CAST(pp.person_phone_id AS VARCHAR), ', ') WITHIN GROUP (ORDER BY pp.person_phone_id) AS phone_ids
    FROM Person p
    LEFT JOIN Person_Phone pp ON p.person_id = pp.person_id
    WHERE (@p_active IS NULL OR p.is_active = @p_active)
    GROUP BY p.person_id;
END;
GO

-- 20. screenHumanResources - Address IDs kolonu (kişi başına adres ID'leri)
CREATE PROCEDURE sp_screenHumanResources_AddressIds
    @p_active BIT = NULL
AS
BEGIN
    SELECT p.person_id,
           STRING_AGG(CAST(pa.person_address_id AS VARCHAR), ', ') WITHIN GROUP (ORDER BY pa.person_address_id) AS address_ids
    FROM Person p
    LEFT JOIN Person_Address pa ON p.person_id = pa.person_id
    WHERE (@p_active IS NULL OR p.is_active = @p_active)
    GROUP BY p.person_id;
END;
GO

-- 21. screenHumanResources - Employee "Current Ship" (en güncel seferin gemisi)
CREATE PROCEDURE sp_screenHumanResources_EmployeeCurrentShip
    @p_active BIT = NULL
AS
BEGIN
    SELECT vc.employee_id, s.ship_name, v.departure_time
    FROM Voyage_Crew vc
    JOIN Voyage v ON vc.voyage_id = v.voyage_id
    JOIN Ship s ON v.ship_id = s.ship_id
    WHERE (@p_active IS NULL OR vc.is_active = @p_active)
    ORDER BY 
        CASE v.status 
            WHEN 'In Transit' THEN 1 
            WHEN 'Boarding' THEN 2 
            WHEN 'Scheduled' THEN 3 
            ELSE 4 
        END,
        v.departure_time DESC;
END;
GO

-- 22. screenPassanger - Total Spent kolonu (kişi başına harcanan toplam para)
CREATE PROCEDURE sp_screenPassanger_TotalSpent
    @p_active BIT = NULL
AS
BEGIN
    SELECT t.passenger_id, SUM(t.ticket_price) AS total_spent
    FROM Ticket t
    WHERE (@p_active IS NULL OR t.is_active = @p_active)
    GROUP BY t.passenger_id;
END;
GO

-- 23. screenFinancial - jTable1 sefer bazlı ciro (sefer başına revenue + bilet sayısı)
CREATE PROCEDURE sp_screenFinancial_VoyageRevenue
    @p_active BIT = NULL,
    @p_start_date DATE = NULL,
    @p_end_date DATE = NULL
AS
BEGIN
    SELECT v.voyage_id, r.route_name, s.ship_name, v.is_active,
           COALESCE(SUM(i.total_amount), 0) AS revenue,
           COUNT(i.invoice_id) AS ticket_count
    FROM Voyage v
    JOIN Route r ON v.route_id = r.route_id
    JOIN Ship s ON v.ship_id = s.ship_id
    LEFT JOIN Ticket t ON v.voyage_id = t.voyage_id
    LEFT JOIN Invoice i ON t.ticket_id = i.ticket_id
        AND (@p_start_date IS NULL OR CAST(i.issue_date AS DATE) >= @p_start_date)
        AND (@p_end_date IS NULL OR CAST(i.issue_date AS DATE) <= @p_end_date)
    WHERE (@p_active IS NULL OR v.is_active = @p_active)
    GROUP BY v.voyage_id, r.route_name, s.ship_name, v.is_active;
END;
GO

-- 24. screenFinancial - Toplam gelir / toplam bilet (tarih filtreli)
CREATE PROCEDURE sp_screenFinancial_TotalSummary
    @p_active BIT = NULL,
    @p_start_date DATE = NULL,
    @p_end_date DATE = NULL
AS
BEGIN
    SELECT COALESCE(SUM(i.total_amount), 0) AS total_revenue,
           COUNT(i.invoice_id) AS total_tickets
    FROM Invoice i
    WHERE (@p_active IS NULL OR i.is_active = @p_active)
      AND (@p_start_date IS NULL OR CAST(i.issue_date AS DATE) >= @p_start_date)
      AND (@p_end_date IS NULL OR CAST(i.issue_date AS DATE) <= @p_end_date);
END;
GO

-- 25. screenVoyage - Rota durakları (stop_order sıralı)
CREATE PROCEDURE sp_screenVoyage_RouteStops
    @p_active BIT = NULL,
    @p_route_id INT
AS
BEGIN
    SELECT rs.route_stop_id, rs.stop_order, po.port_name
    FROM Route_Stop rs
    JOIN Port po ON rs.port_id = po.port_id
    WHERE (@p_active IS NULL OR rs.is_active = @p_active)
      AND rs.route_id = @p_route_id
    ORDER BY rs.stop_order;
END;
GO