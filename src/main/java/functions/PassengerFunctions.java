package functions;

import classes.Passenger;
import database.crud.PassengerCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PassengerFunctions {
    public PassengerFunctions() {}

    public void addPassenger(Passenger obj) {
        try {
            PassengerCRUD.addPassenger(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePassenger(int id) {
        try {
            PassengerCRUD.deletePassenger(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivatePassenger(int id) {
        try {
            PassengerCRUD.unactivatePassenger(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activatePassenger(int id) {
        try {
            PassengerCRUD.activatePassenger(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePassenger(Passenger obj) {
        try {
            PassengerCRUD.updatePassenger(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Passenger getPassengerById(int id) {
        try {
            return PassengerCRUD.getPassengerById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Passenger> getAllPassenger() {
        try {
            return PassengerCRUD.getAllPassenger();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Passenger> getAllActivePassenger() {
        try {
            return PassengerCRUD.getAllActivePassenger();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Passenger> getAllInactivePassenger() {
        try {
            return PassengerCRUD.getAllInactivePassenger();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    // TODO: Add specific business logic and prediction functions below
}
