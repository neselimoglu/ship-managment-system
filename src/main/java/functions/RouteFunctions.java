package functions;

import classes.Route;
import database.crud.RouteCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RouteFunctions {
    public RouteFunctions() {}

    public void addRoute(Route obj) {
        try {
            RouteCRUD.addRoute(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteRoute(int id) {
        try {
            RouteCRUD.deleteRoute(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateRoute(int id) {
        try {
            RouteCRUD.unactivateRoute(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateRoute(int id) {
        try {
            RouteCRUD.activateRoute(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateRoute(Route obj) {
        try {
            RouteCRUD.updateRoute(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Route getRouteById(int id) {
        try {
            return RouteCRUD.getRouteById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Route> getAllRoute() {
        try {
            return RouteCRUD.getAllRoute();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Route> getAllActiveRoute() {
        try {
            return RouteCRUD.getAllActiveRoute();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Route> getAllInactiveRoute() {
        try {
            return RouteCRUD.getAllInactiveRoute();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}