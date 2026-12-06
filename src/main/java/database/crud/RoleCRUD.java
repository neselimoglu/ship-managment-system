package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Role;

public class RoleCRUD {

    public static void addRole(Role obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Role (role_name, department) VALUES (?, ?)")) {
            pstmt.setString(1, obj.getRoleName());
            pstmt.setString(2, obj.getDepartment());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteRole(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Role WHERE role_id = ? ORDER BY role_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateRole(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Role SET is_active = FALSE WHERE role_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateRole(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Role SET is_active = TRUE WHERE role_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateRole(Role obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Role SET is_active = ?, role_name = ?, department = ? WHERE role_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getRoleName());
            pstmt.setString(3, obj.getDepartment());
            pstmt.setInt(4, obj.getRoleId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Role getRoleById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Role WHERE role_id = ? ORDER BY role_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Role obj = null;
            if (rs.next()) obj = mapRole(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Role> getAllRole() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Role ORDER BY role_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Role> list = new ArrayList<>();
            while (rs.next()) list.add(mapRole(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Role> getAllActiveRole() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Role WHERE is_active = TRUE ORDER BY role_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Role> list = new ArrayList<>();
            while (rs.next()) list.add(mapRole(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Role> getAllInactiveRole() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Role WHERE is_active = FALSE ORDER BY role_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Role> list = new ArrayList<>();
            while (rs.next()) list.add(mapRole(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Role mapRole(ResultSet rs) throws SQLException {
        Role obj = new Role();
        obj.setRoleId(rs.getInt("role_id"));
        obj.setRoleName(rs.getString("role_name"));
        obj.setDepartment(rs.getString("department"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
