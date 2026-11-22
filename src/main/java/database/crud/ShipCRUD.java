package database.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import classes.Ship;
import database.DatabaseConnection;

public class ShipCRUD {

    public static void addShip(Ship obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Ship (ship_model_id, ship_name, registry_number, is_active) VALUES (?, ?, ?, ?)")) {
            pstmt.setInt(1, obj.getShipModelId());
            pstmt.setString(2, obj.getShipName());
            pstmt.setString(3, obj.getRegistryNumber());
            pstmt.setBoolean(4, obj.getIsActive());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteShip(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Ship WHERE ship_id = ? ORDER BY ship_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateShip(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Ship SET is_active = FALSE WHERE ship_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateShip(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Ship SET is_active = TRUE WHERE ship_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateShip(Ship obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Ship SET is_active = ?, ship_model_id = ?, ship_name = ?, registry_number = ? WHERE ship_id = ?")) {
            pstmt.setBoolean(1, obj.getIsActive());
            pstmt.setInt(2, obj.getShipModelId());
            pstmt.setString(3, obj.getShipName());
            pstmt.setString(4, obj.getRegistryNumber());
            pstmt.setInt(5, obj.getShipId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Ship getShipById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship WHERE ship_id = ? ORDER BY ship_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Ship obj = null;
            if (rs.next()) obj = mapShip(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Ship> getAllShip() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship ORDER BY ship_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Ship> list = new ArrayList<>();
            while (rs.next()) list.add(mapShip(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Ship> getAllActiveShip() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship WHERE is_active = TRUE ORDER BY ship_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Ship> list = new ArrayList<>();
            while (rs.next()) list.add(mapShip(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Ship> getAllInactiveShip() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship WHERE is_active = FALSE ORDER BY ship_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Ship> list = new ArrayList<>();
            while (rs.next()) list.add(mapShip(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Ship mapShip(ResultSet rs) throws SQLException {
        Ship obj = new Ship();
        obj.setShipId(rs.getInt("ship_id"));
        obj.setShipModelId(rs.getInt("ship_model_id"));
        obj.setShipName(rs.getString("ship_name"));
        obj.setRegistryNumber(rs.getString("registry_number"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}