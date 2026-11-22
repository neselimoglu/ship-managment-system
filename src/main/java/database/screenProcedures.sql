-- MySQL 8.0+ uyumlu stored procedure dosyasi
-- Calistirmadan once dogru veritabanini secin: USE veritabani_adi;
-- SQL Server'daki = NULL varsayilanlari MySQL procedure parametrelerinde
-- desteklenmedigi icin parametreler zorunlu tanimlandi.
-- Filtre kullanmak istemiyorsaniz ilgili parametreye NULL gonderin.
-- Ornek: CALL sp_screenRegionCountry(NULL);
-- Ornek: CALL sp_screenVoyage_Stops(NULL, 10);
--
DELIMITER //

-- -----------------JOINLER------------------
-- 1. screenRegionCountry - Country ile Region birleştiren
DROP PROCEDURE IF EXISTS sp_screenRegionCountry//
CREATE PROCEDURE sp_screenRegionCountry(
    IN p_active BOOLEAN
)
BEGIN
    SELECT c.country_id, c.country_name, c.is_active, r.region_name
    FROM Country c
    JOIN Region r ON c.region_id = r.region_id
    WHERE (p_active IS NULL OR c.is_active = p_active)
    ORDER BY c.country_id;
END//
-- 2. screenPortType - Port ile Country ve Port_Type birleştiren
DROP PROCEDURE IF EXISTS sp_screenPortType//
CREATE PROCEDURE sp_screenPortType(
    IN p_active BOOLEAN
)
BEGIN
    SELECT p.port_id, p.port_name, p.capacity, p.is_active,
           co.country_name, pt.type_name AS port_type, ci.city_name AS city
    FROM Port p
    JOIN Country co ON p.country_id = co.country_id
    JOIN Port_Type pt ON p.port_type_id = pt.port_type_id
    LEFT JOIN City ci ON p.city_id = ci.city_id
    WHERE (p_active IS NULL OR p.is_active = p_active)
    ORDER BY p.port_id;
END//
-- 3. screenRoute - Route_Stop ile Route ve Port birleştiren
DROP PROCEDURE IF EXISTS sp_screenRoute//
CREATE PROCEDURE sp_screenRoute(
    IN p_active BOOLEAN
)
BEGIN
    SELECT rs.route_stop_id, rs.stop_order, rs.is_active,
           r.route_name, po.port_name, rs.route_id, ci.city_name AS city
    FROM Route_Stop rs
    JOIN Route r ON rs.route_id = r.route_id
    JOIN Port po ON rs.port_id = po.port_id
    LEFT JOIN City ci ON po.city_id = ci.city_id
    WHERE (p_active IS NULL OR rs.is_active = p_active)
    ORDER BY rs.route_stop_id;
END//
-- 4. screenShipModels - Ship ile Ship_Model birleştiren
DROP PROCEDURE IF EXISTS sp_screenShipModels//
CREATE PROCEDURE sp_screenShipModels(
    IN p_active BOOLEAN
)
BEGIN
    SELECT s.ship_id, s.ship_name, s.registry_number, s.is_active,
           sm.model_name, sm.production_year, sm.max_passenger, sm.max_crew
    FROM Ship s
    JOIN Ship_Model sm ON s.ship_model_id = sm.ship_model_id
    WHERE (p_active IS NULL OR s.is_active = p_active)
    ORDER BY s.ship_id;
END//
-- 5. screenCabinType - Cabin ile Ship ve Cabin_Type birleştiren
DROP PROCEDURE IF EXISTS sp_screenCabinType//
CREATE PROCEDURE sp_screenCabinType(
    IN p_active BOOLEAN
)
BEGIN
    SELECT c.cabin_id, c.door_number, c.floor, c.bed_count, c.is_active,
           s.ship_name, ct.type_name AS cabin_type, ct.base_price
    FROM Cabin c
    JOIN Ship s ON c.ship_id = s.ship_id
    JOIN Cabin_Type ct ON c.cabin_type_id = ct.cabin_type_id
    WHERE (p_active IS NULL OR c.is_active = p_active)
    ORDER BY c.cabin_id;
END//
-- 6. screenShipMaintenance - Ship_Maintenance ile Ship birleştiren
DROP PROCEDURE IF EXISTS sp_screenShipMaintenance//
CREATE PROCEDURE sp_screenShipMaintenance(
    IN p_active BOOLEAN
)
BEGIN
    SELECT sm.ship_maintenance_id, sm.maintenance_date, sm.description,
           sm.cost, sm.is_active, s.ship_name, sm.ship_id
    FROM Ship_Maintenance sm
    JOIN Ship s ON sm.ship_id = s.ship_id
    WHERE (p_active IS NULL OR sm.is_active = p_active)
    ORDER BY sm.ship_maintenance_id;
END//
-- 7. screenHumanResources (Employee) - Employee -> Person -> Country + Role
DROP PROCEDURE IF EXISTS sp_screenHumanResources_Employee//
CREATE PROCEDURE sp_screenHumanResources_Employee(
    IN p_active BOOLEAN
)
BEGIN
    SELECT e.person_id, p.first_name, p.last_name, p.birth_date,
           p.gender, p.national_id, co.country_name AS nationality,
           r.role_name, r.department, e.hire_date, e.salary, e.is_active
    FROM Employee e
    JOIN Person p ON e.person_id = p.person_id
    JOIN Country co ON p.nationality_id = co.country_id
    JOIN `Role` r ON e.role_id = r.role_id
    WHERE (p_active IS NULL OR e.is_active = p_active)
    ORDER BY e.person_id;
END//
-- 8. screenHumanResources (Contact - Phone) - Person_Phone ile Person
DROP PROCEDURE IF EXISTS sp_screenHumanResources_ContactPhone//
CREATE PROCEDURE sp_screenHumanResources_ContactPhone(
    IN p_active BOOLEAN
)
BEGIN
    SELECT pp.person_phone_id, pp.phone_number, pp.line_type, pp.is_active,
           p.first_name, p.last_name, pp.person_id
    FROM Person_Phone pp
    JOIN Person p ON pp.person_id = p.person_id
    WHERE (p_active IS NULL OR pp.is_active = p_active)
    ORDER BY pp.person_phone_id;
END//
-- 9. screenHumanResources (Contact - Address) - Person_Address ile Person + Country
DROP PROCEDURE IF EXISTS sp_screenHumanResources_ContactAddress//
CREATE PROCEDURE sp_screenHumanResources_ContactAddress(
    IN p_active BOOLEAN
)
BEGIN
    SELECT pa.person_address_id, pa.full_address, pa.postal_code, pa.is_active,
           p.first_name, p.last_name, co.country_name, pa.person_id
    FROM Person_Address pa
    JOIN Person p ON pa.person_id = p.person_id
    JOIN Country co ON pa.country_id = co.country_id
    WHERE (p_active IS NULL OR pa.is_active = p_active)
    ORDER BY pa.person_address_id;
END//
-- 10. screenHumanResources (Current Ship) - Employee -> Voyage_Crew -> Voyage -> Ship
DROP PROCEDURE IF EXISTS sp_screenHumanResources_CurrentShip//
CREATE PROCEDURE sp_screenHumanResources_CurrentShip(
    IN p_active BOOLEAN
)
BEGIN
    SELECT e.person_id, s.ship_name, v.departure_time, v.status
    FROM Employee e
    JOIN Voyage_Crew vc ON e.person_id = vc.employee_id
    JOIN Voyage v ON vc.voyage_id = v.voyage_id
    JOIN Ship s ON v.ship_id = s.ship_id
    WHERE (p_active IS NULL OR e.is_active = p_active)
    ORDER BY 
        CASE v.status 
            WHEN 'In Transit' THEN 1 
            WHEN 'Boarding' THEN 2 
            WHEN 'Scheduled' THEN 3 
            ELSE 4 
        END,
        v.departure_time DESC;
END//
-- 11. screenVoyage (Voyage listesi) - Voyage ile Route, Ship, Voyage_Type
DROP PROCEDURE IF EXISTS sp_screenVoyage_List//
CREATE PROCEDURE sp_screenVoyage_List(
    IN p_active BOOLEAN
)
BEGIN
    SELECT v.voyage_id, v.departure_time, v.estimated_arrival, v.status, v.is_active,
           r.route_name, s.ship_name, vt.type_name AS voyage_type
    FROM Voyage v
    JOIN Route r ON v.route_id = r.route_id
    JOIN Ship s ON v.ship_id = s.ship_id
    JOIN Voyage_Type vt ON v.voyage_type_id = vt.voyage_type_id
    WHERE (p_active IS NULL OR v.is_active = p_active)
    ORDER BY v.voyage_id;
END//
-- 12. screenVoyage (Duraklar) - Voyage_Stop ile Route_Stop ve Port
DROP PROCEDURE IF EXISTS sp_screenVoyage_Stops//
CREATE PROCEDURE sp_screenVoyage_Stops(
    IN p_active BOOLEAN,
    IN p_voyage_id INT
)
BEGIN
    SELECT vs.voyage_stop_id, vs.arrival_time, vs.departure_time, vs.is_active,
           rs.stop_order, po.port_name, ci.city_name AS city
    FROM Voyage_Stop vs
    JOIN Route_Stop rs ON vs.route_stop_id = rs.route_stop_id
    JOIN Port po ON rs.port_id = po.port_id
    LEFT JOIN City ci ON po.city_id = ci.city_id
    WHERE (p_active IS NULL OR vs.is_active = p_active)
      AND vs.voyage_id = p_voyage_id
    ORDER BY rs.stop_order;
END//
-- 13. screenTicket - Voyage_Ticket_Quota ile Ticket_Type
DROP PROCEDURE IF EXISTS sp_screenTicket_Quota//
CREATE PROCEDURE sp_screenTicket_Quota(
    IN p_active BOOLEAN
)
BEGIN
    SELECT q.voyage_ticket_quota_id, q.max_quantity, q.is_active,
           t.type_name AS ticket_type, q.voyage_id
    FROM Voyage_Ticket_Quota q
    JOIN Ticket_Type t ON q.ticket_type_id = t.ticket_type_id
    WHERE (p_active IS NULL OR q.is_active = p_active)
    ORDER BY q.voyage_ticket_quota_id;
END//
-- 14. screenTicket - Voyage listesi - Voyage ile Route ve Ship
DROP PROCEDURE IF EXISTS sp_screenTicket_VoyageList//
CREATE PROCEDURE sp_screenTicket_VoyageList(
    IN p_active BOOLEAN
)
BEGIN
    SELECT v.voyage_id, v.departure_time, v.estimated_arrival, v.status, v.is_active,
           r.route_name, s.ship_name
    FROM Voyage v
    JOIN Route r ON v.route_id = r.route_id
    JOIN Ship s ON v.ship_id = s.ship_id
    WHERE (p_active IS NULL OR v.is_active = p_active)
    ORDER BY v.voyage_id;
END//
-- 15. screenPassanger - Passenger ile Person ve Passenger_Type
DROP PROCEDURE IF EXISTS sp_screenPassanger//
CREATE PROCEDURE sp_screenPassanger(
    IN p_active BOOLEAN
)
BEGIN
    SELECT pa.person_id, p.first_name, p.last_name, p.is_active,
           pt.type_name, pt.discount_rate
    FROM Passenger pa
    JOIN Person p ON pa.person_id = p.person_id
    JOIN Passenger_Type pt ON pa.passenger_type_id = pt.passenger_type_id
    WHERE (p_active IS NULL OR pa.is_active = p_active)
    ORDER BY pa.person_id;
END//
-- 16. screenPassanger (Voyage görünümü) - Ticket -> Voyage -> Route/Ship
DROP PROCEDURE IF EXISTS sp_screenPassanger_VoyageView//
CREATE PROCEDURE sp_screenPassanger_VoyageView(
    IN p_active BOOLEAN,
    IN p_person_id INT
)
BEGIN
    SELECT t.ticket_id, t.pnr_code, t.ticket_price, t.sale_date, t.status, t.is_active,
           v.voyage_id, v.departure_time, r.route_name, s.ship_name
    FROM Ticket t
    JOIN Voyage v ON t.voyage_id = v.voyage_id
    JOIN Route r ON v.route_id = r.route_id
    JOIN Ship s ON v.ship_id = s.ship_id
    WHERE (p_active IS NULL OR t.is_active = p_active)
      AND t.passenger_id = p_person_id
    ORDER BY t.ticket_id;
END//
-- 17. screenFinancial (Invoice tarafı) - Invoice -> Ticket -> Voyage -> Route/Ship
DROP PROCEDURE IF EXISTS sp_screenFinancial_Invoice//
CREATE PROCEDURE sp_screenFinancial_Invoice(
    IN p_active BOOLEAN,
    IN p_start_date DATE,
    IN p_end_date DATE
)
BEGIN
    SELECT i.invoice_id, i.invoice_number, i.total_amount, i.issue_date, i.is_active,
           t.ticket_id, t.pnr_code, v.voyage_id, r.route_name, s.ship_name
    FROM Invoice i
    JOIN Ticket t ON i.ticket_id = t.ticket_id
    JOIN Voyage v ON t.voyage_id = v.voyage_id
    JOIN Route r ON v.route_id = r.route_id
    JOIN Ship s ON v.ship_id = s.ship_id
    WHERE (p_active IS NULL OR i.is_active = p_active)
      AND (p_start_date IS NULL OR CAST(i.issue_date AS DATE) >= p_start_date)
      AND (p_end_date IS NULL OR CAST(i.issue_date AS DATE) <= p_end_date)
    ORDER BY i.invoice_id;
END//
-- 18. screenFinancial (Payment tarafı) - Payment -> Invoice -> Payment_Method -> Ticket -> Voyage
DROP PROCEDURE IF EXISTS sp_screenFinancial_Payment//
CREATE PROCEDURE sp_screenFinancial_Payment(
    IN p_active BOOLEAN,
    IN p_start_date DATE,
    IN p_end_date DATE
)
BEGIN
    SELECT p.payment_id, p.amount, p.payment_date, p.transaction_reference, p.is_active,
           pm.method_name, i.invoice_id, v.voyage_id
    FROM Payment p
    JOIN Invoice i ON p.invoice_id = i.invoice_id
    JOIN Payment_Method pm ON p.payment_method_id = pm.payment_method_id
    JOIN Ticket t ON i.ticket_id = t.ticket_id
    JOIN Voyage v ON t.voyage_id = v.voyage_id
    WHERE (p_active IS NULL OR p.is_active = p_active)
      AND (p_start_date IS NULL OR CAST(p.payment_date AS DATE) >= p_start_date)
      AND (p_end_date IS NULL OR CAST(p.payment_date AS DATE) <= p_end_date)
    ORDER BY p.payment_id;
END//
-- ------------------------AGRREGATELER------------------------
-- 19. screenHumanResources - Phone IDs kolonu (kişi başına telefon ID'leri)
DROP PROCEDURE IF EXISTS sp_screenHumanResources_PhoneIds//
CREATE PROCEDURE sp_screenHumanResources_PhoneIds(
    IN p_active BOOLEAN
)
BEGIN
    SELECT p.person_id,
           GROUP_CONCAT(CAST(pp.person_phone_id AS CHAR) ORDER BY pp.person_phone_id SEPARATOR ', ') AS phone_ids
    FROM Person p
    LEFT JOIN Person_Phone pp ON p.person_id = pp.person_id
    WHERE (p_active IS NULL OR p.is_active = p_active)
    GROUP BY p.person_id
    ORDER BY p.person_id;
END//
-- 20. screenHumanResources - Address IDs kolonu (kişi başına adres ID'leri)
DROP PROCEDURE IF EXISTS sp_screenHumanResources_AddressIds//
CREATE PROCEDURE sp_screenHumanResources_AddressIds(
    IN p_active BOOLEAN
)
BEGIN
    SELECT p.person_id,
           GROUP_CONCAT(CAST(pa.person_address_id AS CHAR) ORDER BY pa.person_address_id SEPARATOR ', ') AS address_ids
    FROM Person p
    LEFT JOIN Person_Address pa ON p.person_id = pa.person_id
    WHERE (p_active IS NULL OR p.is_active = p_active)
    GROUP BY p.person_id
    ORDER BY p.person_id;
END//
-- 21. screenHumanResources - Employee "Current Ship" (en güncel seferin gemisi)
DROP PROCEDURE IF EXISTS sp_screenHumanResources_EmployeeCurrentShip//
CREATE PROCEDURE sp_screenHumanResources_EmployeeCurrentShip(
    IN p_active BOOLEAN
)
BEGIN
    SELECT vc.employee_id, s.ship_name, v.departure_time
    FROM Voyage_Crew vc
    JOIN Voyage v ON vc.voyage_id = v.voyage_id
    JOIN Ship s ON v.ship_id = s.ship_id
    WHERE (p_active IS NULL OR vc.is_active = p_active)
    ORDER BY 
        CASE v.status 
            WHEN 'In Transit' THEN 1 
            WHEN 'Boarding' THEN 2 
            WHEN 'Scheduled' THEN 3 
            ELSE 4 
        END,
        v.departure_time DESC;
END//
-- 22. screenPassanger - Total Spent kolonu (kişi başına harcanan toplam para)
DROP PROCEDURE IF EXISTS sp_screenPassanger_TotalSpent//
CREATE PROCEDURE sp_screenPassanger_TotalSpent(
    IN p_active BOOLEAN
)
BEGIN
    SELECT t.passenger_id, SUM(t.ticket_price) AS total_spent
    FROM Ticket t
    WHERE (p_active IS NULL OR t.is_active = p_active)
    GROUP BY t.passenger_id
    ORDER BY t.passenger_id;
END//
-- 23. screenFinancial - jTable1 sefer bazlı ciro (sefer başına revenue + bilet sayısı)
DROP PROCEDURE IF EXISTS sp_screenFinancial_VoyageRevenue//
CREATE PROCEDURE sp_screenFinancial_VoyageRevenue(
    IN p_active BOOLEAN,
    IN p_start_date DATE,
    IN p_end_date DATE
)
BEGIN
    SELECT v.voyage_id, r.route_name, s.ship_name, v.is_active,
           COALESCE(SUM(i.total_amount), 0) AS revenue,
           COUNT(i.invoice_id) AS ticket_count
    FROM Voyage v
    JOIN Route r ON v.route_id = r.route_id
    JOIN Ship s ON v.ship_id = s.ship_id
    LEFT JOIN Ticket t ON v.voyage_id = t.voyage_id
    LEFT JOIN Invoice i ON t.ticket_id = i.ticket_id
        AND (p_start_date IS NULL OR CAST(i.issue_date AS DATE) >= p_start_date)
        AND (p_end_date IS NULL OR CAST(i.issue_date AS DATE) <= p_end_date)
    WHERE (p_active IS NULL OR v.is_active = p_active)
    GROUP BY v.voyage_id, r.route_name, s.ship_name, v.is_active
    ORDER BY v.voyage_id;
END//
-- 24. screenFinancial - Toplam gelir / toplam bilet (tarih filtreli)
DROP PROCEDURE IF EXISTS sp_screenFinancial_TotalSummary//
CREATE PROCEDURE sp_screenFinancial_TotalSummary(
    IN p_active BOOLEAN,
    IN p_start_date DATE,
    IN p_end_date DATE
)
BEGIN
    SELECT COALESCE(SUM(i.total_amount), 0) AS total_revenue,
           COUNT(i.invoice_id) AS total_tickets
    FROM Invoice i
    WHERE (p_active IS NULL OR i.is_active = p_active)
      AND (p_start_date IS NULL OR CAST(i.issue_date AS DATE) >= p_start_date)
      AND (p_end_date IS NULL OR CAST(i.issue_date AS DATE) <= p_end_date);
END//
-- 25. screenVoyage - Rota durakları (stop_order sıralı)
DROP PROCEDURE IF EXISTS sp_screenVoyage_RouteStops//
CREATE PROCEDURE sp_screenVoyage_RouteStops(
    IN p_active BOOLEAN,
    IN p_route_id INT
)
BEGIN
    SELECT rs.route_stop_id, rs.stop_order, po.port_name
    FROM Route_Stop rs
    JOIN Port po ON rs.port_id = po.port_id
    WHERE (p_active IS NULL OR rs.is_active = p_active)
      AND rs.route_id = p_route_id
    ORDER BY rs.stop_order;
END//
-- 26. screenHumanResources - Person details + Phone/Address IDs + Nationality
DROP PROCEDURE IF EXISTS sp_screenHumanResources_PersonDetails//
CREATE PROCEDURE sp_screenHumanResources_PersonDetails(
    IN p_active BOOLEAN
)
BEGIN
    SELECT p.person_id, p.first_name, p.last_name, p.national_id,
           p.passport_number, p.birth_date, p.gender, p.is_active,
           co.country_name AS nationality,
           GROUP_CONCAT(DISTINCT pp.person_phone_id ORDER BY pp.person_phone_id
                        SEPARATOR ', ') AS phone_ids,
           GROUP_CONCAT(DISTINCT pa.person_address_id ORDER BY pa.person_address_id
                        SEPARATOR ', ') AS address_ids
    FROM Person p
    JOIN Country co ON p.nationality_id = co.country_id
    LEFT JOIN Person_Phone pp ON p.person_id = pp.person_id
    LEFT JOIN Person_Address pa ON p.person_id = pa.person_id
    WHERE (p_active IS NULL OR p.is_active = p_active)
    GROUP BY p.person_id, p.first_name, p.last_name, p.national_id,
             p.passport_number, p.birth_date, p.gender, p.is_active,
             co.country_name
    ORDER BY p.person_id;
END//
-- 27. screenHumanResources - Voyage Crew list (Person join)
DROP PROCEDURE IF EXISTS sp_screenHumanResources_Crew//
CREATE PROCEDURE sp_screenHumanResources_Crew(
    IN p_active BOOLEAN
)
BEGIN
    SELECT vc.voyage_crew_id, vc.voyage_id, vc.employee_id,
           vc.task_details, vc.is_active,
           p.first_name, p.last_name
    FROM Voyage_Crew vc
    JOIN Person p ON vc.employee_id = p.person_id
    WHERE (p_active IS NULL OR vc.is_active = p_active)
    ORDER BY vc.voyage_crew_id;
END//
-- 28. screenAdminAdder - Admin ile Person ve Country (milliyet) birleştiren
DROP PROCEDURE IF EXISTS sp_screenAdmin//
CREATE PROCEDURE sp_screenAdmin(
    IN p_active BOOLEAN
)
BEGIN
    SELECT a.person_id, p.first_name, p.last_name, p.email,
           p.national_id, p.passport_number, p.gender, p.birth_date,
           co.country_name AS nationality, a.admin_level, a.is_active
    FROM Admin a
    JOIN Person p ON a.person_id = p.person_id
    JOIN Country co ON p.nationality_id = co.country_id
    WHERE (p_active IS NULL OR a.is_active = p_active)
    ORDER BY a.person_id;
END//

DELIMITER ;
