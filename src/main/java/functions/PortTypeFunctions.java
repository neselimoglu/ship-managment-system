package functions;

import classes.PortType;
import database.crud.PortTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PortTypeFunctions {
    public PortTypeFunctions() {}

    public void addPortType(PortType obj) {
        try {
            PortTypeCRUD.addPortType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePortType(int id) {
        try {
            PortTypeCRUD.deletePortType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivatePortType(int id) {
        try {
            PortTypeCRUD.unactivatePortType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activatePortType(int id) {
        try {
            PortTypeCRUD.activatePortType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePortType(PortType obj) {
        try {
            PortTypeCRUD.updatePortType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PortType getPortTypeById(int id) {
        try {
            return PortTypeCRUD.getPortTypeById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PortType> getAllPortType() {
        try {
            return PortTypeCRUD.getAllPortType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<PortType> getAllActivePortType() {
        try {
            return PortTypeCRUD.getAllActivePortType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<PortType> getAllInactivePortType() {
        try {
            return PortTypeCRUD.getAllInactivePortType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}