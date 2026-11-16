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

    public void unactivateEmployee(int id) {
        try {
            EmployeeCRUD.unactivateEmployee(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateEmployee(int id) {
        try {
            EmployeeCRUD.activateEmployee(id);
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

    public List<Employee> getAllActiveEmployee() {
        try {
            return EmployeeCRUD.getAllActiveEmployee();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Employee> getAllInactiveEmployee() {
        try {
            return EmployeeCRUD.getAllInactiveEmployee();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    // TODO: Add specific business logic and prediction functions below
}
