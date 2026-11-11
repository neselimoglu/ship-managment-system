package functions;

import classes.PassengerType;
import database.crud.PassengerTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PassengerTypeFunctions {
    public PassengerTypeFunctions() {}

    public void addPassengerType(PassengerType obj) {
        try {
            PassengerTypeCRUD.addPassengerType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePassengerType(int id) {
        try {
            PassengerTypeCRUD.deletePassengerType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePassengerType(PassengerType obj) {
        try {
            PassengerTypeCRUD.updatePassengerType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PassengerType getPassengerTypeById(int id) {
        try {
            return PassengerTypeCRUD.getPassengerTypeById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PassengerType> getAllPassengerType() {
        try {
            return PassengerTypeCRUD.getAllPassengerType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}