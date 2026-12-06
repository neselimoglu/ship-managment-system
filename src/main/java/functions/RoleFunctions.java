package functions;

import classes.Role;
import database.crud.RoleCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RoleFunctions {
    public RoleFunctions() {}

    public void addRole(Role obj) throws SQLException {
        RoleCRUD.addRole(obj);
    }

    public void deleteRole(int id) throws SQLException {
        RoleCRUD.deleteRole(id);
    }

    public void unactivateRole(int id) throws SQLException {
        RoleCRUD.unactivateRole(id);
    }

    public void activateRole(int id) throws SQLException {
        RoleCRUD.activateRole(id);
    }

    public void updateRole(Role obj) throws SQLException {
        RoleCRUD.updateRole(obj);
    }

    public Role getRoleById(int id) throws SQLException {
        return RoleCRUD.getRoleById(id);
    }

    public List<Role> getAllRole() throws SQLException {
        return RoleCRUD.getAllRole();
    }

    public List<Role> getAllActiveRole() throws SQLException {
        return RoleCRUD.getAllActiveRole();
    }

    public List<Role> getAllInactiveRole() throws SQLException {
        return RoleCRUD.getAllInactiveRole();
    }
}