package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Passenger;

public class PassengerCRUD {

    public static void addPassenger(Passenger obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Passenger (passenger_type_id, nationality_id, national_id, passport_number, first_name, last_name, gender, birth_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
        pstmt.setInt(1, obj.getPassengerTypeId());
        pstmt.setInt(2, obj.getNationalityId());
        pstmt.setString(3, obj.getNationalId());
        pstmt.setString(4, obj.getPassportNumber());
        pstmt.setString(5, obj.getFirstName());
        pstmt.setString(6, obj.getLastName());
        pstmt.setString(7, obj.getGender());
        pstmt.setDate(8, obj.getBirthDate() != null ? java.sql.Date.valueOf(obj.getBirthDate()) : null);
        pstmt.executeUpdate(); 
        pstmt.close(); 
        conn.close();
    }

    public static void deletePassenger(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Passenger WHERE passenger_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); 
        pstmt.close(); 
        conn.close();
    }

    public static void updatePassenger(Passenger obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Passenger SET passenger_type_id = ?, nationality_id = ?, national_id = ?, passport_number = ?, first_name = ?, last_name = ?, gender = ?, birth_date = ? WHERE passenger_id = ?");
        pstmt.setInt(1, obj.getPassengerTypeId());
        pstmt.setInt(2, obj.getNationalityId());
        pstmt.setString(3, obj.getNationalId());
        pstmt.setString(4, obj.getPassportNumber());
        pstmt.setString(5, obj.getFirstName());
        pstmt.setString(6, obj.getLastName());
        pstmt.setString(7, obj.getGender());
        pstmt.setDate(8, obj.getBirthDate() != null ? java.sql.Date.valueOf(obj.getBirthDate()) : null);
        pstmt.setInt(9, obj.getPassengerId());
        pstmt.executeUpdate(); 
        pstmt.close(); 
        conn.close();
    }

    public static Passenger getPassengerById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger WHERE passenger_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        Passenger obj = null;
        if (rs.next()) obj = mapPassenger(rs);
        rs.close(); 
        pstmt.close(); 
        conn.close();
        return obj;
    }

    public static List<Passenger> getAllPassenger() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger");
        ResultSet rs = pstmt.executeQuery();
        List<Passenger> list = new ArrayList<>();
        while (rs.next()) list.add(mapPassenger(rs));
        rs.close(); 
        pstmt.close(); 
        conn.close();
        return list;
    }

    private static Passenger mapPassenger(ResultSet rs) throws SQLException {
        Passenger obj = new Passenger();
        obj.setPassengerId(rs.getInt("passenger_id"));
        obj.setPassengerTypeId(rs.getInt("passenger_type_id"));
        obj.setNationalityId(rs.getInt("nationality_id"));
        obj.setNationalId(rs.getString("national_id"));
        obj.setPassportNumber(rs.getString("passport_number"));
        obj.setFirstName(rs.getString("first_name"));
        obj.setLastName(rs.getString("last_name"));
        obj.setGender(rs.getString("gender"));
        java.sql.Date birthDate = rs.getDate("birth_date");
        obj.setBirthDate(birthDate != null ? birthDate.toLocalDate() : null);
        return obj;
    }
}