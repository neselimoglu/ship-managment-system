package functions;

import classes.RouteStop;
import database.crud.RouteStopCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RouteStopFunctions {
    public RouteStopFunctions() {}

    public void addRouteStop(RouteStop obj) throws SQLException {
        RouteStopCRUD.addRouteStop(obj);
    }

    public void deleteRouteStop(int id) throws SQLException {
        RouteStopCRUD.deleteRouteStop(id);
    }

    public void unactivateRouteStop(int id) throws SQLException {
        RouteStopCRUD.unactivateRouteStop(id);
    }

    public void activateRouteStop(int id) throws SQLException {
        RouteStopCRUD.activateRouteStop(id);
    }

    public void updateRouteStop(RouteStop obj) throws SQLException {
        RouteStopCRUD.updateRouteStop(obj);
    }

    public RouteStop getRouteStopById(int id) throws SQLException {
        return RouteStopCRUD.getRouteStopById(id);
    }

    public List<RouteStop> getAllRouteStop() throws SQLException {
        return RouteStopCRUD.getAllRouteStop();
    }

    public List<RouteStop> getAllActiveRouteStop() throws SQLException {
        return RouteStopCRUD.getAllActiveRouteStop();
    }

    public List<RouteStop> getAllInactiveRouteStop() throws SQLException {
        return RouteStopCRUD.getAllInactiveRouteStop();
    }

    // Rotaya eklenen yeni duragin sirasinin (stop_order) mevcut duraklarla cakisip cakismadigini dogrular.
    public boolean validateStopOrder(int routeId, int stopOrder, int excludeRouteStopId) throws SQLException {
        return database.selectAllMethodsCRUD.validateStopOrder(routeId, stopOrder, excludeRouteStopId);
    }
}