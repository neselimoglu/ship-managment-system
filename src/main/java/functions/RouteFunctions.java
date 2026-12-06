package functions;

import classes.Route;
import database.crud.RouteCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RouteFunctions {
    public RouteFunctions() {}

    public void addRoute(Route obj) throws SQLException {
        RouteCRUD.addRoute(obj);
    }

    public void deleteRoute(int id) throws SQLException {
        RouteCRUD.deleteRoute(id);
    }

    public void unactivateRoute(int id) throws SQLException {
        RouteCRUD.unactivateRoute(id);
    }

    public void activateRoute(int id) throws SQLException {
        RouteCRUD.activateRoute(id);
    }

    public void updateRoute(Route obj) throws SQLException {
        RouteCRUD.updateRoute(obj);
    }

    public Route getRouteById(int id) throws SQLException {
        return RouteCRUD.getRouteById(id);
    }

    public List<Route> getAllRoute() throws SQLException {
        return RouteCRUD.getAllRoute();
    }

    public List<Route> getAllActiveRoute() throws SQLException {
        return RouteCRUD.getAllActiveRoute();
    }

    public List<Route> getAllInactiveRoute() throws SQLException {
        return RouteCRUD.getAllInactiveRoute();
    }
}