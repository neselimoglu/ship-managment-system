package functions;

import classes.ShipModel;
import database.crud.ShipModelCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ShipModelFunctions {
    public ShipModelFunctions() {}

    public void addShipModel(ShipModel obj) {
        try {
            ShipModelCRUD.addShipModel(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteShipModel(int id) {
        try {
            ShipModelCRUD.deleteShipModel(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateShipModel(int id) {
        try {
            ShipModelCRUD.unactivateShipModel(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateShipModel(int id) {
        try {
            ShipModelCRUD.activateShipModel(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateShipModel(ShipModel obj) {
        try {
            ShipModelCRUD.updateShipModel(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public ShipModel getShipModelById(int id) {
        try {
            return ShipModelCRUD.getShipModelById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<ShipModel> getAllShipModel() {
        try {
            return ShipModelCRUD.getAllShipModel();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<ShipModel> getAllActiveShipModel() {
        try {
            return ShipModelCRUD.getAllActiveShipModel();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<ShipModel> getAllInactiveShipModel() {
        try {
            return ShipModelCRUD.getAllInactiveShipModel();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}