package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Invoice;

public class InvoiceCRUD {

    public static int addInvoice(Invoice obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Invoice (ticket_id, invoice_number, total_amount, issue_date) VALUES (?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, obj.getTicketId());
            pstmt.setString(2, obj.getInvoiceNumber());
            pstmt.setBigDecimal(3, obj.getTotalAmount());
            pstmt.setTimestamp(4, obj.getIssueDate() != null ? java.sql.Timestamp.valueOf(obj.getIssueDate()) : null);
            pstmt.executeUpdate();
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
            int newId = keys.next() ? keys.getInt(1) : -1;
            return newId;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteInvoice(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Invoice WHERE invoice_id = ? ORDER BY invoice_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateInvoice(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Invoice SET is_active = FALSE WHERE invoice_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateInvoice(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Invoice SET is_active = TRUE WHERE invoice_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateInvoice(Invoice obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Invoice SET is_active = ?, ticket_id = ?, invoice_number = ?, total_amount = ?, issue_date = ? WHERE invoice_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getTicketId());
            pstmt.setString(3, obj.getInvoiceNumber());
            pstmt.setBigDecimal(4, obj.getTotalAmount());
            pstmt.setTimestamp(5, obj.getIssueDate() != null ? java.sql.Timestamp.valueOf(obj.getIssueDate()) : null);
            pstmt.setInt(6, obj.getInvoiceId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Invoice getInvoiceById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Invoice WHERE invoice_id = ? ORDER BY invoice_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Invoice obj = null;
            if (rs.next()) obj = mapInvoice(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Invoice> getAllInvoice() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Invoice ORDER BY invoice_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Invoice> list = new ArrayList<>();
            while (rs.next()) list.add(mapInvoice(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Invoice> getAllActiveInvoice() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Invoice WHERE is_active = TRUE ORDER BY invoice_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Invoice> list = new ArrayList<>();
            while (rs.next()) list.add(mapInvoice(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Invoice> getAllInactiveInvoice() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Invoice WHERE is_active = FALSE ORDER BY invoice_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Invoice> list = new ArrayList<>();
            while (rs.next()) list.add(mapInvoice(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Invoice mapInvoice(ResultSet rs) throws SQLException {
        Invoice obj = new Invoice();
        obj.setInvoiceId(rs.getInt("invoice_id"));
        obj.setTicketId(rs.getInt("ticket_id"));
        obj.setInvoiceNumber(rs.getString("invoice_number"));
        obj.setTotalAmount(rs.getBigDecimal("total_amount"));
        java.sql.Timestamp issueDate = rs.getTimestamp("issue_date");
        obj.setIssueDate(issueDate != null ? issueDate.toLocalDateTime() : null);
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}