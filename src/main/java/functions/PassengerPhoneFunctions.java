package functions;

import classes.PassengerPhone;
import database.crud.PassengerPhoneCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PassengerPhoneFunctions {
    public PassengerPhoneFunctions() {}

    public void addPassengerPhone(PassengerPhone obj) {
        try {
            PassengerPhoneCRUD.addPassengerPhone(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePassengerPhone(int id) {
        try {
            PassengerPhoneCRUD.deletePassengerPhone(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePassengerPhone(PassengerPhone obj) {
        try {
            PassengerPhoneCRUD.updatePassengerPhone(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PassengerPhone getPassengerPhoneById(int id) {
        try {
            return PassengerPhoneCRUD.getPassengerPhoneById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PassengerPhone> getAllPassengerPhone() {
        try {
            return PassengerPhoneCRUD.getAllPassengerPhone();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}