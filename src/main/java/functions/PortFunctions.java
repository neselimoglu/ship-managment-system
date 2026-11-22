package functions;

import classes.Port;
import database.crud.PortCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PortFunctions {
    public PortFunctions() {}

    public void addPort(Port obj) throws SQLException {
        PortCRUD.addPort(obj);
    }

    public void deletePort(int id) throws SQLException {
        PortCRUD.deletePort(id);
    }

    public void unactivatePort(int id) throws SQLException {
        PortCRUD.unactivatePort(id);
    }

    public void activatePort(int id) throws SQLException {
        PortCRUD.activatePort(id);
    }

    public void updatePort(Port obj) throws SQLException {
        PortCRUD.updatePort(obj);
    }

    public Port getPortById(int id) throws SQLException {
        return PortCRUD.getPortById(id);
    }

    public List<Port> getAllPort() throws SQLException {
        return PortCRUD.getAllPort();
    }

    public List<Port> getAllActivePort() throws SQLException {
        return PortCRUD.getAllActivePort();
    }

    public List<Port> getAllInactivePort() throws SQLException {
        return PortCRUD.getAllInactivePort();
    }
}