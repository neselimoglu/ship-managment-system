package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Region;

public class RegionCRUD {

    public static void addRegion(Region obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Region (region_name) VALUES (?)")) {
            pstmt.setString(1, obj.getRegionName());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteRegion(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Region WHERE region_id = ? ORDER BY region_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateRegion(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Region SET is_active = FALSE WHERE region_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateRegion(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Region SET is_active = TRUE WHERE region_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateRegion(Region obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Region SET is_active = ?, region_name = ? WHERE region_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getRegionName());
            pstmt.setInt(3, obj.getRegionId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Region getRegionById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Region WHERE region_id = ? ORDER BY region_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Region obj = null;
            if (rs.next()) obj = mapRegion(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Region> getAllRegion() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Region ORDER BY region_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Region> list = new ArrayList<>();
            while (rs.next()) list.add(mapRegion(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Region> getAllActiveRegion() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Region WHERE is_active = TRUE ORDER BY region_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Region> list = new ArrayList<>();
            while (rs.next()) list.add(mapRegion(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Region> getAllInactiveRegion() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Region WHERE is_active = FALSE ORDER BY region_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Region> list = new ArrayList<>();
            while (rs.next()) list.add(mapRegion(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Region mapRegion(ResultSet rs) throws SQLException {
        Region obj = new Region();
        obj.setRegionId(rs.getInt("region_id"));
        obj.setRegionName(rs.getString("region_name"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
