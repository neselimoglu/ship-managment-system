package functions;

import classes.Country;
import database.crud.CountryCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CountryFunctions {
    public CountryFunctions() {}

    public void addCountry(Country obj) throws SQLException {
        CountryCRUD.addCountry(obj);
    }

    public void deleteCountry(int id) throws SQLException {
        CountryCRUD.deleteCountry(id);
    }

    public void unactivateCountry(int id) throws SQLException {
        CountryCRUD.unactivateCountry(id);
    }

    public void activateCountry(int id) throws SQLException {
        CountryCRUD.activateCountry(id);
    }

    public void updateCountry(Country obj) throws SQLException {
        CountryCRUD.updateCountry(obj);
    }

    public Country getCountryById(int id) throws SQLException {
        return CountryCRUD.getCountryById(id);
    }

    public List<Country> getAllCountry() throws SQLException {
        return CountryCRUD.getAllCountry();
    }

    public List<Country> getAllActiveCountry() throws SQLException {
        return CountryCRUD.getAllActiveCountry();
    }

    public List<Country> getAllInactiveCountry() throws SQLException {
        return CountryCRUD.getAllInactiveCountry();
    }
}