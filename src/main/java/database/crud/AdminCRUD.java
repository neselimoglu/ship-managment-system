package database.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import classes.Admin;
import database.DatabaseConnection;

public class AdminCRUD {

    public static void addAdmin(Admin obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Admin (person_id, admin_level) VALUES (?, ?)")) {
            pstmt.setInt(1, obj.getPersonId());
            pstmt.setString(2, obj.getAdminLevel());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteAdmin(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Admin WHERE person_id = ? ORDER BY person_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateAdmin(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Admin SET is_active = FALSE WHERE person_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateAdmin(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Admin SET is_active = TRUE WHERE person_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateAdmin(Admin obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Admin SET is_active = ?, admin_level = ? WHERE person_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getAdminLevel());
            pstmt.setInt(3, obj.getPersonId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Admin getAdminById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Admin WHERE person_id = ? ORDER BY person_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Admin obj = null;
            if (rs.next()) obj = mapAdmin(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Admin> getAllAdmin() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Admin ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Admin> list = new ArrayList<>();
            while (rs.next()) list.add(mapAdmin(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Admin> getAllActiveAdmin() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Admin WHERE is_active = TRUE ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Admin> list = new ArrayList<>();
            while (rs.next()) list.add(mapAdmin(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Admin> getAllInactiveAdmin() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Admin WHERE is_active = FALSE ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Admin> list = new ArrayList<>();
            while (rs.next()) list.add(mapAdmin(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Admin mapAdmin(ResultSet rs) throws SQLException {
        Admin obj = new Admin();
        obj.setPersonId(rs.getInt("person_id"));
        obj.setAdminLevel(rs.getString("admin_level"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
