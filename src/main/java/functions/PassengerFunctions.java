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
    // Yolcu verilerinin kayit islemi oncesi eksiksiz olup olmadigini dogrular.
    public boolean validatePassengerData(Passenger passenger) {
        if (passenger == null) {
            System.out.println("Error: Passenger data is missing.");
            return false;
        }
        if (passenger.getFirstName() == null || passenger.getFirstName().trim().isEmpty()) {
            System.out.println("Error: Passenger first name is required.");
            return false;
        }
        if (passenger.getNationalId() == null && passenger.getPassportNumber() == null) {
            System.out.println("Error: A valid National ID or Passport Number must be provided.");
            return false;
        }
        System.out.println("Success: Passenger data is valid.");
        return true;
    }

    // TCKN kullanarak sisteme yolcu girisi (login) yapilmasini simule eder.
    public boolean loginPassenger(String inputNationalId, List<Passenger> allPassengers) {
        if (inputNationalId == null || inputNationalId.trim().isEmpty()) {
            System.out.println("Error: Login requires a valid National ID.");
            return false;
        }
        if (allPassengers == null || allPassengers.isEmpty()) {
            System.out.println("Warning: System has no registered passengers.");
            return false;
        }
        for (Passenger p : allPassengers) {
            if (inputNationalId.equals(p.getNationalId())) {
                System.out.println("Success: Logged in successfully. Welcome, " + p.getFirstName());
                return true;
            }
        }
        System.out.println("Error: Invalid National ID. Passenger not found.");
        return false;
    }
}