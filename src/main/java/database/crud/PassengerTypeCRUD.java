package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.PassengerType;

public class PassengerTypeCRUD {

    public static void addPassengerType(PassengerType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Passenger_Type (type_name, discount_rate) VALUES (?, ?)")) {
            pstmt.setString(1, obj.getTypeName());
            pstmt.setBigDecimal(2, obj.getDiscountRate());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deletePassengerType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Passenger_Type WHERE passenger_type_id = ? ORDER BY passenger_type_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivatePassengerType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Passenger_Type SET is_active = FALSE WHERE passenger_type_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activatePassengerType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Passenger_Type SET is_active = TRUE WHERE passenger_type_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updatePassengerType(PassengerType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Passenger_Type SET is_active = ?, type_name = ?, discount_rate = ? WHERE passenger_type_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getTypeName());
            pstmt.setBigDecimal(3, obj.getDiscountRate());
            pstmt.setInt(4, obj.getPassengerTypeId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static PassengerType getPassengerTypeById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger_Type WHERE passenger_type_id = ? ORDER BY passenger_type_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            PassengerType obj = null;
            if (rs.next()) obj = mapPassengerType(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PassengerType> getAllPassengerType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger_Type ORDER BY passenger_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PassengerType> list = new ArrayList<>();
            while (rs.next()) list.add(mapPassengerType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PassengerType> getAllActivePassengerType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger_Type WHERE is_active = TRUE ORDER BY passenger_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PassengerType> list = new ArrayList<>();
            while (rs.next()) list.add(mapPassengerType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PassengerType> getAllInactivePassengerType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger_Type WHERE is_active = FALSE ORDER BY passenger_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PassengerType> list = new ArrayList<>();
            while (rs.next()) list.add(mapPassengerType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static PassengerType mapPassengerType(ResultSet rs) throws SQLException {
        PassengerType obj = new PassengerType();
        obj.setPassengerTypeId(rs.getInt("passenger_type_id"));
        obj.setTypeName(rs.getString("type_name"));
        obj.setDiscountRate(rs.getBigDecimal("discount_rate"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
