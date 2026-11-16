package functions;

import classes.ShipMaintenance;
import database.crud.ShipMaintenanceCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ShipMaintenanceFunctions {
    public ShipMaintenanceFunctions() {}

    public void addShipMaintenance(ShipMaintenance obj) {
        try {
            ShipMaintenanceCRUD.addShipMaintenance(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteShipMaintenance(int id) {
        try {
            ShipMaintenanceCRUD.deleteShipMaintenance(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateShipMaintenance(int id) {
        try {
            ShipMaintenanceCRUD.unactivateShipMaintenance(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateShipMaintenance(int id) {
        try {
            ShipMaintenanceCRUD.activateShipMaintenance(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateShipMaintenance(ShipMaintenance obj) {
        try {
            ShipMaintenanceCRUD.updateShipMaintenance(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ShipMaintenance getShipMaintenanceById(int id) {
        try {
            return ShipMaintenanceCRUD.getShipMaintenanceById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<ShipMaintenance> getAllShipMaintenance() {
        try {
            return ShipMaintenanceCRUD.getAllShipMaintenance();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<ShipMaintenance> getAllActiveShipMaintenance() {
        try {
            return ShipMaintenanceCRUD.getAllActiveShipMaintenance();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<ShipMaintenance> getAllInactiveShipMaintenance() {
        try {
            return ShipMaintenanceCRUD.getAllInactiveShipMaintenance();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}