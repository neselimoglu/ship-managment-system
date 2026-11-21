package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Route;

public class RouteCRUD {

    public static void addRoute(Route obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Route (route_name) VALUES (?)");
        pstmt.setString(1, obj.getRouteName());
        pstmt.executeUpdate(); pstmt.close(); DatabaseConnection.closeConnection(conn);
    }

    public static void deleteRoute(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Route WHERE route_id = ? ORDER BY route_id");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); pstmt.close(); DatabaseConnection.closeConnection(conn);
    }

    public static void unactivateRoute(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "UPDATE Route SET is_active = FALSE WHERE route_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);            
        pstmt.setInt(1, id);
        pstmt.executeUpdate();
        pstmt.close();
        DatabaseConnection.closeConnection(conn);
    }

    public static void activateRoute(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "UPDATE Route SET is_active = TRUE WHERE route_id = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);            
        pstmt.setInt(1, id);
        pstmt.executeUpdate();
        pstmt.close();
        DatabaseConnection.closeConnection(conn);
    }

    public static void updateRoute(Route obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Route SET is_active = ?, route_name = ? WHERE route_id = ?");
        pstmt.setBoolean(1, obj.isActive());
        pstmt.setString(2, obj.getRouteName());
        pstmt.setInt(3, obj.getRouteId());
        pstmt.executeUpdate(); pstmt.close(); DatabaseConnection.closeConnection(conn);
    }

    public static Route getRouteById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Route WHERE route_id = ? ORDER BY route_id");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        Route obj = null;
        if (rs.next()) obj = mapRoute(rs);
        rs.close(); pstmt.close(); DatabaseConnection.closeConnection(conn);
        return obj;
    }

    public static List<Route> getAllRoute() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Route ORDER BY route_id");
        ResultSet rs = pstmt.executeQuery();
        List<Route> list = new ArrayList<>();
        while (rs.next()) list.add(mapRoute(rs));
        rs.close(); pstmt.close(); DatabaseConnection.closeConnection(conn);
        return list;
    }

    public static List<Route> getAllActiveRoute() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Route WHERE is_active = TRUE ORDER BY route_id");
        ResultSet rs = pstmt.executeQuery();
        List<Route> list = new ArrayList<>();
        while (rs.next()) list.add(mapRoute(rs));
        rs.close(); pstmt.close(); DatabaseConnection.closeConnection(conn);
        return list;
    }

    public static List<Route> getAllInactiveRoute() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Route WHERE is_active = FALSE ORDER BY route_id");
        ResultSet rs = pstmt.executeQuery();
        List<Route> list = new ArrayList<>();
        while (rs.next()) list.add(mapRoute(rs));
        rs.close(); pstmt.close(); DatabaseConnection.closeConnection(conn);
        return list;
    }

    private static Route mapRoute(ResultSet rs) throws SQLException {
        Route obj = new Route();
        obj.setRouteId(rs.getInt("route_id"));
        obj.setRouteName(rs.getString("route_name"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
