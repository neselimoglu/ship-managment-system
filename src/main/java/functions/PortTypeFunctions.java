package functions;

import classes.PortType;
import database.crud.PortTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PortTypeFunctions {
    public PortTypeFunctions() {}

    public void addPortType(PortType obj) throws SQLException {
        PortTypeCRUD.addPortType(obj);
    }

    public void deletePortType(int id) throws SQLException {
        PortTypeCRUD.deletePortType(id);
    }

    public void unactivatePortType(int id) throws SQLException {
        PortTypeCRUD.unactivatePortType(id);
    }

    public void activatePortType(int id) throws SQLException {
        PortTypeCRUD.activatePortType(id);
    }

    public void updatePortType(PortType obj) throws SQLException {
        PortTypeCRUD.updatePortType(obj);
    }

    public PortType getPortTypeById(int id) throws SQLException {
        return PortTypeCRUD.getPortTypeById(id);
    }

    public List<PortType> getAllPortType() throws SQLException {
        return PortTypeCRUD.getAllPortType();
    }

    public List<PortType> getAllActivePortType() throws SQLException {
        return PortTypeCRUD.getAllActivePortType();
    }

    public List<PortType> getAllInactivePortType() throws SQLException {
        return PortTypeCRUD.getAllInactivePortType();
    }
}