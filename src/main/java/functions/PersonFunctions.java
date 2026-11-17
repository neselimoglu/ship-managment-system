package functions;

import classes.Person;
import database.crud.PersonCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonFunctions {
    public PersonFunctions() {}

    public int addPerson(Person obj) {
        try {
            return PersonCRUD.addPerson(obj);
        } catch (SQLException e) {
            e.printStackTrace();
            return -1;
        }
    }

    public void deletePerson(int id) {
        try {
            PersonCRUD.deletePerson(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivatePerson(int id) {
        try {
            PersonCRUD.unactivatePerson(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activatePerson(int id) {
        try {
            PersonCRUD.activatePerson(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePerson(Person obj) {
        try {
            PersonCRUD.updatePerson(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Person getPersonByEmail(String email) {
        try {
            return PersonCRUD.getPersonByEmail(email);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public Person getPersonById(int id) {
        try {
            return PersonCRUD.getPersonById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Person> getAllPerson() {
        try {
            return PersonCRUD.getAllPerson();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Person> getAllActivePerson() {
        try {
            return PersonCRUD.getAllActivePerson();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Person> getAllInactivePerson() {
        try {
            return PersonCRUD.getAllInactivePerson();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    // TODO: Add specific business logic and prediction functions below
}
