package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.PersonAddress;


public class PersonAddressCRUD {

    public static void addPersonAddress(PersonAddress obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Person_Address (person_id, country_id, full_address, postal_code) VALUES (?, ?, ?, ?)")) {
            pstmt.setInt(1, obj.getPersonId());
            pstmt.setInt(2, obj.getCountryId());
            pstmt.setString(3, obj.getFullAddress());
            pstmt.setString(4, obj.getPostalCode());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deletePersonAddress(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Person_Address WHERE person_address_id = ? ORDER BY person_address_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivatePersonAddress(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Person_Address SET is_active = FALSE WHERE person_address_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activatePersonAddress(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Person_Address SET is_active = TRUE WHERE person_address_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updatePersonAddress(PersonAddress obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Person_Address SET is_active = ?, person_id = ?, country_id = ?, full_address = ?, postal_code = ? WHERE person_address_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getPersonId());
            pstmt.setInt(3, obj.getCountryId());
            pstmt.setString(4, obj.getFullAddress());
            pstmt.setString(5, obj.getPostalCode());
            pstmt.setInt(6, obj.getPersonAddressId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static PersonAddress getPersonAddressById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person_Address WHERE person_address_id = ? ORDER BY person_address_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            PersonAddress obj = null;
            if (rs.next()) obj = mapPersonAddress(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PersonAddress> getAllPersonAddress() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person_Address ORDER BY person_address_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PersonAddress> list = new ArrayList<>();
            while (rs.next()) list.add(mapPersonAddress(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PersonAddress> getAllActivePersonAddress() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person_Address WHERE is_active = TRUE ORDER BY person_address_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PersonAddress> list = new ArrayList<>();
            while (rs.next()) list.add(mapPersonAddress(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<PersonAddress> getAllInactivePersonAddress() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person_Address WHERE is_active = FALSE ORDER BY person_address_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<PersonAddress> list = new ArrayList<>();
            while (rs.next()) list.add(mapPersonAddress(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static PersonAddress mapPersonAddress(ResultSet rs) throws SQLException {
        PersonAddress obj = new PersonAddress();
        obj.setPersonAddressId(rs.getInt("person_address_id"));
        obj.setPersonId(rs.getInt("person_id"));
        obj.setCountryId(rs.getInt("country_id"));
        obj.setFullAddress(rs.getString("full_address"));
        obj.setPostalCode(rs.getString("postal_code"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
