package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.PortType;

public class PortTypeCRUD {

    public static void addPortType(PortType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Port_Type (type_name) VALUES (?)")) {
            pstmt.setString(1, obj.getTypeName());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deletePortType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Port_Type WHERE port_type_id = ? ORDER BY port_type_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivatePortType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Port_Type SET is_active = FALSE WHERE port_type_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activatePortType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Port_Type SET is_active = TRUE WHERE port_type_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updatePortType(PortType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Port_Type SET is_active = ?, type_name = ? WHERE port_type_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getTypeName());
            pstmt.setInt(3, obj.getPortTypeId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static PortType getPortTypeById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Port_Type WHERE port_type_id = ? ORDER BY port_type_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            PortType obj = null;
            if (rs.next()) obj = mapPortType(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PortType> getAllPortType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Port_Type ORDER BY port_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PortType> list = new ArrayList<>();
            while (rs.next()) list.add(mapPortType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PortType> getAllActivePortType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Port_Type WHERE is_active = TRUE ORDER BY port_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PortType> list = new ArrayList<>();
            while (rs.next()) list.add(mapPortType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PortType> getAllInactivePortType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Port_Type WHERE is_active = FALSE ORDER BY port_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PortType> list = new ArrayList<>();
            while (rs.next()) list.add(mapPortType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static PortType mapPortType(ResultSet rs) throws SQLException {
        PortType obj = new PortType();
        obj.setPortTypeId(rs.getInt("port_type_id"));
        obj.setTypeName(rs.getString("type_name"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
