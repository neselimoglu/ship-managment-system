package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.ShipMaintenance;

public class ShipMaintenanceCRUD {

    public static void addShipMaintenance(ShipMaintenance obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Ship_Maintenance (ship_id, maintenance_date, description, cost) VALUES (?, ?, ?, ?)")) {
            pstmt.setInt(1, obj.getShipId());
            pstmt.setDate(2, obj.getMaintenanceDate() != null ? java.sql.Date.valueOf(obj.getMaintenanceDate()) : null);
            pstmt.setString(3, obj.getDescription());
            pstmt.setBigDecimal(4, obj.getCost());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteShipMaintenance(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Ship_Maintenance WHERE ship_maintenance_id = ? ORDER BY ship_maintenance_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateShipMaintenance(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Ship_Maintenance SET is_active = FALSE WHERE ship_maintenance_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateShipMaintenance(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Ship_Maintenance SET is_active = TRUE WHERE ship_maintenance_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateShipMaintenance(ShipMaintenance obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Ship_Maintenance SET is_active = ?, ship_id = ?, maintenance_date = ?, description = ?, cost = ? WHERE ship_maintenance_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getShipId());
            pstmt.setDate(3, obj.getMaintenanceDate() != null ? java.sql.Date.valueOf(obj.getMaintenanceDate()) : null);
            pstmt.setString(4, obj.getDescription());
            pstmt.setBigDecimal(5, obj.getCost());
            pstmt.setInt(6, obj.getShipMaintenanceId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static ShipMaintenance getShipMaintenanceById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship_Maintenance WHERE ship_maintenance_id = ? ORDER BY ship_maintenance_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            ShipMaintenance obj = null;
            if (rs.next()) obj = mapShipMaintenance(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<ShipMaintenance> getAllShipMaintenance() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship_Maintenance ORDER BY ship_maintenance_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<ShipMaintenance> list = new ArrayList<>();
            while (rs.next()) list.add(mapShipMaintenance(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<ShipMaintenance> getAllActiveShipMaintenance() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship_Maintenance WHERE is_active = TRUE ORDER BY ship_maintenance_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<ShipMaintenance> list = new ArrayList<>();
            while (rs.next()) list.add(mapShipMaintenance(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<ShipMaintenance> getAllInactiveShipMaintenance() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship_Maintenance WHERE is_active = FALSE ORDER BY ship_maintenance_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<ShipMaintenance> list = new ArrayList<>();
            while (rs.next()) list.add(mapShipMaintenance(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static ShipMaintenance mapShipMaintenance(ResultSet rs) throws SQLException {
        ShipMaintenance obj = new ShipMaintenance();
        obj.setShipMaintenanceId(rs.getInt("ship_maintenance_id"));
        obj.setShipId(rs.getInt("ship_id"));
        java.sql.Date maintenanceDate = rs.getDate("maintenance_date");
        obj.setMaintenanceDate(maintenanceDate != null ? maintenanceDate.toLocalDate() : null);
        obj.setDescription(rs.getString("description"));
        obj.setCost(rs.getBigDecimal("cost"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}