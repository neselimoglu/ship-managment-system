package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Ticket;

public class TicketCRUD {

    public static int addTicket(Ticket obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Ticket (voyage_id, passenger_id, cabin_id, ticket_type_id, agency_id, pnr_code, sale_date, ticket_price, status) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, obj.getVoyageId());
            pstmt.setInt(2, obj.getPassengerId());
            pstmt.setInt(3, obj.getCabinId());
            pstmt.setInt(4, obj.getTicketTypeId());
            pstmt.setObject(5, obj.getAgencyId(), Types.INTEGER);
            pstmt.setString(6, obj.getPnrCode());
            pstmt.setTimestamp(7, obj.getSaleDate() != null ? java.sql.Timestamp.valueOf(obj.getSaleDate()) : null);
            pstmt.setBigDecimal(8, obj.getTicketPrice());
            pstmt.setString(9, obj.getStatus());
            pstmt.executeUpdate();
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
            int newId = keys.next() ? keys.getInt(1) : -1;
            return newId;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteTicket(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Ticket WHERE ticket_id = ? ORDER BY ticket_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateTicket(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Ticket SET is_active = FALSE WHERE ticket_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateTicket(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Ticket SET is_active = TRUE WHERE ticket_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateTicket(Ticket obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Ticket SET is_active = ?, voyage_id = ?, passenger_id = ?, cabin_id = ?, ticket_type_id = ?, agency_id = ?, pnr_code = ?, sale_date = ?, ticket_price = ?, status = ? WHERE ticket_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getVoyageId());
            pstmt.setInt(3, obj.getPassengerId());
            pstmt.setInt(4, obj.getCabinId());
            pstmt.setInt(5, obj.getTicketTypeId());
            pstmt.setObject(6, obj.getAgencyId(), Types.INTEGER);
            pstmt.setString(7, obj.getPnrCode());
            pstmt.setTimestamp(8, obj.getSaleDate() != null ? java.sql.Timestamp.valueOf(obj.getSaleDate()) : null);
            pstmt.setBigDecimal(9, obj.getTicketPrice());
            pstmt.setString(10, obj.getStatus());
            pstmt.setInt(11, obj.getTicketId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Ticket getTicketById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ticket WHERE ticket_id = ? ORDER BY ticket_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Ticket obj = null;
            if (rs.next()) obj = mapTicket(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Ticket> getAllTicket() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ticket ORDER BY ticket_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Ticket> list = new ArrayList<>();
            while (rs.next()) list.add(mapTicket(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Ticket> getAllActiveTicket() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ticket WHERE is_active = TRUE ORDER BY ticket_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Ticket> list = new ArrayList<>();
            while (rs.next()) list.add(mapTicket(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Ticket> getAllInactiveTicket() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ticket WHERE is_active = FALSE ORDER BY ticket_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Ticket> list = new ArrayList<>();
            while (rs.next()) list.add(mapTicket(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Ticket mapTicket(ResultSet rs) throws SQLException {
        Ticket obj = new Ticket();
        obj.setTicketId(rs.getInt("ticket_id"));
        obj.setVoyageId(rs.getInt("voyage_id"));
        obj.setPassengerId(rs.getInt("passenger_id"));
        obj.setCabinId(rs.getInt("cabin_id"));
        obj.setTicketTypeId(rs.getInt("ticket_type_id"));
        obj.setAgencyId(rs.getObject("agency_id", Integer.class));
        obj.setPnrCode(rs.getString("pnr_code"));
        java.sql.Timestamp saleDate = rs.getTimestamp("sale_date");
        obj.setSaleDate(saleDate != null ? saleDate.toLocalDateTime() : null);
        obj.setTicketPrice(rs.getBigDecimal("ticket_price"));
        obj.setStatus(rs.getString("status"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}