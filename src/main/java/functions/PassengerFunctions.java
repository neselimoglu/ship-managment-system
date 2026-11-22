package functions;

import classes.Passenger;
import database.crud.PassengerCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PassengerFunctions {
    public PassengerFunctions() {}

    public void addPassenger(Passenger obj) throws SQLException {
        PassengerCRUD.addPassenger(obj);
    }

    public void deletePassenger(int id) throws SQLException {
        PassengerCRUD.deletePassenger(id);
    }

    public void unactivatePassenger(int id) throws SQLException {
        PassengerCRUD.unactivatePassenger(id);
    }

    public void activatePassenger(int id) throws SQLException {
        PassengerCRUD.activatePassenger(id);
    }

    public void updatePassenger(Passenger obj) throws SQLException {
        PassengerCRUD.updatePassenger(obj);
    }

    public Passenger getPassengerById(int id) throws SQLException {
        return PassengerCRUD.getPassengerById(id);
    }

    public List<Passenger> getAllPassenger() throws SQLException {
        return PassengerCRUD.getAllPassenger();
    }

    public List<Passenger> getAllActivePassenger() throws SQLException {
        return PassengerCRUD.getAllActivePassenger();
    }

    public List<Passenger> getAllInactivePassenger() throws SQLException {
        return PassengerCRUD.getAllInactivePassenger();
    }
    
    // TODO: Add specific business logic and prediction functions below
}
