package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Port;

public class PortCRUD {

    public static void addPort(Port obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Port (country_id, port_type_id, port_name, city_id, capacity) VALUES (?, ?, ?, ?, ?)")) {
            pstmt.setInt(1, obj.getCountryId());
            pstmt.setInt(2, obj.getPortTypeId());
            pstmt.setString(3, obj.getPortName());
            pstmt.setInt(4, obj.getCityId());
            pstmt.setInt(5, obj.getCapacity());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deletePort(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Port WHERE port_id = ? ORDER BY port_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivatePort(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Port SET is_active = FALSE WHERE port_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activatePort(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Port SET is_active = TRUE WHERE port_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updatePort(Port obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Port SET is_active = ?, country_id = ?, port_type_id = ?, port_name = ?, city_id = ?, capacity = ? WHERE port_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getCountryId());
            pstmt.setInt(3, obj.getPortTypeId());
            pstmt.setString(4, obj.getPortName());
            pstmt.setInt(5, obj.getCityId());
            pstmt.setInt(6, obj.getCapacity());
            pstmt.setInt(7, obj.getPortId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Port getPortById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Port WHERE port_id = ? ORDER BY port_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Port obj = null;
            if (rs.next()) obj = mapPort(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Port> getAllPort() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Port ORDER BY port_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Port> list = new ArrayList<>();
            while (rs.next()) list.add(mapPort(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Port> getAllActivePort() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Port WHERE is_active = TRUE ORDER BY port_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Port> list = new ArrayList<>();
            while (rs.next()) list.add(mapPort(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Port> getAllInactivePort() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Port WHERE is_active = FALSE ORDER BY port_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Port> list = new ArrayList<>();
            while (rs.next()) list.add(mapPort(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Port mapPort(ResultSet rs) throws SQLException {
        Port obj = new Port();
        obj.setPortId(rs.getInt("port_id"));
        obj.setCountryId(rs.getInt("country_id"));
        obj.setPortTypeId(rs.getInt("port_type_id"));
        obj.setPortName(rs.getString("port_name"));
        obj.setCityId(rs.getInt("city_id"));
        obj.setCapacity(rs.getInt("capacity"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
