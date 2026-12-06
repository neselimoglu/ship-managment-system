package functions;

import classes.City;
import database.crud.CityCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CityFunctions {
    public CityFunctions() {}

    public void addCity(City obj) throws SQLException {
        CityCRUD.addCity(obj);
    }

    public void deleteCity(int id) throws SQLException {
        CityCRUD.deleteCity(id);
    }

    public void unactivateCity(int id) throws SQLException {
        CityCRUD.unactivateCity(id);
    }

    public void activateCity(int id) throws SQLException {
        CityCRUD.activateCity(id);
    }

    public void updateCity(City obj) throws SQLException {
        CityCRUD.updateCity(obj);
    }

    public City getCityById(int id) throws SQLException {
        return CityCRUD.getCityById(id);
    }

    public List<City> getAllCity() throws SQLException {
        return CityCRUD.getAllCity();
    }

    public List<City> getAllActiveCity() throws SQLException {
        return CityCRUD.getAllActiveCity();
    }

    public List<City> getAllInactiveCity() throws SQLException {
        return CityCRUD.getAllInactiveCity();
    }
}