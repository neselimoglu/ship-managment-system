package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.PassengerAddress;

public class PassengerAddressCRUD {

    public static void addPassengerAddress(PassengerAddress obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Passenger_Address (passenger_id, country_id, full_address, postal_code) VALUES (?, ?, ?, ?)");
        pstmt.setInt(1, obj.getPassengerId());
        pstmt.setInt(2, obj.getCountryId());
        pstmt.setString(3, obj.getFullAddress());
        pstmt.setString(4, obj.getPostalCode());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void deletePassengerAddress(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Passenger_Address WHERE passenger_address_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void updatePassengerAddress(PassengerAddress obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Passenger_Address SET passenger_id = ?, country_id = ?, full_address = ?, postal_code = ? WHERE passenger_address_id = ?");
        pstmt.setInt(1, obj.getPassengerId());
        pstmt.setInt(2, obj.getCountryId());
        pstmt.setString(3, obj.getFullAddress());
        pstmt.setString(4, obj.getPostalCode());
        pstmt.setInt(5, obj.getPassengerAddressId());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static PassengerAddress getPassengerAddressById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger_Address WHERE passenger_address_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        PassengerAddress obj = null;
        if (rs.next()) obj = mapPassengerAddress(rs);
        rs.close(); pstmt.close(); conn.close();
        return obj;
    }

    public static List<PassengerAddress> getAllPassengerAddress() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger_Address");
        ResultSet rs = pstmt.executeQuery();
        List<PassengerAddress> list = new ArrayList<>();
        while (rs.next()) list.add(mapPassengerAddress(rs));
        rs.close(); pstmt.close(); conn.close();
        return list;
    }

    private static PassengerAddress mapPassengerAddress(ResultSet rs) throws SQLException {
        PassengerAddress obj = new PassengerAddress();
        obj.setPassengerAddressId(rs.getInt("passenger_address_id"));
        obj.setPassengerId(rs.getInt("passenger_id"));
        obj.setCountryId(rs.getInt("country_id"));
        obj.setFullAddress(rs.getString("full_address"));
        obj.setPostalCode(rs.getString("postal_code"));
        return obj;
    }
}
