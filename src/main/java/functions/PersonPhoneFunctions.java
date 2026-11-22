package functions;

import classes.PersonPhone;
import database.crud.PersonPhoneCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonPhoneFunctions {
    public PersonPhoneFunctions() {}

    public void addPersonPhone(PersonPhone obj) throws SQLException {
        PersonPhoneCRUD.addPersonPhone(obj);
    }

    public void deletePersonPhone(int id) throws SQLException {
        PersonPhoneCRUD.deletePersonPhone(id);
    }

    public void unactivatePersonPhone(int id) throws SQLException {
        PersonPhoneCRUD.unactivatePersonPhone(id);
    }

    public void activatePersonPhone(int id) throws SQLException {
        PersonPhoneCRUD.activatePersonPhone(id);
    }

    public void updatePersonPhone(PersonPhone obj) throws SQLException {
        PersonPhoneCRUD.updatePersonPhone(obj);
    }

    public PersonPhone getPersonPhoneById(int id) throws SQLException {
        return PersonPhoneCRUD.getPersonPhoneById(id);
    }

    public List<PersonPhone> getAllPersonPhone() throws SQLException {
        return PersonPhoneCRUD.getAllPersonPhone();
    }

    public List<PersonPhone> getAllActivePersonPhone() throws SQLException {
        return PersonPhoneCRUD.getAllActivePersonPhone();
    }

    public List<PersonPhone> getAllInactivePersonPhone() throws SQLException {
        return PersonPhoneCRUD.getAllInactivePersonPhone();
    }
    
    // TODO: Add specific business logic and prediction functions below
}
