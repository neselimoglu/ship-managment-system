package functions;

import classes.EmployeePhone;
import database.crud.EmployeePhoneCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeePhoneFunctions {
    public EmployeePhoneFunctions() {}

    public void addEmployeePhone(EmployeePhone obj) {
        try {
            EmployeePhoneCRUD.addEmployeePhone(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployeePhone(int id) {
        try {
            EmployeePhoneCRUD.deleteEmployeePhone(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateEmployeePhone(EmployeePhone obj) {
        try {
            EmployeePhoneCRUD.updateEmployeePhone(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public EmployeePhone getEmployeePhoneById(int id) {
        try {
            return EmployeePhoneCRUD.getEmployeePhoneById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<EmployeePhone> getAllEmployeePhone() {
        try {
            return EmployeePhoneCRUD.getAllEmployeePhone();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}