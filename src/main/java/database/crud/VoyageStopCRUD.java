package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.VoyageStop;

public class VoyageStopCRUD {

    public static void addVoyageStop(VoyageStop obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Voyage_Stop (voyage_id, route_stop_id, arrival_time, departure_time) VALUES (?, ?, ?, ?)")) {
            pstmt.setInt(1, obj.getVoyageId());
            pstmt.setInt(2, obj.getRouteStopId());
            pstmt.setTimestamp(3, obj.getArrivalTime() != null ? java.sql.Timestamp.valueOf(obj.getArrivalTime()) : null);
            pstmt.setTimestamp(4, obj.getDepartureTime() != null ? java.sql.Timestamp.valueOf(obj.getDepartureTime()) : null);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteVoyageStop(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Voyage_Stop WHERE voyage_stop_id = ? ORDER BY voyage_stop_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateVoyageStop(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Voyage_Stop SET is_active = FALSE WHERE voyage_stop_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateVoyageStop(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Voyage_Stop SET is_active = TRUE WHERE voyage_stop_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateVoyageStop(VoyageStop obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Voyage_Stop SET is_active = ?, voyage_id = ?, route_stop_id = ?, arrival_time = ?, departure_time = ? WHERE voyage_stop_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getVoyageId());
            pstmt.setInt(3, obj.getRouteStopId());
            pstmt.setTimestamp(4, obj.getArrivalTime() != null ? java.sql.Timestamp.valueOf(obj.getArrivalTime()) : null);
            pstmt.setTimestamp(5, obj.getDepartureTime() != null ? java.sql.Timestamp.valueOf(obj.getDepartureTime()) : null);
            pstmt.setInt(6, obj.getVoyageStopId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static VoyageStop getVoyageStopById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Stop WHERE voyage_stop_id = ? ORDER BY voyage_stop_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            VoyageStop obj = null;
            if (rs.next()) obj = mapVoyageStop(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageStop> getAllVoyageStop() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Stop ORDER BY voyage_stop_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageStop> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageStop(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageStop> getAllActiveVoyageStop() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Stop WHERE is_active = TRUE ORDER BY voyage_stop_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageStop> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageStop(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageStop> getAllInactiveVoyageStop() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Stop WHERE is_active = FALSE ORDER BY voyage_stop_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageStop> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageStop(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static VoyageStop mapVoyageStop(ResultSet rs) throws SQLException {
        VoyageStop obj = new VoyageStop();
        obj.setVoyageStopId(rs.getInt("voyage_stop_id"));
        obj.setVoyageId(rs.getInt("voyage_id"));
        obj.setRouteStopId(rs.getInt("route_stop_id"));
        java.sql.Timestamp arrivalTime = rs.getTimestamp("arrival_time");
        obj.setArrivalTime(arrivalTime != null ? arrivalTime.toLocalDateTime() : null);
        java.sql.Timestamp departureTime = rs.getTimestamp("departure_time");
        obj.setDepartureTime(departureTime != null ? departureTime.toLocalDateTime() : null);
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}