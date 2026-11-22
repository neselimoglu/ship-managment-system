package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.TicketType;

public class TicketTypeCRUD {

    public static void addTicketType(TicketType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Ticket_Type (type_name, price_multiplier, baggage_allowance_kg) VALUES (?, ?, ?)")) {
            pstmt.setString(1, obj.getTypeName());
            pstmt.setBigDecimal(2, obj.getPriceMultiplier());
            pstmt.setInt(3, obj.getBaggageAllowanceKg());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteTicketType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Ticket_Type WHERE ticket_type_id = ? ORDER BY ticket_type_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateTicketType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Ticket_Type SET is_active = FALSE WHERE ticket_type_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateTicketType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Ticket_Type SET is_active = TRUE WHERE ticket_type_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateTicketType(TicketType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Ticket_Type SET is_active = ?, type_name = ?, price_multiplier = ?, baggage_allowance_kg = ? WHERE ticket_type_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getTypeName());
            pstmt.setBigDecimal(3, obj.getPriceMultiplier());
            pstmt.setInt(4, obj.getBaggageAllowanceKg());
            pstmt.setInt(5, obj.getTicketTypeId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static TicketType getTicketTypeById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ticket_Type WHERE ticket_type_id = ? ORDER BY ticket_type_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            TicketType obj = null;
            if (rs.next()) obj = mapTicketType(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<TicketType> getAllTicketType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ticket_Type ORDER BY ticket_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<TicketType> list = new ArrayList<>();
            while (rs.next()) list.add(mapTicketType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<TicketType> getAllActiveTicketType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ticket_Type WHERE is_active = TRUE ORDER BY ticket_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<TicketType> list = new ArrayList<>();
            while (rs.next()) list.add(mapTicketType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<TicketType> getAllInactiveTicketType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ticket_Type WHERE is_active = FALSE ORDER BY ticket_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<TicketType> list = new ArrayList<>();
            while (rs.next()) list.add(mapTicketType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static TicketType mapTicketType(ResultSet rs) throws SQLException {
        TicketType obj = new TicketType();
        obj.setTicketTypeId(rs.getInt("ticket_type_id"));
        obj.setTypeName(rs.getString("type_name"));
        obj.setPriceMultiplier(rs.getBigDecimal("price_multiplier"));
        obj.setBaggageAllowanceKg(rs.getInt("baggage_allowance_kg"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
