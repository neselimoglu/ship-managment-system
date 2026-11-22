package functions;

import classes.Admin;
import database.crud.AdminCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminFunctions {
    public AdminFunctions() {}

    public void addAdmin(Admin obj) throws SQLException {
        AdminCRUD.addAdmin(obj);
    }

    public void deleteAdmin(int id) throws SQLException {
        AdminCRUD.deleteAdmin(id);
    }

    public void unactivateAdmin(int id) throws SQLException {
        AdminCRUD.unactivateAdmin(id);
    }

    public void activateAdmin(int id) throws SQLException {
        AdminCRUD.activateAdmin(id);
    }

    public void updateAdmin(Admin obj) throws SQLException {
        AdminCRUD.updateAdmin(obj);
    }

    public Admin getAdminById(int id) throws SQLException {
        return AdminCRUD.getAdminById(id);
    }

    public List<Admin> getAllAdmin() throws SQLException {
        return AdminCRUD.getAllAdmin();
    }

    public List<Admin> getAllActiveAdmin() throws SQLException {
        return AdminCRUD.getAllActiveAdmin();
    }

    public List<Admin> getAllInactiveAdmin() throws SQLException {
        return AdminCRUD.getAllInactiveAdmin();
    }
    
    // TODO: Add specific business logic and prediction functions below
}
