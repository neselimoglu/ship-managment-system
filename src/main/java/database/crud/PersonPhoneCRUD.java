package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.PersonPhone;

public class PersonPhoneCRUD {

    public static void addPersonPhone(PersonPhone obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Person_Phone (person_id, phone_number, line_type) VALUES (?, ?, ?)")) {
            pstmt.setInt(1, obj.getPersonId());
            pstmt.setString(2, obj.getPhoneNumber());
            pstmt.setString(3, obj.getLineType());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deletePersonPhone(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Person_Phone WHERE person_phone_id = ? ORDER BY person_phone_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivatePersonPhone(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Person_Phone SET is_active = FALSE WHERE person_phone_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activatePersonPhone(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Person_Phone SET is_active = TRUE WHERE person_phone_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updatePersonPhone(PersonPhone obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Person_Phone SET is_active = ?, person_id = ?, phone_number = ?, line_type = ? WHERE person_phone_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getPersonId());
            pstmt.setString(3, obj.getPhoneNumber());
            pstmt.setString(4, obj.getLineType());
            pstmt.setInt(5, obj.getPersonPhoneId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static PersonPhone getPersonPhoneById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person_Phone WHERE person_phone_id = ? ORDER BY person_phone_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            PersonPhone obj = null;
            if (rs.next()) obj = mapPersonPhone(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PersonPhone> getAllPersonPhone() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person_Phone ORDER BY person_phone_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PersonPhone> list = new ArrayList<>();
            while (rs.next()) list.add(mapPersonPhone(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PersonPhone> getAllActivePersonPhone() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person_Phone WHERE is_active = TRUE ORDER BY person_phone_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PersonPhone> list = new ArrayList<>();
            while (rs.next()) list.add(mapPersonPhone(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PersonPhone> getAllInactivePersonPhone() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person_Phone WHERE is_active = FALSE ORDER BY person_phone_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PersonPhone> list = new ArrayList<>();
            while (rs.next()) list.add(mapPersonPhone(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static PersonPhone mapPersonPhone(ResultSet rs) throws SQLException {
        PersonPhone obj = new PersonPhone();
        obj.setPersonPhoneId(rs.getInt("person_phone_id"));
        obj.setPersonId(rs.getInt("person_id"));
        obj.setPhoneNumber(rs.getString("phone_number"));
        obj.setLineType(rs.getString("line_type"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
