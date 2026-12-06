package database.crud;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import database.DatabaseConnection;
import classes.Baggage;

public class BaggageCRUD {

    public static void addBaggage(Baggage obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Baggage (ticket_id, weight_kg, is_delivered) VALUES (?, ?, ?)")) {
            pstmt.setInt(1, obj.getTicketId());
            pstmt.setBigDecimal(2, obj.getWeightKg());
            pstmt.setBoolean(3, obj.getIsDelivered()); 
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteBaggage(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Baggage WHERE baggage_id = ? ORDER BY baggage_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

        public static void unactivateBaggage(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Baggage SET is_active = FALSE WHERE baggage_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateBaggage(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Baggage SET is_active = TRUE WHERE baggage_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateBaggage(Baggage obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Baggage SET is_active = ?, ticket_id = ?, weight_kg = ?, is_delivered = ? WHERE baggage_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getTicketId());
            pstmt.setBigDecimal(3, obj.getWeightKg());
            pstmt.setBoolean(4, obj.getIsDelivered());
            pstmt.setInt(5, obj.getBaggageId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Baggage getBaggageById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Baggage WHERE baggage_id = ? ORDER BY baggage_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Baggage obj = null;
            if (rs.next()) obj = mapBaggage(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Baggage> getAllBaggage() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Baggage ORDER BY baggage_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Baggage> list = new ArrayList<>();
            while (rs.next()) list.add(mapBaggage(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Baggage> getAllActiveBaggage() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Baggage WHERE is_active = TRUE ORDER BY baggage_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Baggage> list = new ArrayList<>();
            while (rs.next()) list.add(mapBaggage(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Baggage> getAllInactiveBaggage() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Baggage WHERE is_active = FALSE ORDER BY baggage_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Baggage> list = new ArrayList<>();
            while (rs.next()) list.add(mapBaggage(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Baggage mapBaggage(ResultSet rs) throws SQLException {
        Baggage obj = new Baggage();
        obj.setBaggageId(rs.getInt("baggage_id"));
        obj.setTicketId(rs.getInt("ticket_id"));
        obj.setWeightKg(rs.getBigDecimal("weight_kg"));
        obj.setIsDelivered(rs.getBoolean("is_delivered"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}