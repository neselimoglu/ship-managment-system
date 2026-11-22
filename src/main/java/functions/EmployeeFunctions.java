package functions;

import classes.Employee;
import database.crud.EmployeeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeFunctions {
    public EmployeeFunctions() {}

    public void addEmployee(Employee obj) throws SQLException {
        EmployeeCRUD.addEmployee(obj);
    }

    public void deleteEmployee(int id) throws SQLException {
        EmployeeCRUD.deleteEmployee(id);
    }

    public void unactivateEmployee(int id) throws SQLException {
        EmployeeCRUD.unactivateEmployee(id);
    }

    public void activateEmployee(int id) throws SQLException {
        EmployeeCRUD.activateEmployee(id);
    }

    public void updateEmployee(Employee obj) throws SQLException {
        EmployeeCRUD.updateEmployee(obj);
    }

    public Employee getEmployeeById(int id) throws SQLException {
        return EmployeeCRUD.getEmployeeById(id);
    }

    public List<Employee> getAllEmployee() throws SQLException {
        return EmployeeCRUD.getAllEmployee();
    }

    public List<Employee> getAllActiveEmployee() throws SQLException {
        return EmployeeCRUD.getAllActiveEmployee();
    }

    public List<Employee> getAllInactiveEmployee() throws SQLException {
        return EmployeeCRUD.getAllInactiveEmployee();
    }
    
    // TODO: Add specific business logic and prediction functions below
}
