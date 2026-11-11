package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.PassengerPhone;

public class PassengerPhoneCRUD {

    public static void addPassengerPhone(PassengerPhone obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Passenger_Phone (passenger_id, phone_number, line_type) VALUES (?, ?, ?)");
        pstmt.setInt(1, obj.getPassengerId());
        pstmt.setString(2, obj.getPhoneNumber());
        pstmt.setString(3, obj.getLineType());
        pstmt.executeUpdate(); 
        pstmt.close(); 
        conn.close();
    }

    public static void deletePassengerPhone(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Passenger_Phone WHERE passenger_phone_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); 
        pstmt.close(); 
        conn.close();
    }

    public static void updatePassengerPhone(PassengerPhone obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Passenger_Phone SET passenger_id = ?, phone_number = ?, line_type = ? WHERE passenger_phone_id = ?");
        pstmt.setInt(1, obj.getPassengerId());
        pstmt.setString(2, obj.getPhoneNumber());
        pstmt.setString(3, obj.getLineType());
        pstmt.setInt(4, obj.getPassengerPhoneId());
        pstmt.executeUpdate(); 
        pstmt.close(); 
        conn.close();
    }

    public static PassengerPhone getPassengerPhoneById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger_Phone WHERE passenger_phone_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        PassengerPhone obj = null;
        if (rs.next()) obj = mapPassengerPhone(rs);
        rs.close(); 
        pstmt.close(); 
        conn.close();
        return obj;
    }

    public static List<PassengerPhone> getAllPassengerPhone() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger_Phone");
        ResultSet rs = pstmt.executeQuery();
        List<PassengerPhone> list = new ArrayList<>();
        while (rs.next()) list.add(mapPassengerPhone(rs));
        rs.close(); 
        pstmt.close(); 
        conn.close();
        return list;
    }

    private static PassengerPhone mapPassengerPhone(ResultSet rs) throws SQLException {
        PassengerPhone obj = new PassengerPhone();
        obj.setPassengerPhoneId(rs.getInt("passenger_phone_id"));
        obj.setPassengerId(rs.getInt("passenger_id"));
        obj.setPhoneNumber(rs.getString("phone_number"));
        obj.setLineType(rs.getString("line_type"));
        return obj;
    }
}