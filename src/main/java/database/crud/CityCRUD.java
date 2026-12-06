package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.City;

public class CityCRUD {

    public static void addCity(City obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO City (country_id, city_name) VALUES (?, ?)")) {
            pstmt.setInt(1, obj.getCountryId());
            pstmt.setString(2, obj.getCityName());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteCity(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM City WHERE city_id = ? ORDER BY city_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateCity(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE City SET is_active = FALSE WHERE city_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateCity(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE City SET is_active = TRUE WHERE city_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateCity(City obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE City SET is_active = ?, country_id = ?, city_name = ? WHERE city_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getCountryId());
            pstmt.setString(3, obj.getCityName());
            pstmt.setInt(4, obj.getCityId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static City getCityById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM City WHERE city_id = ? ORDER BY city_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            City obj = null;
            if (rs.next()) obj = mapCity(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<City> getAllCity() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM City ORDER BY city_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<City> list = new ArrayList<>();
            while (rs.next()) list.add(mapCity(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<City> getAllActiveCity() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM City WHERE is_active = TRUE ORDER BY city_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<City> list = new ArrayList<>();
            while (rs.next()) list.add(mapCity(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<City> getAllInactiveCity() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM City WHERE is_active = FALSE ORDER BY city_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<City> list = new ArrayList<>();
            while (rs.next()) list.add(mapCity(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static City mapCity(ResultSet rs) throws SQLException {
        City obj = new City();
        obj.setCityId(rs.getInt("city_id"));
        obj.setCountryId(rs.getInt("country_id"));
        obj.setCityName(rs.getString("city_name"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
