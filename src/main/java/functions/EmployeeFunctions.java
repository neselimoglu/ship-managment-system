package functions;

import classes.Employee;
import database.crud.EmployeeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeFunctions {
    public EmployeeFunctions() {}

    public void addEmployee(Employee obj) {
        try {
            EmployeeCRUD.addEmployee(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee(int id) {
        try {
            EmployeeCRUD.deleteEmployee(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateEmployee(Employee obj) {
        try {
            EmployeeCRUD.updateEmployee(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Employee getEmployeeById(int id) {
        try {
            return EmployeeCRUD.getEmployeeById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Employee> getAllEmployee() {
        try {
            return EmployeeCRUD.getAllEmployee();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    // Calisanin gerceklestirilmek istenen islem icin dogru yetkiye (role) sahip olup olmadigini kontrol eder.
    public boolean hasAuthority(Employee employee, int expectedRoleId) {
        if (employee == null) {
            System.out.println("Error: Employee data is missing for authorization.");
            return false;
        }
        if (employee.getRoleId() != expectedRoleId) {
            System.out.println("Error: Employee does not have the required authority.");
            return false;
        }
        System.out.println("Success: Employee is authorized.");
        return true;
    }
}