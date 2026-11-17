package functions;

import classes.PersonPhone;
import database.crud.PersonPhoneCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonPhoneFunctions {
    public PersonPhoneFunctions() {}

    public void addPersonPhone(PersonPhone obj) {
        try {
            PersonPhoneCRUD.addPersonPhone(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePersonPhone(int id) {
        try {
            PersonPhoneCRUD.deletePersonPhone(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivatePersonPhone(int id) {
        try {
            PersonPhoneCRUD.unactivatePersonPhone(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activatePersonPhone(int id) {
        try {
            PersonPhoneCRUD.activatePersonPhone(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePersonPhone(PersonPhone obj) {
        try {
            PersonPhoneCRUD.updatePersonPhone(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PersonPhone getPersonPhoneById(int id) {
        try {
            return PersonPhoneCRUD.getPersonPhoneById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PersonPhone> getAllPersonPhone() {
        try {
            return PersonPhoneCRUD.getAllPersonPhone();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<PersonPhone> getAllActivePersonPhone() {
        try {
            return PersonPhoneCRUD.getAllActivePersonPhone();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<PersonPhone> getAllInactivePersonPhone() {
        try {
            return PersonPhoneCRUD.getAllInactivePersonPhone();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    // TODO: Add specific business logic and prediction functions below
}
