package functions;

import classes.Ship;
import database.crud.ShipCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ShipFunctions {
    public ShipFunctions() {}

    public void addShip(Ship obj) {
        try {
            ShipCRUD.addShip(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteShip(int id) {
        try {
            ShipCRUD.deleteShip(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateShip(Ship obj) {
        try {
            ShipCRUD.updateShip(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Ship getShipById(int id) {
        try {
            return ShipCRUD.getShipById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Ship> getAllShip() {
        try {
            return ShipCRUD.getAllShip();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}