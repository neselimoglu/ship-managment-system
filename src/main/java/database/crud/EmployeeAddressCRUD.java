package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.EmployeeAddress;

public class EmployeeAddressCRUD {

    public static void addEmployeeAddress(EmployeeAddress obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Employee_Address (employee_id, country_id, full_address, postal_code) VALUES (?, ?, ?, ?)");
        pstmt.setInt(1, obj.getEmployeeId());
        pstmt.setInt(2, obj.getCountryId());
        pstmt.setString(3, obj.getFullAddress());
        pstmt.setString(4, obj.getPostalCode());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void deleteEmployeeAddress(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Employee_Address WHERE employee_address_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void updateEmployeeAddress(EmployeeAddress obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Employee_Address SET employee_id = ?, country_id = ?, full_address = ?, postal_code = ? WHERE employee_address_id = ?");
        pstmt.setInt(1, obj.getEmployeeId());
        pstmt.setInt(2, obj.getCountryId());
        pstmt.setString(3, obj.getFullAddress());
        pstmt.setString(4, obj.getPostalCode());
        pstmt.setInt(5, obj.getEmployeeAddressId());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static EmployeeAddress getEmployeeAddressById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee_Address WHERE employee_address_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        EmployeeAddress obj = null;
        if (rs.next()) obj = mapEmployeeAddress(rs);
        rs.close(); pstmt.close(); conn.close();
        return obj;
    }

    public static List<EmployeeAddress> getAllEmployeeAddress() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee_Address");
        ResultSet rs = pstmt.executeQuery();
        List<EmployeeAddress> list = new ArrayList<>();
        while (rs.next()) list.add(mapEmployeeAddress(rs));
        rs.close(); pstmt.close(); conn.close();
        return list;
    }

    private static EmployeeAddress mapEmployeeAddress(ResultSet rs) throws SQLException {
        EmployeeAddress obj = new EmployeeAddress();
        obj.setEmployeeAddressId(rs.getInt("employee_address_id"));
        obj.setEmployeeId(rs.getInt("employee_id"));
        obj.setCountryId(rs.getInt("country_id"));
        obj.setFullAddress(rs.getString("full_address"));
        obj.setPostalCode(rs.getString("postal_code"));
        return obj;
    }
}
