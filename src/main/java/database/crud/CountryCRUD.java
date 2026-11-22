package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Country;

public class CountryCRUD {

    public static void addCountry(Country obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Country (region_id, country_name) VALUES (?, ?)")) {
            pstmt.setInt(1, obj.getRegionId());
            pstmt.setString(2, obj.getCountryName());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteCountry(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Country WHERE country_id = ? ORDER BY country_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateCountry(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Country SET is_active = FALSE WHERE country_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateCountry(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Country SET is_active = TRUE WHERE country_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateCountry(Country obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Country SET is_active = ?, region_id = ?, country_name = ? WHERE country_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getRegionId());
            pstmt.setString(3, obj.getCountryName());
            pstmt.setInt(4, obj.getCountryId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Country getCountryById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Country WHERE country_id = ? ORDER BY country_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Country obj = null;
            if (rs.next()) obj = mapCountry(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Country> getAllCountry() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Country ORDER BY country_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Country> list = new ArrayList<>();
            while (rs.next()) list.add(mapCountry(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Country> getAllActiveCountry() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Country WHERE is_active = TRUE ORDER BY country_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Country> list = new ArrayList<>();
            while (rs.next()) list.add(mapCountry(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Country> getAllInactiveCountry() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Country WHERE is_active = FALSE ORDER BY country_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Country> list = new ArrayList<>();
            while (rs.next()) list.add(mapCountry(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Country mapCountry(ResultSet rs) throws SQLException {
        Country obj = new Country();
        obj.setCountryId(rs.getInt("country_id"));
        obj.setRegionId(rs.getInt("region_id"));
        obj.setCountryName(rs.getString("country_name"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
