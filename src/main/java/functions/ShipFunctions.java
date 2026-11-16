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

    public void unactivateShip(int id) {
        try {
            ShipCRUD.unactivateShip(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateShip(int id) {
        try {
            ShipCRUD.activateShip(id);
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

    public List<Ship> getAllActiveShip() {
        try {
            return ShipCRUD.getAllActiveShip();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Ship> getAllInactiveShip() {
        try {
            return ShipCRUD.getAllInactiveShip();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    // Geminin aktif, arizasiz ve yeni bir sefere atanmaya uygun olup olmadigini kontrol eder.
    public boolean isShipAvailableForVoyage(Ship ship) {
        if (ship == null) {
            System.out.println("Error: Ship data is missing.");
            return false;
        }
        if (!ship.getIsActive()) {
            System.out.println("Warning: Ship is inactive or under maintenance. Cannot assign.");
            return false;
        }
        System.out.println("Success: Ship is active and ready.");
        return true;
    }
}