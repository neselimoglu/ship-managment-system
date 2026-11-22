package functions;

import classes.Person;
import database.crud.PersonCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PersonFunctions {
    public PersonFunctions() {}

    public int addPerson(Person obj) throws SQLException {
        return PersonCRUD.addPerson(obj);
    }

    public void deletePerson(int id) throws SQLException {
        PersonCRUD.deletePerson(id);
    }

    public void unactivatePerson(int id) throws SQLException {
        PersonCRUD.unactivatePerson(id);
    }

    public void activatePerson(int id) throws SQLException {
        PersonCRUD.activatePerson(id);
    }

    public void updatePerson(Person obj) throws SQLException {
        PersonCRUD.updatePerson(obj);
    }

    public Person getPersonByEmail(String email) throws SQLException {
        return PersonCRUD.getPersonByEmail(email);
    }

    public Person getPersonById(int id) throws SQLException {
        return PersonCRUD.getPersonById(id);
    }

    public List<Person> getAllPerson() throws SQLException {
        return PersonCRUD.getAllPerson();
    }

    public List<Person> getAllActivePerson() throws SQLException {
        return PersonCRUD.getAllActivePerson();
    }

    public List<Person> getAllInactivePerson() throws SQLException {
        return PersonCRUD.getAllInactivePerson();
    }
    
    // TODO: Add specific business logic and prediction functions below
}
