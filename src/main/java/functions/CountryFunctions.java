package functions;

import classes.Country;
import database.crud.CountryCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CountryFunctions {
    public CountryFunctions() {}

    public void addCountry(Country obj) {
        try {
            CountryCRUD.addCountry(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCountry(int id) {
        try {
            CountryCRUD.deleteCountry(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateCountry(int id) {
        try {
            CountryCRUD.unactivateCountry(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateCountry(int id) {
        try {
            CountryCRUD.activateCountry(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCountry(Country obj) {
        try {
            CountryCRUD.updateCountry(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Country getCountryById(int id) {
        try {
            return CountryCRUD.getCountryById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Country> getAllCountry() {
        try {
            return CountryCRUD.getAllCountry();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Country> getAllActiveCountry() {
        try {
            return CountryCRUD.getAllActiveCountry();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Country> getAllInactiveCountry() {
        try {
            return CountryCRUD.getAllInactiveCountry();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}