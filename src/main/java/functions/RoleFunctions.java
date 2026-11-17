package functions;

import classes.Role;
import database.crud.RoleCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoleFunctions {
    public RoleFunctions() {}

    public void addRole(Role obj) {
        try {
            RoleCRUD.addRole(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteRole(int id) {
        try {
            RoleCRUD.deleteRole(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateRole(int id) {
        try {
            RoleCRUD.unactivateRole(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateRole(int id) {
        try {
            RoleCRUD.activateRole(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateRole(Role obj) {
        try {
            RoleCRUD.updateRole(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Role getRoleById(int id) {
        try {
            return RoleCRUD.getRoleById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Role> getAllRole() {
        try {
            return RoleCRUD.getAllRole();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Role> getAllActiveRole() {
        try {
            return RoleCRUD.getAllActiveRole();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Role> getAllInactiveRole() {
        try {
            return RoleCRUD.getAllInactiveRole();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}