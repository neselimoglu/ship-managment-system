package database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class SelectAllMethods1 {

    public static List<Object[]> screenRegionCountry(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenRegionCountry(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenPortType(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenPortType(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenRoute(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenRoute(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenShipModels(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenShipModels(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenCabinType(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenCabinType(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenShipMaintenance(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenShipMaintenance(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenHumanResourcesEmployee(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenHumanResources_Employee(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenHumanResourcesContactPhone(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenHumanResources_ContactPhone(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenHumanResourcesContactAddress(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenHumanResources_ContactAddress(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenHumanResourcesCurrentShip(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenHumanResources_CurrentShip(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenVoyageList(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenVoyage_List(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenVoyageStops(Boolean isActive, int voyageId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenVoyage_Stops(?, ?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            cstmt.setInt(2, voyageId);
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenTicketQuota(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenTicket_Quota(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenTicketVoyageList(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenTicket_VoyageList(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenPassanger(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenPassanger(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenPassangerVoyageView(Boolean isActive, int personId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenPassanger_VoyageView(?, ?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            cstmt.setInt(2, personId);
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenFinancialInvoice(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenFinancial_Invoice(?, ?, ?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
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
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenFinancialPayment(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenFinancial_Payment(?, ?, ?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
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
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenHumanResourcesPhoneIds(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenHumanResources_PhoneIds(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
            List<Object[]> list = new ArrayList<>();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("person_id"),
                    rs.getString("phone_ids")
                };
                list.add(row);
            }
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenHumanResourcesAddressIds(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenHumanResources_AddressIds(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
            List<Object[]> list = new ArrayList<>();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("person_id"),
                    rs.getString("address_ids")
                };
                list.add(row);
            }
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenHumanResourcesEmployeeCurrentShip(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenHumanResources_EmployeeCurrentShip(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
            List<Object[]> list = new ArrayList<>();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("employee_id"),
                    rs.getString("ship_name"),
                    rs.getTimestamp("departure_time")
                };
                list.add(row);
            }
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenPassangerTotalSpent(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenPassanger_TotalSpent(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
            List<Object[]> list = new ArrayList<>();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("passenger_id"),
                    rs.getBigDecimal("total_spent")
                };
                list.add(row);
            }
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenFinancialVoyageRevenue(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenFinancial_VoyageRevenue(?, ?, ?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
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
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Object[] screenFinancialTotalSummary(Boolean isActive, LocalDate startDate, LocalDate endDate) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenFinancial_TotalSummary(?, ?, ?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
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
            try (ResultSet rs = cstmt.executeQuery()) {
            Object[] summary = null;
            if (rs.next()) {
                summary = new Object[]{
                    rs.getBigDecimal("total_revenue"),
                    rs.getInt("total_tickets")
                };
            }
            return summary;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenVoyageRouteStops(Boolean isActive, int routeId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenVoyage_RouteStops(?, ?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            cstmt.setInt(2, routeId);
            try (ResultSet rs = cstmt.executeQuery()) {
            List<Object[]> list = new ArrayList<>();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("route_stop_id"),
                    rs.getInt("stop_order"),
                    rs.getString("port_name")
                };
                list.add(row);
            }
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenHumanResourcesPersonDetails(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenHumanResources_PersonDetails(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> screenHumanResourcesCrew(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenHumanResources_Crew(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Object[] getUserInfo(int personId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_GetUserInfo(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, personId);
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return userInfo;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> getVoyageList(String voyageType, String voyageDate, String destination) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_GetVoyageList(?, ?, ?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setString(1, voyageType);
            cstmt.setString(2, voyageDate);
            cstmt.setString(3, destination);
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> getUserCart(int passengerId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_GetUserCart(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, passengerId);
            try (ResultSet rs = cstmt.executeQuery()) {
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
                    rs.getInt("ticket_type_id"),
                    rs.getInt("passenger_type_id")
                };
                list.add(row);
            }
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> getPastTickets(int passengerId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_GetPastTickets(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, passengerId);
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Object[] getVoyageDetails(int voyageId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_GetVoyageDetails(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, voyageId);
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return details;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> getVoyageBrowse() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_GetVoyageBrowse()}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Object[]> getRouteItinerary(int routeId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_GetRouteItinerary(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, routeId);
            try (ResultSet rs = cstmt.executeQuery()) {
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
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static boolean validateStopOrder(int routeId, int stopOrder, int excludeRouteStopId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_ValidateStopOrder(?,?,?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, routeId);
            cstmt.setInt(2, stopOrder);
            cstmt.setInt(3, excludeRouteStopId);
            try (ResultSet rs = cstmt.executeQuery()) {
                return rs.next() && rs.getBoolean("is_valid");
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public static boolean isShipAvailableForVoyage(int shipId, java.time.LocalDateTime departureTime,
            java.time.LocalDateTime arrivalTime, int excludeVoyageId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_IsShipAvailableForVoyage(?,?,?,?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            cstmt.setInt(1, shipId);
            cstmt.setTimestamp(2, departureTime != null ? Timestamp.valueOf(departureTime) : null);
            cstmt.setTimestamp(3, arrivalTime != null ? Timestamp.valueOf(arrivalTime) : null);
            cstmt.setInt(4, excludeVoyageId);
            try (ResultSet rs = cstmt.executeQuery()) {
                return rs.next() && rs.getBoolean("is_available");
            }
        } finally {
            DatabaseConnection.closeConnection(conn);
        }
    }

    public static List<Object[]> screenAdminAdmins(Boolean isActive) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "{call sp_screenAdmin(?)}";
        try (CallableStatement cstmt = conn.prepareCall(sql)) {
            if (isActive == null) {
                cstmt.setNull(1, Types.BOOLEAN);
            } else {
                cstmt.setBoolean(1, isActive);
            }
            try (ResultSet rs = cstmt.executeQuery()) {
            List<Object[]> list = new ArrayList<>();
            while (rs.next()) {
                Object[] row = {
                    rs.getInt("person_id"),
                    rs.getString("first_name"),
                    rs.getString("last_name"),
                    rs.getString("email"),
                    rs.getString("national_id"),
                    rs.getString("passport_number"),
                    rs.getString("gender"),
                    rs.getDate("birth_date"),
                    rs.getString("nationality"),
                    rs.getString("admin_level"),
                    rs.getBoolean("is_active")
                };
                list.add(row);
            }
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }
}
