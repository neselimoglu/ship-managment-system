package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.RouteStop;


public class RouteStopCRUD {

    public static void addRouteStop(RouteStop obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Route_Stop (route_id, port_id, stop_order) VALUES (?, ?, ?)")) {
            pstmt.setInt(1, obj.getRouteId());
            pstmt.setInt(2, obj.getPortId());
            pstmt.setInt(3, obj.getStopOrder());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteRouteStop(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Route_Stop WHERE route_stop_id = ? ORDER BY route_stop_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateRouteStop(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Route_Stop SET is_active = FALSE WHERE route_stop_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateRouteStop(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Route_Stop SET is_active = TRUE WHERE route_stop_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateRouteStop(RouteStop obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Route_Stop SET is_active = ?, route_id = ?, port_id = ?, stop_order = ? WHERE route_stop_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getRouteId());
            pstmt.setInt(3, obj.getPortId());
            pstmt.setInt(4, obj.getStopOrder());
            pstmt.setInt(5, obj.getRouteStopId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static RouteStop getRouteStopById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Route_Stop WHERE route_stop_id = ? ORDER BY route_stop_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            RouteStop obj = null;
            if (rs.next()) obj = mapRouteStop(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<RouteStop> getAllRouteStop() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Route_Stop ORDER BY route_stop_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<RouteStop> list = new ArrayList<>();
            while (rs.next()) list.add(mapRouteStop(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<RouteStop> getAllActiveRouteStop() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Route_Stop WHERE is_active = TRUE ORDER BY route_stop_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<RouteStop> list = new ArrayList<>();
            while (rs.next()) list.add(mapRouteStop(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<RouteStop> getAllInactiveRouteStop() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Route_Stop WHERE is_active = FALSE ORDER BY route_stop_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<RouteStop> list = new ArrayList<>();
            while (rs.next()) list.add(mapRouteStop(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static RouteStop mapRouteStop(ResultSet rs) throws SQLException {
        RouteStop obj = new RouteStop();
        obj.setRouteStopId(rs.getInt("route_stop_id"));
        obj.setRouteId(rs.getInt("route_id"));
        obj.setPortId(rs.getInt("port_id"));
        obj.setStopOrder(rs.getInt("stop_order"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
