package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.EmployeePhone;

public class EmployeePhoneCRUD {

    public static void addEmployeePhone(EmployeePhone obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Employee_Phone (employee_id, phone_number, line_type) VALUES (?, ?, ?)");
        pstmt.setInt(1, obj.getEmployeeId());
        pstmt.setString(2, obj.getPhoneNumber());
        pstmt.setString(3, obj.getLineType());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void deleteEmployeePhone(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Employee_Phone WHERE employee_phone_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void updateEmployeePhone(EmployeePhone obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Employee_Phone SET employee_id = ?, phone_number = ?, line_type = ? WHERE employee_phone_id = ?");
        pstmt.setInt(1, obj.getEmployeeId());
        pstmt.setString(2, obj.getPhoneNumber());
        pstmt.setString(3, obj.getLineType());
        pstmt.setInt(4, obj.getEmployeePhoneId());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static EmployeePhone getEmployeePhoneById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee_Phone WHERE employee_phone_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        EmployeePhone obj = null;
        if (rs.next()) obj = mapEmployeePhone(rs);
        rs.close(); pstmt.close(); conn.close();
        return obj;
    }

    public static List<EmployeePhone> getAllEmployeePhone() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee_Phone");
        ResultSet rs = pstmt.executeQuery();
        List<EmployeePhone> list = new ArrayList<>();
        while (rs.next()) list.add(mapEmployeePhone(rs));
        rs.close(); pstmt.close(); conn.close();
        return list;
    }

    private static EmployeePhone mapEmployeePhone(ResultSet rs) throws SQLException {
        EmployeePhone obj = new EmployeePhone();
        obj.setEmployeePhoneId(rs.getInt("employee_phone_id"));
        obj.setEmployeeId(rs.getInt("employee_id"));
        obj.setPhoneNumber(rs.getString("phone_number"));
        obj.setLineType(rs.getString("line_type"));
        return obj;
    }
}
