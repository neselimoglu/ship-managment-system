package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Employee;

public class EmployeeCRUD {

    public static void addEmployee(Employee obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Employee (person_id, role_id, hire_date, salary) VALUES (?, ?, ?, ?)")) {
            pstmt.setInt(1, obj.getPersonId());
            pstmt.setInt(2, obj.getRoleId());
            pstmt.setDate(3, obj.getHireDate());
            pstmt.setBigDecimal(4, obj.getSalary());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteEmployee(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Employee WHERE person_id = ? ORDER BY person_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateEmployee(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Employee SET is_active = FALSE WHERE person_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateEmployee(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Employee SET is_active = TRUE WHERE person_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateEmployee(Employee obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Employee SET is_active = ?, role_id = ?, hire_date = ?, salary = ? WHERE person_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getRoleId());
            pstmt.setDate(3, obj.getHireDate());
            pstmt.setBigDecimal(4, obj.getSalary());
            pstmt.setInt(5, obj.getPersonId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Employee getEmployeeById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee WHERE person_id = ? ORDER BY person_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Employee obj = null;
            if (rs.next()) obj = mapEmployee(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Employee> getAllEmployee() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Employee> list = new ArrayList<>();
            while (rs.next()) list.add(mapEmployee(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Employee> getAllActiveEmployee() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee WHERE is_active = TRUE ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Employee> list = new ArrayList<>();
            while (rs.next()) list.add(mapEmployee(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Employee> getAllInactiveEmployee() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Employee WHERE is_active = FALSE ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Employee> list = new ArrayList<>();
            while (rs.next()) list.add(mapEmployee(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Employee mapEmployee(ResultSet rs) throws SQLException {
        Employee obj = new Employee();
        obj.setPersonId(rs.getInt("person_id"));
        obj.setRoleId(rs.getInt("role_id"));
        obj.setHireDate(rs.getDate("hire_date"));
        obj.setSalary(rs.getBigDecimal("salary"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
