package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Payment;

public class PaymentCRUD {

    public static void addPayment(Payment obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Payment (invoice_id, payment_method_id, payment_date, amount, transaction_reference) VALUES (?, ?, ?, ?, ?)")) {
            pstmt.setInt(1, obj.getInvoiceId());
            pstmt.setInt(2, obj.getPaymentMethodId());
            pstmt.setTimestamp(3, obj.getPaymentDate() != null ? java.sql.Timestamp.valueOf(obj.getPaymentDate()) : null);
            pstmt.setBigDecimal(4, obj.getAmount());
            pstmt.setString(5, obj.getTransactionReference());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deletePayment(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Payment WHERE payment_id = ? ORDER BY payment_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivatePayment(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Payment SET is_active = FALSE WHERE payment_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activatePayment(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Payment SET is_active = TRUE WHERE payment_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updatePayment(Payment obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Payment SET is_active = ?, invoice_id = ?, payment_method_id = ?, payment_date = ?, amount = ?, transaction_reference = ? WHERE payment_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getInvoiceId());
            pstmt.setInt(3, obj.getPaymentMethodId());
            pstmt.setTimestamp(4, obj.getPaymentDate() != null ? java.sql.Timestamp.valueOf(obj.getPaymentDate()) : null);
            pstmt.setBigDecimal(5, obj.getAmount());
            pstmt.setString(6, obj.getTransactionReference());
            pstmt.setInt(7, obj.getPaymentId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Payment getPaymentById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Payment WHERE payment_id = ? ORDER BY payment_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Payment obj = null;
            if (rs.next()) obj = mapPayment(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Payment> getAllPayment() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Payment ORDER BY payment_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Payment> list = new ArrayList<>();
            while (rs.next()) list.add(mapPayment(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Payment> getAllActivePayment() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Payment WHERE is_active = TRUE ORDER BY payment_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Payment> list = new ArrayList<>();
            while (rs.next()) list.add(mapPayment(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Payment> getAllInactivePayment() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Payment WHERE is_active = FALSE ORDER BY payment_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Payment> list = new ArrayList<>();
            while (rs.next()) list.add(mapPayment(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Payment mapPayment(ResultSet rs) throws SQLException {
        Payment obj = new Payment();
        obj.setPaymentId(rs.getInt("payment_id"));
        obj.setInvoiceId(rs.getInt("invoice_id"));
        obj.setPaymentMethodId(rs.getInt("payment_method_id"));
        java.sql.Timestamp paymentDate = rs.getTimestamp("payment_date");
        obj.setPaymentDate(paymentDate != null ? paymentDate.toLocalDateTime() : null);
        obj.setAmount(rs.getBigDecimal("amount"));
        obj.setTransactionReference(rs.getString("transaction_reference"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}