package functions;

import classes.Port;
import database.crud.PortCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PortFunctions {
    public PortFunctions() {}

    public void addPort(Port obj) {
        try {
            PortCRUD.addPort(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePort(int id) {
        try {
            PortCRUD.deletePort(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivatePort(int id) {
        try {
            PortCRUD.unactivatePort(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activatePort(int id) {
        try {
            PortCRUD.activatePort(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePort(Port obj) {
        try {
            PortCRUD.updatePort(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Port getPortById(int id) {
        try {
            return PortCRUD.getPortById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Port> getAllPort() {
        try {
            return PortCRUD.getAllPort();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Port> getAllActivePort() {
        try {
            return PortCRUD.getAllActivePort();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Port> getAllInactivePort() {
        try {
            return PortCRUD.getAllInactivePort();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}