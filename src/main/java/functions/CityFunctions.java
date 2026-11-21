package functions;

import classes.City;
import database.crud.CityCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CityFunctions {
    public CityFunctions() {}

    public void addCity(City obj) {
        try {
            CityCRUD.addCity(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCity(int id) {
        try {
            CityCRUD.deleteCity(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateCity(int id) {
        try {
            CityCRUD.unactivateCity(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateCity(int id) {
        try {
            CityCRUD.activateCity(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCity(City obj) {
        try {
            CityCRUD.updateCity(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public City getCityById(int id) {
        try {
            return CityCRUD.getCityById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<City> getAllCity() {
        try {
            return CityCRUD.getAllCity();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<City> getAllActiveCity() {
        try {
            return CityCRUD.getAllActiveCity();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<City> getAllInactiveCity() {
        try {
            return CityCRUD.getAllInactiveCity();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}