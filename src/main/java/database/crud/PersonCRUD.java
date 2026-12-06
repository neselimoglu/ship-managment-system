package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Person;

public class PersonCRUD {

    public static int addPerson(Person obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Person (nationality_id, national_id, passport_number, first_name, last_name, gender, birth_date, email, password) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)", Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, obj.getNationalityId());
            pstmt.setString(2, obj.getNationalId());
            pstmt.setString(3, obj.getPassportNumber());
            pstmt.setString(4, obj.getFirstName());
            pstmt.setString(5, obj.getLastName());
            pstmt.setString(6, obj.getGender());
            pstmt.setDate(7, obj.getBirthDate());
            pstmt.setString(8, obj.getEmail());
            pstmt.setString(9, obj.getPassword());
            pstmt.executeUpdate();
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
            int newId = keys.next() ? keys.getInt(1) : -1;
            return newId;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deletePerson(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Person WHERE person_id = ? ORDER BY person_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }
    
    public static void unactivatePerson(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Person SET is_active = FALSE WHERE person_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activatePerson(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Person SET is_active = TRUE WHERE person_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updatePerson(Person obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Person SET is_active = ?, nationality_id = ?, national_id = ?, passport_number = ?, first_name = ?, last_name = ?, gender = ?, birth_date = ?, email = ?, password = ? WHERE person_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getNationalityId());
            pstmt.setString(3, obj.getNationalId());
            pstmt.setString(4, obj.getPassportNumber());
            pstmt.setString(5, obj.getFirstName());
            pstmt.setString(6, obj.getLastName());
            pstmt.setString(7, obj.getGender());
            pstmt.setDate(8, obj.getBirthDate());
            pstmt.setString(9, obj.getEmail());
            pstmt.setString(10, obj.getPassword());
            pstmt.setInt(11, obj.getPersonId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Person getPersonById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person WHERE person_id = ? ORDER BY person_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Person obj = null;
            if (rs.next()) obj = mapPerson(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Person getPersonByEmail(String email) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person WHERE email = ? ORDER BY person_id")) {
            pstmt.setString(1, email);
            try (ResultSet rs = pstmt.executeQuery()) {
            Person obj = null;
            if (rs.next()) obj = mapPerson(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Person> getAllPerson() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Person> list = new ArrayList<>();
            while (rs.next()) list.add(mapPerson(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Person> getAllActivePerson() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person WHERE is_active = TRUE ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Person> list = new ArrayList<>();
            while (rs.next()) list.add(mapPerson(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Person> getAllInactivePerson() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Person WHERE is_active = FALSE ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Person> list = new ArrayList<>();
            while (rs.next()) list.add(mapPerson(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Person mapPerson(ResultSet rs) throws SQLException {
        Person obj = new Person();
        obj.setPersonId(rs.getInt("person_id"));
        obj.setNationalityId(rs.getInt("nationality_id"));
        obj.setNationalId(rs.getString("national_id"));
        obj.setPassportNumber(rs.getString("passport_number"));
        obj.setFirstName(rs.getString("first_name"));
        obj.setLastName(rs.getString("last_name"));
        obj.setGender(rs.getString("gender"));
        obj.setBirthDate(rs.getDate("birth_date"));
        obj.setEmail(rs.getString("email"));
        obj.setPassword(rs.getString("password"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
