package functions;

import classes.RouteStop;
import database.crud.RouteStopCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RouteStopFunctions {
    public RouteStopFunctions() {}

    public void addRouteStop(RouteStop obj) {
        try {
            RouteStopCRUD.addRouteStop(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteRouteStop(int id) {
        try {
            RouteStopCRUD.deleteRouteStop(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateRouteStop(RouteStop obj) {
        try {
            RouteStopCRUD.updateRouteStop(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public RouteStop getRouteStopById(int id) {
        try {
            return RouteStopCRUD.getRouteStopById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<RouteStop> getAllRouteStop() {
        try {
            return RouteStopCRUD.getAllRouteStop();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}