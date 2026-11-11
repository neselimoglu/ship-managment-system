package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Employee;

public class EmployeeCRUD {

    public static void addEmployee(Employee obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Employee (role_id, national_id, first_name, last_name, hire_date, salary) VALUES (?, ?, ?, ?, ?, ?)");
        pstmt.setInt(1, obj.getRoleId());
        pstmt.setString(2, obj.getNationalId());
        pstmt.setString(3, obj.getFirstName());
        pstmt.setString(4, obj.getLastName());
        pstmt.setDate(5, obj.getHireDate() != null ? java.sql.Date.valueOf(obj.getHireDate()) : null);
        pstmt.setBigDecimal(6, obj.getSalary());
        pstmt.executeUpdate(); 
        pstmt.close(); 
        conn.close();
    }

    public static void deleteEmployee(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Employee WHERE employee_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); 
        pstmt.close(); 
        conn.close();
    }

    public static void updateEmployee(Employee obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Employee SET role_id = ?, national_id = ?, first_name = ?, last_name = ?, hire_date = ?, salary = ? WHERE employee_id = ?");
        pstmt.setInt(1, obj.getRoleId());
        pstmt.setString(2, obj.getNationalId());
        pstmt.setString(3, obj.getFirstName());
        pstmt.setString(4, obj.getLastName());
        pstmt.setDate(5, obj.getHireDate() != null ? java.sql.Date.valueOf(obj.getHireDate()) : null);
        pstmt.setBigDecimal(6, obj.getSalary());
        pstmt.setInt(7, obj.getEmployeeId());
        pstmt.executeUpdate(); 
        pstmt.close(); 
        conn.close();
    }

    public static Employee getEmployeeById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee WHERE employee_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        Employee obj = null;
        if (rs.next()) obj = mapEmployee(rs);
        rs.close(); 
        pstmt.close(); 
        conn.close();
        return obj;
    }

    public static List<Employee> getAllEmployee() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee");
        ResultSet rs = pstmt.executeQuery();
        List<Employee> list = new ArrayList<>();
        while (rs.next()) list.add(mapEmployee(rs));
        rs.close(); 
        pstmt.close(); 
        conn.close();
        return list;
    }

    private static Employee mapEmployee(ResultSet rs) throws SQLException {
        Employee obj = new Employee();
        obj.setEmployeeId(rs.getInt("employee_id"));
        obj.setRoleId(rs.getInt("role_id"));
        obj.setNationalId(rs.getString("national_id"));
        obj.setFirstName(rs.getString("first_name"));
        obj.setLastName(rs.getString("last_name"));
        java.sql.Date hireDate = rs.getDate("hire_date");
        obj.setHireDate(hireDate != null ? hireDate.toLocalDate() : null);
        obj.setSalary(rs.getBigDecimal("salary"));
        return obj;
    }
}