package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Voyage;

public class VoyageCRUD {

    public static void addVoyage(Voyage obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Voyage (voyage_type_id, route_id, ship_id, departure_time, estimated_arrival, status) VALUES (?, ?, ?, ?, ?, ?)")) {
            pstmt.setInt(1, obj.getVoyageTypeId());
            pstmt.setInt(2, obj.getRouteId());
            pstmt.setInt(3, obj.getShipId());
            pstmt.setTimestamp(4, obj.getDepartureTime() != null ? java.sql.Timestamp.valueOf(obj.getDepartureTime()) : null);
            pstmt.setTimestamp(5, obj.getEstimatedArrival() != null ? java.sql.Timestamp.valueOf(obj.getEstimatedArrival()) : null);
            pstmt.setString(6, obj.getStatus());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteVoyage(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Voyage WHERE voyage_id = ? ORDER BY voyage_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }
    
    public static void unactivateVoyage(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Voyage SET is_active = FALSE WHERE voyage_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateVoyage(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Voyage SET is_active = TRUE WHERE voyage_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateVoyage(Voyage obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Voyage SET is_active = ?, voyage_type_id = ?, route_id = ?, ship_id = ?, departure_time = ?, estimated_arrival = ?, status = ? WHERE voyage_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getVoyageTypeId());
            pstmt.setInt(3, obj.getRouteId());
            pstmt.setInt(4, obj.getShipId());
            pstmt.setTimestamp(5, obj.getDepartureTime() != null ? java.sql.Timestamp.valueOf(obj.getDepartureTime()) : null);
            pstmt.setTimestamp(6, obj.getEstimatedArrival() != null ? java.sql.Timestamp.valueOf(obj.getEstimatedArrival()) : null);
            pstmt.setString(6, obj.getStatus());
            pstmt.setInt(8, obj.getVoyageId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Voyage getVoyageById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage WHERE voyage_id = ? ORDER BY voyage_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Voyage obj = null;
            if (rs.next()) obj = mapVoyage(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Voyage> getAllVoyage() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage ORDER BY voyage_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Voyage> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyage(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Voyage> getAllActiveVoyage() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage WHERE is_active = TRUE ORDER BY voyage_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Voyage> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyage(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Voyage> getAllInactiveVoyage() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage WHERE is_active = FALSE ORDER BY voyage_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Voyage> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyage(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Voyage mapVoyage(ResultSet rs) throws SQLException {
        Voyage obj = new Voyage();
        obj.setVoyageId(rs.getInt("voyage_id"));
        obj.setVoyageTypeId(rs.getInt("voyage_type_id"));
        obj.setRouteId(rs.getInt("route_id"));
        obj.setShipId(rs.getInt("ship_id"));
        java.sql.Timestamp departureTime = rs.getTimestamp("departure_time");
        obj.setDepartureTime(departureTime != null ? departureTime.toLocalDateTime() : null);
        java.sql.Timestamp estimatedArrival = rs.getTimestamp("estimated_arrival");
        obj.setEstimatedArrival(estimatedArrival != null ? estimatedArrival.toLocalDateTime() : null);
        obj.setStatus(rs.getString("status"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}