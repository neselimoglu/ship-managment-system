package functions;

import classes.ShipModel;
import database.crud.ShipModelCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ShipModelFunctions {
    public ShipModelFunctions() {}

    public void addShipModel(ShipModel obj) throws SQLException {
        ShipModelCRUD.addShipModel(obj);
    }

    public void deleteShipModel(int id) throws SQLException {
        ShipModelCRUD.deleteShipModel(id);
    }

    public void unactivateShipModel(int id) throws SQLException {
        ShipModelCRUD.unactivateShipModel(id);
    }

    public void activateShipModel(int id) throws SQLException {
        ShipModelCRUD.activateShipModel(id);
    }

    public void updateShipModel(ShipModel obj) throws SQLException {
        ShipModelCRUD.updateShipModel(obj);
    }

    public ShipModel getShipModelById(int id) throws SQLException {
        return ShipModelCRUD.getShipModelById(id);
    }

    public List<ShipModel> getAllShipModel() throws SQLException {
        return ShipModelCRUD.getAllShipModel();
    }

    public List<ShipModel> getAllActiveShipModel() throws SQLException {
        return ShipModelCRUD.getAllActiveShipModel();
    }

    public List<ShipModel> getAllInactiveShipModel() throws SQLException {
        return ShipModelCRUD.getAllInactiveShipModel();
    }
}