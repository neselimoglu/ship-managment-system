package functions;

import classes.PersonAddress;
import database.crud.PersonAddressCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonAddressFunctions {
    public PersonAddressFunctions() {}

    public void addPersonAddress(PersonAddress obj) throws SQLException {
        PersonAddressCRUD.addPersonAddress(obj);
    }

    public void deletePersonAddress(int id) throws SQLException {
        PersonAddressCRUD.deletePersonAddress(id);
    }

    public void unactivatePersonAddress(int id) throws SQLException {
        PersonAddressCRUD.unactivatePersonAddress(id);
    }

    public void activatePersonAddress(int id) throws SQLException {
        PersonAddressCRUD.activatePersonAddress(id);
    }

    public void updatePersonAddress(PersonAddress obj) throws SQLException {
        PersonAddressCRUD.updatePersonAddress(obj);
    }

    public PersonAddress getPersonAddressById(int id) throws SQLException {
        return PersonAddressCRUD.getPersonAddressById(id);
    }

    public List<PersonAddress> getAllPersonAddress() throws SQLException {
        return PersonAddressCRUD.getAllPersonAddress();
    }

    public List<PersonAddress> getAllActivePersonAddress() throws SQLException {
        return PersonAddressCRUD.getAllActivePersonAddress();
    }

    public List<PersonAddress> getAllInactivePersonAddress() throws SQLException {
        return PersonAddressCRUD.getAllInactivePersonAddress();
    }
    
    // TODO: Add specific business logic and prediction functions below
}
