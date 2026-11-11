package functions;

import classes.EmployeeAddress;
import database.crud.EmployeeAddressCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeAddressFunctions {
    public EmployeeAddressFunctions() {}

    public void addEmployeeAddress(EmployeeAddress obj) {
        try {
            EmployeeAddressCRUD.addEmployeeAddress(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployeeAddress(int id) {
        try {
            EmployeeAddressCRUD.deleteEmployeeAddress(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateEmployeeAddress(EmployeeAddress obj) {
        try {
            EmployeeAddressCRUD.updateEmployeeAddress(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public EmployeeAddress getEmployeeAddressById(int id) {
        try {
            return EmployeeAddressCRUD.getEmployeeAddressById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<EmployeeAddress> getAllEmployeeAddress() {
        try {
            return EmployeeAddressCRUD.getAllEmployeeAddress();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}