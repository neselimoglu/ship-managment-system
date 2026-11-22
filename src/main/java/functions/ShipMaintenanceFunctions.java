package functions;

import classes.ShipMaintenance;
import database.crud.ShipMaintenanceCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ShipMaintenanceFunctions {
    public ShipMaintenanceFunctions() {}

    public void addShipMaintenance(ShipMaintenance obj) throws SQLException {
        ShipMaintenanceCRUD.addShipMaintenance(obj);
    }

    public void deleteShipMaintenance(int id) throws SQLException {
        ShipMaintenanceCRUD.deleteShipMaintenance(id);
    }

    public void unactivateShipMaintenance(int id) throws SQLException {
        ShipMaintenanceCRUD.unactivateShipMaintenance(id);
    }

    public void activateShipMaintenance(int id) throws SQLException {
        ShipMaintenanceCRUD.activateShipMaintenance(id);
    }

    public void updateShipMaintenance(ShipMaintenance obj) throws SQLException {
        ShipMaintenanceCRUD.updateShipMaintenance(obj);
    }

    public ShipMaintenance getShipMaintenanceById(int id) throws SQLException {
        return ShipMaintenanceCRUD.getShipMaintenanceById(id);
    }

    public List<ShipMaintenance> getAllShipMaintenance() throws SQLException {
        return ShipMaintenanceCRUD.getAllShipMaintenance();
    }

    public List<ShipMaintenance> getAllActiveShipMaintenance() throws SQLException {
        return ShipMaintenanceCRUD.getAllActiveShipMaintenance();
    }

    public List<ShipMaintenance> getAllInactiveShipMaintenance() throws SQLException {
        return ShipMaintenanceCRUD.getAllInactiveShipMaintenance();
    }
}