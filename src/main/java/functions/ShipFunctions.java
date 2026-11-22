package functions;

import classes.Ship;
import database.crud.ShipCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ShipFunctions {
    public ShipFunctions() {}

    public void addShip(Ship obj) throws SQLException {
        ShipCRUD.addShip(obj);
    }

    public void deleteShip(int id) throws SQLException {
        ShipCRUD.deleteShip(id);
    }

    public void unactivateShip(int id) throws SQLException {
        ShipCRUD.unactivateShip(id);
    }

    public void activateShip(int id) throws SQLException {
        ShipCRUD.activateShip(id);
    }

    public void updateShip(Ship obj) throws SQLException {
        ShipCRUD.updateShip(obj);
    }

    public Ship getShipById(int id) throws SQLException {
        return ShipCRUD.getShipById(id);
    }

    public List<Ship> getAllShip() throws SQLException {
        return ShipCRUD.getAllShip();
    }

    public List<Ship> getAllActiveShip() throws SQLException {
        return ShipCRUD.getAllActiveShip();
    }

    public List<Ship> getAllInactiveShip() throws SQLException {
        return ShipCRUD.getAllInactiveShip();
    }

    // Geminin aktif olup olmadigini ve yeni sefere takvim olarak atanip atanamayacagini kontrol eder.
    public boolean isShipAvailableForVoyage(int shipId, java.time.LocalDateTime departureTime,
            java.time.LocalDateTime arrivalTime, int excludeVoyageId) throws SQLException {
        return database.selectAllMethodsCRUD.isShipAvailableForVoyage(shipId, departureTime, arrivalTime, excludeVoyageId);
    }
}