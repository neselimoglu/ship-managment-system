package database.crud;

import java.sql.*;
import database.DatabaseConnection;

import java.util.ArrayList;
import java.util.List;
import classes.VoyageType;

public class VoyageTypeCRUD {

    public static void addVoyageType(VoyageType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Voyage_Type (type_name) VALUES (?)")) {
            pstmt.setString(1, obj.getTypeName());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteVoyageType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Voyage_Type WHERE voyage_type_id = ? ORDER BY voyage_type_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateVoyageType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Voyage_Type SET is_active = FALSE WHERE voyage_type_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateVoyageType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Voyage_Type SET is_active = TRUE WHERE voyage_type_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateVoyageType(VoyageType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Voyage_Type SET is_active = ?, type_name = ? WHERE voyage_type_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getTypeName());
            pstmt.setInt(3, obj.getVoyageTypeId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static VoyageType getVoyageTypeById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Type WHERE voyage_type_id = ? ORDER BY voyage_type_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            VoyageType obj = null;
            if (rs.next()) obj = mapVoyageType(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageType> getAllVoyageType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Type ORDER BY voyage_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageType> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageType> getAllActiveVoyageType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Type WHERE is_active = TRUE ORDER BY voyage_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageType> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageType> getAllInactiveVoyageType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Type WHERE is_active = FALSE ORDER BY voyage_type_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageType> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageType(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static VoyageType mapVoyageType(ResultSet rs) throws SQLException {
        VoyageType obj = new VoyageType();
        obj.setVoyageTypeId(rs.getInt("voyage_type_id"));
        obj.setTypeName(rs.getString("type_name"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
