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

    public void unactivateRouteStop(int id) {
        try {
            RouteStopCRUD.unactivateRouteStop(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateRouteStop(int id) {
        try {
            RouteStopCRUD.activateRouteStop(id);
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

    public List<RouteStop> getAllActiveRouteStop() {
        try {
            return RouteStopCRUD.getAllActiveRouteStop();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<RouteStop> getAllInactiveRouteStop() {
        try {
            return RouteStopCRUD.getAllInactiveRouteStop();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    // Rotaya eklenen yeni duragin sirasinin (stop_order) mevcut duraklarla cakisip cakismadigini dogrular.
    public boolean validateStopOrder(RouteStop newStop, List<RouteStop> existingStops) {
        if (newStop == null || newStop.getStopOrder() == null || newStop.getStopOrder() <= 0) {
            System.out.println("Error: Invalid or missing stop order for the new route stop.");
            return false;
        }
        if (existingStops != null) {
            for (RouteStop stop : existingStops) {
                if (stop.getStopOrder().equals(newStop.getStopOrder())) {
                    System.out.println("Error: Stop order collision! Order " + newStop.getStopOrder() + " is already taken.");
                    return false;
                }
            }
        }
        System.out.println("Success: Stop order is valid and available.");
        return true;
    }
}