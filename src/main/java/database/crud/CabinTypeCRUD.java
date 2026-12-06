package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.CabinType;

public class CabinTypeCRUD {

    public static void addCabinType(CabinType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Cabin_Type (type_name, base_price) VALUES (?, ?)")) {
            pstmt.setString(1, obj.getTypeName());
            pstmt.setBigDecimal(2, obj.getBasePrice());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteCabinType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Cabin_Type WHERE cabin_type_id = ? ORDER BY cabin_type_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateCabinType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Cabin_Type SET is_active = FALSE WHERE cabin_type_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateCabinType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Cabin_Type SET is_active = TRUE WHERE cabin_type_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateCabinType(CabinType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Cabin_Type SET is_active = ?, type_name = ?, base_price = ? WHERE cabin_type_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getTypeName());
            pstmt.setBigDecimal(3, obj.getBasePrice());
            pstmt.setInt(4, obj.getCabinTypeId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static CabinType getCabinTypeById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cabin_Type WHERE cabin_type_id = ? ORDER BY cabin_type_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            CabinType obj = null;
            if (rs.next()) obj = mapCabinType(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<CabinType> getAllCabinType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cabin_Type ORDER BY cabin_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<CabinType> list = new ArrayList<>();
            while (rs.next()) list.add(mapCabinType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<CabinType> getAllActiveCabinType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cabin_Type WHERE is_active = TRUE ORDER BY cabin_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<CabinType> list = new ArrayList<>();
            while (rs.next()) list.add(mapCabinType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<CabinType> getAllInactiveCabinType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cabin_Type WHERE is_active = FALSE ORDER BY cabin_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<CabinType> list = new ArrayList<>();
            while (rs.next()) list.add(mapCabinType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static CabinType mapCabinType(ResultSet rs) throws SQLException {
        CabinType obj = new CabinType();
        obj.setCabinTypeId(rs.getInt("cabin_type_id"));
        obj.setTypeName(rs.getString("type_name"));
        obj.setBasePrice(rs.getBigDecimal("base_price"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
