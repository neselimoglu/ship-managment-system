package database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class selectAllMethods1 {

    // 1. screenRegionCountry - Country ile Region birleştiren
    public static List<Object[]> screenRegionCountry(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenRegionCountry(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("country_id"),
                rs.getString("country_name"),
                rs.getBoolean("is_active"),
                rs.getString("region_name")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 2. screenPortType - Port ile Country ve Port_Type birleştiren
    public static List<Object[]> screenPortType(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenPortType(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("port_id"),
                rs.getString("port_name"),
                rs.getInt("capacity"),
                rs.getBoolean("is_active"),
                rs.getString("country_name"),
                rs.getString("port_type"),
                rs.getString("city")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 3. screenRoute - Route_Stop ile Route ve Port birleştiren
    public static List<Object[]> screenRoute(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenRoute(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("route_stop_id"),
                rs.getInt("stop_order"),
                rs.getBoolean("is_active"),
                rs.getString("route_name"),
                rs.getString("port_name"),
                rs.getInt("route_id"),
                rs.getString("city")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 4. screenShipModels - Ship ile Ship_Model birleştiren
    public static List<Object[]> screenShipModels(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenShipModels(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("ship_id"),
                rs.getString("ship_name"),
                rs.getString("registry_number"),
                rs.getBoolean("is_active"),
                rs.getString("model_name"),
                rs.getInt("production_year"),
                rs.getInt("max_passenger"),
                rs.getInt("max_crew")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 5. screenCabinType - Cabin ile Ship ve Cabin_Type birleştiren
    public static List<Object[]> screenCabinType(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenCabinType(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("cabin_id"),
                rs.getString("door_number"),
                rs.getInt("floor"),
                rs.getInt("bed_count"),
                rs.getBoolean("is_active"),
                rs.getString("ship_name"),
                rs.getString("cabin_type"),
                rs.getBigDecimal("base_price")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 6. screenShipMaintenance - Ship_Maintenance ile Ship birleştiren
    public static List<Object[]> screenShipMaintenance(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenShipMaintenance(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("ship_maintenance_id"),
                rs.getDate("maintenance_date"),
                rs.getString("description"),
                rs.getBigDecimal("cost"),
                rs.getBoolean("is_active"),
                rs.getString("ship_name"),
                rs.getInt("ship_id")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 7. screenHumanResources (Employee) - Employee -> Person -> Country + Role
    public static List<Object[]> screenHumanResourcesEmployee(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenHumanResources_Employee(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("person_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getDate("birth_date"),
                rs.getString("gender"),
                rs.getString("national_id"),
                rs.getString("nationality"),
                rs.getString("role_name"),
                rs.getString("department"),
                rs.getDate("hire_date"),
                rs.getBigDecimal("salary"),
                rs.getBoolean("is_active")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 8. screenHumanResources (Contact - Phone) - Person_Phone ile Person
    public static List<Object[]> screenHumanResourcesContactPhone(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenHumanResources_ContactPhone(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("person_phone_id"),
                rs.getString("phone_number"),
                rs.getString("line_type"),
                rs.getBoolean("is_active"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getInt("person_id")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 9. screenHumanResources (Contact - Address) - Person_Address ile Person + Country
    public static List<Object[]> screenHumanResourcesContactAddress(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenHumanResources_ContactAddress(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("person_address_id"),
                rs.getString("full_address"),
                rs.getString("postal_code"),
                rs.getBoolean("is_active"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("country_name"),
                rs.getInt("person_id")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 10. screenHumanResources (Current Ship) - Employee -> Voyage_Crew -> Voyage -> Ship
    public static List<Object[]> screenHumanResourcesCurrentShip(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenHumanResources_CurrentShip(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("person_id"),
                rs.getString("ship_name"),
                rs.getTimestamp("departure_time"),
                rs.getString("status")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 11. screenVoyage (Voyage listesi) - Voyage ile Route, Ship, Voyage_Type
    public static List<Object[]> screenVoyageList(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenVoyage_List(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("voyage_id"),
                rs.getTimestamp("departure_time"),
                rs.getTimestamp("estimated_arrival"),
                rs.getString("status"),
                rs.getBoolean("is_active"),
                rs.getString("route_name"),
                rs.getString("ship_name"),
                rs.getString("voyage_type")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 12. screenVoyage (Duraklar) - Voyage_Stop ile Route_Stop ve Port
    public static List<Object[]> screenVoyageStops(Boolean isActive, int voyageId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenVoyage_Stops(?, ?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }
        cstmt.setInt(2, voyageId);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("voyage_stop_id"),
                rs.getTimestamp("arrival_time"),
                rs.getTimestamp("departure_time"),
                rs.getBoolean("is_active"),
                rs.getInt("stop_order"),
                rs.getString("port_name"),
                rs.getString("city")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 13. screenTicket - Voyage_Ticket_Quota ile Ticket_Type
    public static List<Object[]> screenTicketQuota(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenTicket_Quota(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("voyage_ticket_quota_id"),
                rs.getInt("max_quantity"),
                rs.getBoolean("is_active"),
                rs.getString("ticket_type"),
                rs.getInt("voyage_id")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 14. screenTicket - Voyage listesi - Voyage ile Route ve Ship
    public static List<Object[]> screenTicketVoyageList(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenTicket_VoyageList(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("voyage_id"),
                rs.getTimestamp("departure_time"),
                rs.getTimestamp("estimated_arrival"),
                rs.getString("status"),
                rs.getBoolean("is_active"),
                rs.getString("route_name"),
                rs.getString("ship_name")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 15. screenPassanger - Passenger ile Person ve Passenger_Type
    public static List<Object[]> screenPassanger(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenPassanger(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("person_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getBoolean("is_active"),
                rs.getString("type_name"),
                rs.getBigDecimal("discount_rate")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 16. screenPassanger (Voyage görünümü) - Ticket -> Voyage -> Route/Ship
    public static List<Object[]> screenPassangerVoyageView(Boolean isActive, int personId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenPassanger_VoyageView(?, ?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }
        cstmt.setInt(2, personId);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("ticket_id"),
                rs.getString("pnr_code"),
                rs.getBigDecimal("ticket_price"),
                rs.getTimestamp("sale_date"),
                rs.getString("status"),
                rs.getBoolean("is_active"),
                rs.getInt("voyage_id"),
                rs.getTimestamp("departure_time"),
                rs.getString("route_name"),
                rs.getString("ship_name")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 17. screenFinancial (Invoice tarafı) - Invoice -> Ticket -> Voyage -> Route/Ship
    public static List<Object[]> screenFinancialInvoice(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenFinancial_Invoice(?, ?, ?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }
        if (startDate == null) {
            cstmt.setNull(2, Types.DATE);
        } else {
            cstmt.setDate(2, Date.valueOf(startDate));
        }
        if (endDate == null) {
            cstmt.setNull(3, Types.DATE);
        } else {
            cstmt.setDate(3, Date.valueOf(endDate));
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("invoice_id"),
                rs.getString("invoice_number"),
                rs.getBigDecimal("total_amount"),
                rs.getTimestamp("issue_date"),
                rs.getBoolean("is_active"),
                rs.getInt("ticket_id"),
                rs.getString("pnr_code"),
                rs.getInt("voyage_id"),
                rs.getString("route_name"),
                rs.getString("ship_name")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 18. screenFinancial (Payment tarafı) - Payment -> Invoice -> Payment_Method -> Ticket -> Voyage
    public static List<Object[]> screenFinancialPayment(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenFinancial_Payment(?, ?, ?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }
        if (startDate == null) {
            cstmt.setNull(2, Types.DATE);
        } else {
            cstmt.setDate(2, Date.valueOf(startDate));
        }
        if (endDate == null) {
            cstmt.setNull(3, Types.DATE);
        } else {
            cstmt.setDate(3, Date.valueOf(endDate));
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("payment_id"),
                rs.getBigDecimal("amount"),
                rs.getTimestamp("payment_date"),
                rs.getString("transaction_reference"),
                rs.getBoolean("is_active"),
                rs.getString("method_name"),
                rs.getInt("invoice_id"),
                rs.getInt("voyage_id")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 19. screenHumanResources - Phone IDs kolonu (kişi başına telefon ID'leri)
    public static List<Object[]> screenHumanResourcesPhoneIds(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenHumanResources_PhoneIds(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("person_id"),
                rs.getString("phone_ids")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 20. screenHumanResources - Address IDs kolonu (kişi başına adres ID'leri)
    public static List<Object[]> screenHumanResourcesAddressIds(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenHumanResources_AddressIds(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("person_id"),
                rs.getString("address_ids")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 21. screenHumanResources - Employee "Current Ship" (en güncel seferin gemisi)
    public static List<Object[]> screenHumanResourcesEmployeeCurrentShip(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenHumanResources_EmployeeCurrentShip(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("employee_id"),
                rs.getString("ship_name"),
                rs.getTimestamp("departure_time")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 22. screenPassanger - Total Spent kolonu (kişi başına harcanan toplam para)
    public static List<Object[]> screenPassangerTotalSpent(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenPassanger_TotalSpent(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("passenger_id"),
                rs.getBigDecimal("total_spent")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 23. screenFinancial - jTable1 sefer bazlı ciro (sefer başına revenue + bilet sayısı)
    public static List<Object[]> screenFinancialVoyageRevenue(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenFinancial_VoyageRevenue(?, ?, ?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }
        if (startDate == null) {
            cstmt.setNull(2, Types.DATE);
        } else {
            cstmt.setDate(2, Date.valueOf(startDate));
        }
        if (endDate == null) {
            cstmt.setNull(3, Types.DATE);
        } else {
            cstmt.setDate(3, Date.valueOf(endDate));
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("voyage_id"),
                rs.getString("route_name"),
                rs.getString("ship_name"),
                rs.getBoolean("is_active"),
                rs.getBigDecimal("revenue"),
                rs.getInt("ticket_count")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 24. screenFinancial - Toplam gelir / toplam bilet (tarih filtreli)
    public static Object[] screenFinancialTotalSummary(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenFinancial_TotalSummary(?, ?, ?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }
        if (startDate == null) {
            cstmt.setNull(2, Types.DATE);
        } else {
            cstmt.setDate(2, Date.valueOf(startDate));
        }
        if (endDate == null) {
            cstmt.setNull(3, Types.DATE);
        } else {
            cstmt.setDate(3, Date.valueOf(endDate));
        }

        ResultSet rs = cstmt.executeQuery();
        Object[] summary = null;

        if (rs.next()) {
            summary = new Object[]{
                rs.getBigDecimal("total_revenue"),
                rs.getInt("total_tickets")
            };
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return summary;
    }

    // 25. screenVoyage - Rota durakları (stop_order sıralı)
    public static List<Object[]> screenVoyageRouteStops(Boolean isActive, int routeId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenVoyage_RouteStops(?, ?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }
        cstmt.setInt(2, routeId);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("route_stop_id"),
                rs.getInt("stop_order"),
                rs.getString("port_name")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 26. screenHumanResources - Person details + Phone/Address IDs + Nationality
    public static List<Object[]> screenHumanResourcesPersonDetails(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenHumanResources_PersonDetails(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("person_id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("national_id"),
                rs.getString("passport_number"),
                rs.getDate("birth_date"),
                rs.getString("gender"),
                rs.getBoolean("is_active"),
                rs.getString("nationality"),
                rs.getString("phone_ids"),
                rs.getString("address_ids")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 27. screenHumanResources - Voyage Crew list (Person join)
    public static List<Object[]> screenHumanResourcesCrew(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_screenHumanResources_Crew(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        if (isActive == null) {
            cstmt.setNull(1, Types.BOOLEAN);
        } else {
            cstmt.setBoolean(1, isActive);
        }

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("voyage_crew_id"),
                rs.getInt("voyage_id"),
                rs.getInt("employee_id"),
                rs.getString("task_details"),
                rs.getBoolean("is_active"),
                rs.getString("first_name"),
                rs.getString("last_name")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // ==================== Kullanıcı SP'leri (sp_Get*) ====================

    // 1. Kullanıcı Bilgileri (sp_GetUserInfo)
    public static Object[] getUserInfo(int personId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetUserInfo(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setInt(1, personId);

        ResultSet rs = cstmt.executeQuery();
        Object[] userInfo = null;

        if (rs.next()) {
            userInfo = new Object[]{
                rs.getString("name"),
                rs.getString("surname"),
                rs.getString("gender"),
                rs.getDate("birth_date"),
                rs.getString("nationality"),
                rs.getString("identity_document"),
                rs.getString("line_type"),
                rs.getString("phone_number"),
                rs.getString("address_country"),
                rs.getString("postal_code"),
                rs.getString("address")
            };
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return userInfo;
    }

    // 2. Sefer Tablosu (sp_GetVoyageList)
    public static List<Object[]> getVoyageList(String voyageType, String voyageDate, String destination) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetVoyageList(?, ?, ?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setString(1, voyageType);
        cstmt.setString(2, voyageDate);
        cstmt.setString(3, destination);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("voyage_id"),
                rs.getString("voyage_type"),
                rs.getDate("voyage_date"),
                rs.getString("destination")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 3. Sepet Tablosu (sp_GetUserCart)
    public static List<Object[]> getUserCart(int passengerId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetUserCart(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setInt(1, passengerId);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("cart_item_id"),
                rs.getString("route"),
                rs.getString("voyage_date"),
                rs.getString("ticket_type"),
                rs.getString("cabin"),
                rs.getBigDecimal("price"),
                rs.getInt("cart_id"),
                rs.getInt("voyage_id"),
                rs.getInt("cabin_id"),
                rs.getInt("ticket_type_id")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 4. Geçmiş Biletler Tablosu (sp_GetPastTickets)
    public static List<Object[]> getPastTickets(int passengerId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetPastTickets(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setInt(1, passengerId);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("ticket_id"),
                rs.getString("pnr_code"),
                rs.getString("route"),
                rs.getString("voyage_date"),
                rs.getString("ticket_type"),
                rs.getString("cabin"),
                rs.getBigDecimal("price"),
                rs.getString("status"),
                rs.getInt("voyage_id"),
                rs.getInt("cabin_id"),
                rs.getTimestamp("sale_date"),
                rs.getString("cabin_number"),
                rs.getString("cabin_type")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 5. Sefer Bilgileri (sp_GetVoyageDetails)
    public static Object[] getVoyageDetails(int voyageId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetVoyageDetails(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setInt(1, voyageId);

        ResultSet rs = cstmt.executeQuery();
        Object[] details = null;

        if (rs.next()) {
            details = new Object[]{
                rs.getInt("voyage_id"),
                rs.getString("voyage_type"),
                rs.getString("status"),
                rs.getString("departure_time"),
                rs.getString("estimated_arrival"),
                rs.getInt("duration_hours"),
                rs.getString("route_name"),
                rs.getString("departure_location"),
                rs.getString("departure_port_type"),
                rs.getString("departure_region"),
                rs.getString("destination_location"),
                rs.getString("destination_port_type"),
                rs.getString("destination_region"),
                rs.getInt("total_stops"),
                rs.getString("ship_name"),
                rs.getString("ship_model"),
                rs.getInt("production_year"),
                rs.getInt("max_passenger"),
                rs.getInt("available_cabins"),
                rs.getBigDecimal("starting_price"),
                rs.getBigDecimal("max_price"),
                rs.getInt("min_baggage_kg"),
                rs.getInt("route_id"),
                rs.getInt("ship_id"),
                rs.getString("departure_city"),
                rs.getString("destination_city")
            };
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return details;
    }

    // 6. Kullanıcı Sefer Listeleme (sp_GetVoyageBrowse)
    public static List<Object[]> getVoyageBrowse() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetVoyageBrowse()}";
        CallableStatement cstmt = conn.prepareCall(sql);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("voyage_id"),
                rs.getString("voyage_type"),
                rs.getString("route_name"),
                rs.getString("ship_name"),
                rs.getString("departure_time"),
                rs.getDate("voyage_date"),
                rs.getString("status"),
                rs.getString("destination")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 7. Rota durağı detayı (sp_GetRouteItinerary)
    public static List<Object[]> getRouteItinerary(int routeId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetRouteItinerary(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setInt(1, routeId);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("route_stop_id"),
                rs.getInt("stop_order"),
                rs.getString("port_name"),
                rs.getString("city"),
                rs.getString("country_name"),
                rs.getString("region_name"),
                rs.getString("port_type")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }
}
