package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.PaymentMethod;

public class PaymentMethodCRUD {

    public static void addPaymentMethod(PaymentMethod obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Payment_Method (method_name) VALUES (?)")) {
            pstmt.setString(1, obj.getMethodName());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deletePaymentMethod(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Payment_Method WHERE payment_method_id = ? ORDER BY payment_method_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

        public static void unactivatePaymentMethod(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Payment_Method SET is_active = FALSE WHERE payment_method_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activatePaymentMethod(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Payment_Method SET is_active = TRUE WHERE payment_method_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updatePaymentMethod(PaymentMethod obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Payment_Method SET is_active = ?, method_name = ? WHERE payment_method_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getMethodName());
            pstmt.setInt(3, obj.getPaymentMethodId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static PaymentMethod getPaymentMethodById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Payment_Method WHERE payment_method_id = ? ORDER BY payment_method_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            PaymentMethod obj = null;
            if (rs.next()) obj = mapPaymentMethod(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PaymentMethod> getAllPaymentMethod() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Payment_Method ORDER BY payment_method_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PaymentMethod> list = new ArrayList<>();
            while (rs.next()) list.add(mapPaymentMethod(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PaymentMethod> getAllActivePaymentMethod() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Payment_Method WHERE is_active = TRUE ORDER BY payment_method_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PaymentMethod> list = new ArrayList<>();
            while (rs.next()) list.add(mapPaymentMethod(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PaymentMethod> getAllInactivePaymentMethod() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Payment_Method WHERE is_active = FALSE ORDER BY payment_method_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PaymentMethod> list = new ArrayList<>();
            while (rs.next()) list.add(mapPaymentMethod(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static PaymentMethod mapPaymentMethod(ResultSet rs) throws SQLException {
        PaymentMethod obj = new PaymentMethod();
        obj.setPaymentMethodId(rs.getInt("payment_method_id"));
        obj.setMethodName(rs.getString("method_name"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}