package functions;

import classes.PassengerType;
import database.crud.PassengerTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PassengerTypeFunctions {
    public PassengerTypeFunctions() {}

    public void addPassengerType(PassengerType obj) throws SQLException {
        PassengerTypeCRUD.addPassengerType(obj);
    }

    public void deletePassengerType(int id) throws SQLException {
        PassengerTypeCRUD.deletePassengerType(id);
    }

    public void unactivatePassengerType(int id) throws SQLException {
        PassengerTypeCRUD.unactivatePassengerType(id);
    }

    public void activatePassengerType(int id) throws SQLException {
        PassengerTypeCRUD.activatePassengerType(id);
    }

    public void updatePassengerType(PassengerType obj) throws SQLException {
        PassengerTypeCRUD.updatePassengerType(obj);
    }

    public PassengerType getPassengerTypeById(int id) throws SQLException {
        return PassengerTypeCRUD.getPassengerTypeById(id);
    }

    public List<PassengerType> getAllPassengerType() throws SQLException {
        return PassengerTypeCRUD.getAllPassengerType();
    }

    public List<PassengerType> getAllActivePassengerType() throws SQLException {
        return PassengerTypeCRUD.getAllActivePassengerType();
    }

    public List<PassengerType> getAllInactivePassengerType() throws SQLException {
        return PassengerTypeCRUD.getAllInactivePassengerType();
    }
    // Yolcu tipine gore bilet fiyati uzerinden yapilacak indirimi hesaplar.
}