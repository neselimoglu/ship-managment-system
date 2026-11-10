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
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void deleteRoute(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Route WHERE route_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void updateRoute(Route obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Route SET route_name = ? WHERE route_id = ?");
        pstmt.setString(1, obj.getRouteName());
        pstmt.setInt(2, obj.getRouteId());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static Route getRouteById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Route WHERE route_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        Route obj = null;
        if (rs.next()) obj = mapRoute(rs);
        rs.close(); pstmt.close(); conn.close();
        return obj;
    }

    public static List<Route> getAllRoute() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Route");
        ResultSet rs = pstmt.executeQuery();
        List<Route> list = new ArrayList<>();
        while (rs.next()) list.add(mapRoute(rs));
        rs.close(); pstmt.close(); conn.close();
        return list;
    }

    private static Route mapRoute(ResultSet rs) throws SQLException {
        Route obj = new Route();
        obj.setRouteId(rs.getInt("route_id"));
        obj.setRouteName(rs.getString("route_name"));
        return obj;
    }
}
