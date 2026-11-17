package functions;

import classes.Admin;
import database.crud.AdminCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminFunctions {
    public AdminFunctions() {}

    public void addAdmin(Admin obj) {
        try {
            AdminCRUD.addAdmin(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAdmin(int id) {
        try {
            AdminCRUD.deleteAdmin(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateAdmin(int id) {
        try {
            AdminCRUD.unactivateAdmin(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateAdmin(int id) {
        try {
            AdminCRUD.activateAdmin(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateAdmin(Admin obj) {
        try {
            AdminCRUD.updateAdmin(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Admin getAdminById(int id) {
        try {
            return AdminCRUD.getAdminById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Admin> getAllAdmin() {
        try {
            return AdminCRUD.getAllAdmin();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Admin> getAllActiveAdmin() {
        try {
            return AdminCRUD.getAllActiveAdmin();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Admin> getAllInactiveAdmin() {
        try {
            return AdminCRUD.getAllInactiveAdmin();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    // TODO: Add specific business logic and prediction functions below
}
