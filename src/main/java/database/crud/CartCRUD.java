package database.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import classes.Cart;
import database.DatabaseConnection;

public class CartCRUD {

    public static int addCart(Cart obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Cart (passenger_id, status) VALUES (?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, obj.getPassengerId());
            pstmt.setString(2, obj.getStatus());
            pstmt.executeUpdate();
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
            int newId = keys.next() ? keys.getInt(1) : -1;
            return newId;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteCart(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Cart WHERE cart_id = ? ORDER BY cart_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateCart(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Cart SET is_active = FALSE WHERE cart_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateCart(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Cart SET is_active = TRUE WHERE cart_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateCart(Cart obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Cart SET is_active = ?, passenger_id = ?, status = ? WHERE cart_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getPassengerId());
            pstmt.setString(3, obj.getStatus());
            pstmt.setInt(4, obj.getCartId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Cart getCartById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cart WHERE cart_id = ? ORDER BY cart_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Cart obj = null;
            if (rs.next()) obj = mapCart(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Cart> getAllCart() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cart ORDER BY cart_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Cart> list = new ArrayList<>();
            while (rs.next()) list.add(mapCart(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Cart> getAllActiveCart() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cart WHERE is_active = TRUE ORDER BY cart_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Cart> list = new ArrayList<>();
            while (rs.next()) list.add(mapCart(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Cart> getAllInactiveCart() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cart WHERE is_active = FALSE ORDER BY cart_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Cart> list = new ArrayList<>();
            while (rs.next()) list.add(mapCart(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    // Yolcunun aktif sepetini getirir (yoksa null)
    public static Cart getActiveCartByPassenger(int passengerId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cart WHERE passenger_id = ? AND status = 'Active' ORDER BY cart_id DESC LIMIT 1")) {
            pstmt.setInt(1, passengerId);
            try (ResultSet rs = pstmt.executeQuery()) {
            Cart obj = null;
            if (rs.next()) obj = mapCart(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    // Sepet durumunu gunceller: 'Active', 'Completed', 'Abandoned'
    public static void updateCartStatus(int cartId, String status) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Cart SET status = ? WHERE cart_id = ?")) {
            pstmt.setString(1, status);
            pstmt.setInt(2, cartId);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Cart mapCart(ResultSet rs) throws SQLException {
        Cart obj = new Cart();
        obj.setCartId(rs.getInt("cart_id"));
        obj.setPassengerId(rs.getInt("passenger_id"));
        obj.setCreatedDate(rs.getTimestamp("created_date"));
        obj.setStatus(rs.getString("status"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
