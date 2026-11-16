package functions;

import classes.PersonAddress;
import database.crud.PersonAddressCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonAddressFunctions {
    public PersonAddressFunctions() {}

    public void addPersonAddress(PersonAddress obj) {
        try {
            PersonAddressCRUD.addPersonAddress(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePersonAddress(int id) {
        try {
            PersonAddressCRUD.deletePersonAddress(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivatePersonAddress(int id) {
        try {
            PersonAddressCRUD.unactivatePersonAddress(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activatePersonAddress(int id) {
        try {
            PersonAddressCRUD.activatePersonAddress(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePersonAddress(PersonAddress obj) {
        try {
            PersonAddressCRUD.updatePersonAddress(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PersonAddress getPersonAddressById(int id) {
        try {
            return PersonAddressCRUD.getPersonAddressById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PersonAddress> getAllPersonAddress() {
        try {
            return PersonAddressCRUD.getAllPersonAddress();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<PersonAddress> getAllActivePersonAddress() {
        try {
            return PersonAddressCRUD.getAllActivePersonAddress();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<PersonAddress> getAllInactivePersonAddress() {
        try {
            return PersonAddressCRUD.getAllInactivePersonAddress();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    // TODO: Add specific business logic and prediction functions below
}
