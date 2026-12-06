package database.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import classes.Agency;
import database.DatabaseConnection;

public class AgencyCRUD {

    public static void addAgency(Agency obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Agency (agency_name, contact_person, commission_rate) VALUES (?, ?, ?)")) {
            pstmt.setString(1, obj.getAgencyName());
            pstmt.setString(2, obj.getContactPerson());
            pstmt.setBigDecimal(3, obj.getCommissionRate());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteAgency(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Agency WHERE agency_id = ? ORDER BY agency_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }
    
    public static void unactivateAgency(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Agency SET is_active = FALSE WHERE agency_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateAgency(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Agency SET is_active = TRUE WHERE agency_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateAgency(Agency obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Agency SET is_active = ?, agency_name = ?, contact_person = ?, commission_rate = ? WHERE agency_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getAgencyName());
            pstmt.setString(3, obj.getContactPerson());
            pstmt.setBigDecimal(4, obj.getCommissionRate());
            pstmt.setInt(5, obj.getAgencyId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Agency getAgencyById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Agency WHERE agency_id = ? ORDER BY agency_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Agency obj = null;
            if (rs.next()) obj = mapAgency(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Agency> getAllAgency() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Agency ORDER BY agency_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Agency> list = new ArrayList<>();
            while (rs.next()) list.add(mapAgency(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Agency> getAllActiveAgency() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Agency WHERE is_active = TRUE ORDER BY agency_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Agency> list = new ArrayList<>();
            while (rs.next()) list.add(mapAgency(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Agency> getAllInactiveAgency() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Agency WHERE is_active = FALSE ORDER BY agency_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Agency> list = new ArrayList<>();
            while (rs.next()) list.add(mapAgency(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Agency mapAgency(ResultSet rs) throws SQLException {
        Agency obj = new Agency();
        obj.setAgencyId(rs.getInt("agency_id"));
        obj.setAgencyName(rs.getString("agency_name"));
        obj.setContactPerson(rs.getString("contact_person"));
        obj.setCommissionRate(rs.getBigDecimal("commission_rate"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
