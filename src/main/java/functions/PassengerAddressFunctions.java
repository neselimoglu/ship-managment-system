package functions;

import classes.PassengerAddress;
import database.crud.PassengerAddressCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PassengerAddressFunctions {
    public PassengerAddressFunctions() {}

    public void addPassengerAddress(PassengerAddress obj) {
        try {
            PassengerAddressCRUD.addPassengerAddress(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePassengerAddress(int id) {
        try {
            PassengerAddressCRUD.deletePassengerAddress(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePassengerAddress(PassengerAddress obj) {
        try {
            PassengerAddressCRUD.updatePassengerAddress(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PassengerAddress getPassengerAddressById(int id) {
        try {
            return PassengerAddressCRUD.getPassengerAddressById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PassengerAddress> getAllPassengerAddress() {
        try {
            return PassengerAddressCRUD.getAllPassengerAddress();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}