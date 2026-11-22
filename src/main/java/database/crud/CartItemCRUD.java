package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.CartItem;

public class CartItemCRUD {

    public static void addCartItem(CartItem obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Cart_Item (cart_id, voyage_id, cabin_id, ticket_type_id, passenger_type_id, unit_price) VALUES (?, ?, ?, ?, ?, ?)")) {
            pstmt.setInt(1, obj.getCartId());
            pstmt.setInt(2, obj.getVoyageId());
            pstmt.setInt(3, obj.getCabinId());
            pstmt.setInt(4, obj.getTicketTypeId());
            pstmt.setInt(5, obj.getPassengerTypeId());
            pstmt.setBigDecimal(6, obj.getUnitPrice());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteCartItem(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Cart_Item WHERE cart_item_id = ? ORDER BY cart_item_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateCartItem(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Cart_Item SET is_active = FALSE WHERE cart_item_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateCartItem(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Cart_Item SET is_active = TRUE WHERE cart_item_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateCartItem(CartItem obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Cart_Item SET is_active = ?, cart_id = ?, voyage_id = ?, cabin_id = ?, ticket_type_id = ?, passenger_type_id = ?, unit_price = ? WHERE cart_item_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getCartId());
            pstmt.setInt(3, obj.getVoyageId());
            pstmt.setInt(4, obj.getCabinId());
            pstmt.setInt(5, obj.getTicketTypeId());
            pstmt.setInt(6, obj.getPassengerTypeId());
            pstmt.setBigDecimal(7, obj.getUnitPrice());
            pstmt.setInt(8, obj.getCartItemId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static CartItem getCartItemById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cart_Item WHERE cart_item_id = ? ORDER BY cart_item_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            CartItem obj = null;
            if (rs.next()) obj = mapCartItem(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<CartItem> getAllCartItem() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cart_Item ORDER BY cart_item_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<CartItem> list = new ArrayList<>();
            while (rs.next()) list.add(mapCartItem(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<CartItem> getAllActiveCartItem() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cart_Item WHERE is_active = TRUE ORDER BY cart_item_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<CartItem> list = new ArrayList<>();
            while (rs.next()) list.add(mapCartItem(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<CartItem> getAllInactiveCartItem() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cart_Item WHERE is_active = FALSE ORDER BY cart_item_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<CartItem> list = new ArrayList<>();
            while (rs.next()) list.add(mapCartItem(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    // Checkout ekraninda toplam tutari hesaplamak icin: bir sepetin tum kalemleri
    public static List<CartItem> getCartItemsByCartId(int cartId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cart_Item WHERE cart_id = ? ORDER BY cart_item_id")) {
            pstmt.setInt(1, cartId);
            try (ResultSet rs = pstmt.executeQuery()) {
            List<CartItem> list = new ArrayList<>();
            while (rs.next()) list.add(mapCartItem(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static CartItem mapCartItem(ResultSet rs) throws SQLException {
        CartItem obj = new CartItem();
        obj.setCartItemId(rs.getInt("cart_item_id"));
        obj.setCartId(rs.getInt("cart_id"));
        obj.setVoyageId(rs.getInt("voyage_id"));
        obj.setCabinId(rs.getInt("cabin_id"));
        obj.setTicketTypeId(rs.getInt("ticket_type_id"));
        obj.setPassengerTypeId(rs.getInt("passenger_type_id"));
        obj.setUnitPrice(rs.getBigDecimal("unit_price"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
