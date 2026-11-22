-- MySQL 8.0+ uyumlu stored procedure dosyasi
-- Veritabani: CruiseManagement (gerekirse USE satirini degistirin)
-- MySQL procedure parametrelerinde varsayilan deger desteklenmedigi icin
-- sp_GetVoyageList cagrilarinda filtre kullanilmiyorsa 'All' gonderin.

USE CruiseManagement;

DELIMITER //

-- 1. Kullanıcı Bilgileri
DROP PROCEDURE IF EXISTS sp_GetUserInfo//
CREATE PROCEDURE sp_GetUserInfo(
    IN p_person_id INT
)
BEGIN
    SELECT
        p.first_name AS name,
        p.last_name AS surname,
        p.gender,
        p.birth_date,
        c_nat.country_name AS nationality,
        CASE
            WHEN c_nat.country_name IN ('Turkey', 'Türkiye') THEN p.national_id
            ELSE p.passport_number
        END AS identity_document,
        pp.line_type,
        pp.phone_number,
        c_addr.country_name AS address_country,
        pa.postal_code,
        pa.full_address AS address
    FROM Passenger pas
    INNER JOIN Person p
        ON pas.person_id = p.person_id
    LEFT JOIN Country c_nat
        ON p.nationality_id = c_nat.country_id
    LEFT JOIN Person_Phone pp
        ON p.person_id = pp.person_id AND pp.is_active = 1
    LEFT JOIN Person_Address pa
        ON p.person_id = pa.person_id AND pa.is_active = 1
    LEFT JOIN Country c_addr
        ON pa.country_id = c_addr.country_id
    WHERE pas.person_id = p_person_id
      AND pas.is_active = 1
      AND p.is_active = 1
    LIMIT 1;
END//

-- 2. Sefer Tablosu
DROP PROCEDURE IF EXISTS sp_GetVoyageList//
CREATE PROCEDURE sp_GetVoyageList(
    IN p_voyage_type VARCHAR(100),
    IN p_voyage_date VARCHAR(20),
    IN p_destination VARCHAR(100)
)
BEGIN
    SELECT
        v.voyage_id,
        vt.type_name AS voyage_type,
        CAST(v.departure_time AS DATE) AS voyage_date,
        c.country_name AS destination
    FROM Voyage v
    INNER JOIN Voyage_Type vt
        ON v.voyage_type_id = vt.voyage_type_id
    INNER JOIN Route r
        ON v.route_id = r.route_id
    INNER JOIN Route_Stop rs
        ON r.route_id = rs.route_id AND rs.is_active = 1
    INNER JOIN Port p
        ON rs.port_id = p.port_id
    INNER JOIN Country c
        ON p.country_id = c.country_id
    WHERE v.is_active = 1
      AND rs.stop_order = (
          SELECT MAX(rs2.stop_order)
          FROM Route_Stop rs2
          WHERE rs2.route_id = r.route_id
            AND rs2.is_active = 1
      )
      AND (p_voyage_type = 'All' OR vt.type_name = p_voyage_type)
      AND (
          p_voyage_date = 'All'
          OR DATE(v.departure_time) = STR_TO_DATE(p_voyage_date, '%Y-%m-%d')
      )
      AND (p_destination = 'All' OR c.country_name = p_destination)
    ORDER BY v.departure_time ASC;
END//

-- 3. Sepet Tablosu
DROP PROCEDURE IF EXISTS sp_GetUserCart//
CREATE PROCEDURE sp_GetUserCart(
    IN p_passenger_id INT
)
BEGIN
    SELECT
        ci.cart_item_id,
        r.route_name AS route,
        DATE_FORMAT(v.departure_time, '%Y-%m-%d %H:%i') AS voyage_date,
        tt.type_name AS ticket_type,
        CONCAT(cb.door_number, ' (', ct.type_name, ')') AS cabin,
        ci.unit_price AS price,
        c.cart_id, ci.voyage_id, ci.cabin_id, ci.ticket_type_id, ci.passenger_type_id
    FROM Cart c
    INNER JOIN Cart_Item ci
        ON c.cart_id = ci.cart_id AND ci.is_active = 1
    INNER JOIN Voyage v
        ON ci.voyage_id = v.voyage_id
    INNER JOIN Route r
        ON v.route_id = r.route_id
    INNER JOIN Cabin cb
        ON ci.cabin_id = cb.cabin_id
    INNER JOIN Cabin_Type ct
        ON cb.cabin_type_id = ct.cabin_type_id
    INNER JOIN Ticket_Type tt
        ON ci.ticket_type_id = tt.ticket_type_id
    WHERE c.passenger_id = p_passenger_id
      AND c.status = 'Active'
      AND c.is_active = 1
    ORDER BY ci.cart_item_id;
END//

-- 4. Geçmiş Biletler Tablosu
DROP PROCEDURE IF EXISTS sp_GetPastTickets//
CREATE PROCEDURE sp_GetPastTickets(
    IN p_passenger_id INT
)
BEGIN
    SELECT
        t.ticket_id,
        t.pnr_code,
        r.route_name AS route,
        DATE_FORMAT(v.departure_time, '%Y-%m-%d %H:%i') AS voyage_date,
        tt.type_name AS ticket_type,
        CONCAT(c.door_number, ' (', ct.type_name, ')') AS cabin,
        t.ticket_price AS price,
        t.status,
        t.voyage_id,
        t.cabin_id,
        t.sale_date,
        c.door_number AS cabin_number,
        ct.type_name AS cabin_type
    FROM Ticket t
    INNER JOIN Ticket_Type tt
        ON t.ticket_type_id = tt.ticket_type_id
    INNER JOIN Voyage v
        ON t.voyage_id = v.voyage_id
    INNER JOIN Route r
        ON v.route_id = r.route_id
    INNER JOIN Cabin c
        ON t.cabin_id = c.cabin_id
    INNER JOIN Cabin_Type ct
        ON c.cabin_type_id = ct.cabin_type_id
    WHERE t.passenger_id = p_passenger_id
      AND t.is_active = 1
    ORDER BY v.departure_time DESC;
END//

-- 5. Sefer Bilgileri
DROP PROCEDURE IF EXISTS sp_GetVoyageDetails//
CREATE PROCEDURE sp_GetVoyageDetails(
    IN p_voyage_id INT
)
BEGIN
    SELECT
        -- Sefer ve Zaman
        v.voyage_id,
        vt.type_name AS voyage_type,
        v.status,
        DATE_FORMAT(v.departure_time, '%Y-%m-%d %H:%i') AS departure_time,
        DATE_FORMAT(v.estimated_arrival, '%Y-%m-%d %H:%i') AS estimated_arrival,
        TIMESTAMPDIFF(HOUR, v.departure_time, v.estimated_arrival) AS duration_hours,

        -- Rota ve Liman Detayları
        r.route_name,
        CONCAT(p_dep.port_name, ', ', c_dep.country_name) AS departure_location,
        pt_dep.type_name AS departure_port_type,
        reg_dep.region_name AS departure_region,
        CONCAT(p_arr.port_name, ', ', c_arr.country_name) AS destination_location,
        pt_arr.type_name AS destination_port_type,
        reg_arr.region_name AS destination_region,
        (SELECT COUNT(*)
         FROM Route_Stop
         WHERE route_id = r.route_id AND is_active = 1) AS total_stops,

        -- Gemi ve Müsaitlik
        s.ship_name,
        sm.model_name AS ship_model,
        sm.production_year,
        sm.max_passenger,
        (SELECT COUNT(*)
         FROM Cabin cb
         WHERE cb.ship_id = s.ship_id
           AND cb.is_active = 1
           AND cb.cabin_id NOT IN (
               SELECT t.cabin_id
               FROM Ticket t
               WHERE t.voyage_id = v.voyage_id
                 AND t.status <> 'Cancelled'
                 AND t.is_active = 1
           )) AS available_cabins,

        -- Fiyat Aralığı ve Bagaj Hakkı
        (SELECT MIN(ct.base_price)
         FROM Cabin cb
         INNER JOIN Cabin_Type ct
             ON cb.cabin_type_id = ct.cabin_type_id
         WHERE cb.ship_id = s.ship_id AND cb.is_active = 1) AS starting_price,
        (SELECT MAX(ct.base_price)
         FROM Cabin cb
         INNER JOIN Cabin_Type ct
             ON cb.cabin_type_id = ct.cabin_type_id
         WHERE cb.ship_id = s.ship_id AND cb.is_active = 1) AS max_price,
        (SELECT MIN(tt.baggage_allowance_kg)
         FROM Voyage_Ticket_Quota vtq
         INNER JOIN Ticket_Type tt
             ON vtq.ticket_type_id = tt.ticket_type_id
         WHERE vtq.voyage_id = v.voyage_id AND vtq.is_active = 1) AS min_baggage_kg,
        v.route_id,
        v.ship_id,
        city_dep.city_name AS departure_city,
        city_arr.city_name AS destination_city

    FROM Voyage v
    INNER JOIN Voyage_Type vt
        ON v.voyage_type_id = vt.voyage_type_id
    INNER JOIN Route r
        ON v.route_id = r.route_id
    INNER JOIN Ship s
        ON v.ship_id = s.ship_id
    INNER JOIN Ship_Model sm
        ON s.ship_model_id = sm.ship_model_id

    -- Kalkış Durağı ve Liman Tipi
    LEFT JOIN Route_Stop rs_dep
        ON r.route_id = rs_dep.route_id
       AND rs_dep.is_active = 1
       AND rs_dep.stop_order = (
           SELECT MIN(stop_order)
           FROM Route_Stop
           WHERE route_id = r.route_id AND is_active = 1
       )
    LEFT JOIN Port p_dep
        ON rs_dep.port_id = p_dep.port_id
    LEFT JOIN City city_dep
        ON p_dep.city_id = city_dep.city_id
    LEFT JOIN Port_Type pt_dep
        ON p_dep.port_type_id = pt_dep.port_type_id
    LEFT JOIN Country c_dep
        ON p_dep.country_id = c_dep.country_id
    LEFT JOIN Region reg_dep
        ON c_dep.region_id = reg_dep.region_id

    -- Varış Durağı ve Liman Tipi
    LEFT JOIN Route_Stop rs_arr
        ON r.route_id = rs_arr.route_id
       AND rs_arr.is_active = 1
       AND rs_arr.stop_order = (
           SELECT MAX(stop_order)
           FROM Route_Stop
           WHERE route_id = r.route_id AND is_active = 1
       )
    LEFT JOIN Port p_arr
        ON rs_arr.port_id = p_arr.port_id
    LEFT JOIN City city_arr
        ON p_arr.city_id = city_arr.city_id
    LEFT JOIN Port_Type pt_arr
        ON p_arr.port_type_id = pt_arr.port_type_id
    LEFT JOIN Country c_arr
        ON p_arr.country_id = c_arr.country_id
    LEFT JOIN Region reg_arr
        ON c_arr.region_id = reg_arr.region_id

    WHERE v.voyage_id = p_voyage_id
      AND v.is_active = 1;
END//

-- 6. Kullanıcı Sefer Listeleme (MainScreen)
DROP PROCEDURE IF EXISTS sp_GetVoyageBrowse//
CREATE PROCEDURE sp_GetVoyageBrowse()
BEGIN
    SELECT
        v.voyage_id,
        vt.type_name AS voyage_type,
        r.route_name,
        s.ship_name,
        DATE_FORMAT(v.departure_time, '%Y-%m-%d %H:%i') AS departure_time,
        DATE(v.departure_time) AS voyage_date,
        v.status,
        c_dest.country_name AS destination
    FROM Voyage v
    INNER JOIN Voyage_Type vt
        ON v.voyage_type_id = vt.voyage_type_id
    INNER JOIN Route r
        ON v.route_id = r.route_id
    INNER JOIN Ship s
        ON v.ship_id = s.ship_id
    LEFT JOIN Route_Stop rs_last
        ON r.route_id = rs_last.route_id
       AND rs_last.is_active = 1
       AND rs_last.stop_order = (
           SELECT MAX(stop_order)
           FROM Route_Stop
           WHERE route_id = r.route_id AND is_active = 1
       )
    LEFT JOIN Port p_dest
        ON rs_last.port_id = p_dest.port_id
    LEFT JOIN Country c_dest
        ON p_dest.country_id = c_dest.country_id
    WHERE v.is_active = 1
    ORDER BY v.departure_time DESC;
END//

-- 7. Rota durağı detayı - VoyageScreen itinerary (liman + şehir + ülke + bölge + liman tipi)
DROP PROCEDURE IF EXISTS sp_GetRouteItinerary//
CREATE PROCEDURE sp_GetRouteItinerary(
    IN p_route_id INT
)
BEGIN
    SELECT rs.route_stop_id, rs.stop_order, po.port_name,
           ci.city_name AS city, co.country_name, reg.region_name,
           pt.type_name AS port_type
    FROM Route_Stop rs
    JOIN Port po ON rs.port_id = po.port_id
    LEFT JOIN City ci ON po.city_id = ci.city_id
    JOIN Country co ON po.country_id = co.country_id
    JOIN Region reg ON co.region_id = reg.region_id
    JOIN Port_Type pt ON po.port_type_id = pt.port_type_id
    WHERE rs.is_active = 1
      AND rs.route_id = p_route_id
    ORDER BY rs.stop_order;
END//

-- 8. Durak sırası çakışma kontrolü - screenRoute ADD/UPDATE
DROP PROCEDURE IF EXISTS sp_ValidateStopOrder//
CREATE PROCEDURE sp_ValidateStopOrder(
    IN p_route_id INT,
    IN p_stop_order INT,
    IN p_exclude_route_stop_id INT
)
BEGIN
    SELECT NOT EXISTS (
        SELECT 1
        FROM Route_Stop rs
        WHERE rs.route_id = p_route_id
          AND rs.stop_order = p_stop_order
          AND (p_exclude_route_stop_id IS NULL
               OR p_exclude_route_stop_id <= 0
               OR rs.route_stop_id <> p_exclude_route_stop_id)
    ) AS is_valid;
END//

-- 9. Gemi uygunluk kontrolü - screenVoyage ADD/UPDATE (aktiflik + takvim çakışması)
DROP PROCEDURE IF EXISTS sp_IsShipAvailableForVoyage//
CREATE PROCEDURE sp_IsShipAvailableForVoyage(
    IN p_ship_id INT,
    IN p_departure_time DATETIME,
    IN p_arrival_time DATETIME,
    IN p_exclude_voyage_id INT
)
BEGIN
    SELECT EXISTS (
        SELECT 1 FROM Ship s
        WHERE s.ship_id = p_ship_id AND s.is_active = TRUE
    ) AND NOT EXISTS (
        SELECT 1 FROM Voyage v
        WHERE v.ship_id = p_ship_id
          AND v.is_active = TRUE
          AND UPPER(v.status) NOT IN ('CANCELLED', 'COMPLETED')
          AND (p_exclude_voyage_id IS NULL
               OR p_exclude_voyage_id <= 0
               OR v.voyage_id <> p_exclude_voyage_id)
          AND v.departure_time < p_arrival_time
          AND v.estimated_arrival > p_departure_time
    ) AS is_available;
END//

DELIMITER ;

-- Örnek çağrılar (isterseniz ayrı ayrı çalıştırın):
-- CALL sp_GetUserInfo(1);
-- CALL sp_GetVoyageList('All', 'All', 'All');
-- CALL sp_GetVoyageList('Cruise', '2026-12-01', 'Türkiye');
-- CALL sp_GetUserCart(1);
-- CALL sp_GetPastTickets(1);
-- CALL sp_GetVoyageDetails(1);
