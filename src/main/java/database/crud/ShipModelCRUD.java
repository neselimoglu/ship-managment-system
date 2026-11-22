package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import classes.ShipModel;

public class ShipModelCRUD {

    public static void addShipModel(ShipModel obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Ship_Model (model_name, production_year, max_passenger, max_crew) VALUES (?, ?, ?, ?)")) {
            pstmt.setString(1, obj.getModelName());
            pstmt.setInt(2, obj.getProductionYear());
            pstmt.setInt(3, obj.getMaxPassenger());
            pstmt.setInt(4, obj.getMaxCrew());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteShipModel(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Ship_Model WHERE ship_model_id = ? ORDER BY ship_model_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateShipModel(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Ship_Model SET is_active = FALSE WHERE ship_model_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateShipModel(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Ship_Model SET is_active = TRUE WHERE ship_model_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateShipModel(ShipModel obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Ship_Model SET is_active = ?, model_name = ?, production_year = ?, max_passenger = ?, max_crew = ? WHERE ship_model_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setString(2, obj.getModelName());
            pstmt.setInt(3, obj.getProductionYear());
            pstmt.setInt(4, obj.getMaxPassenger());
            pstmt.setInt(5, obj.getMaxCrew());
            pstmt.setInt(6, obj.getShipModelId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static ShipModel getShipModelById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship_Model WHERE ship_model_id = ? ORDER BY ship_model_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            ShipModel obj = null;
            if (rs.next()) obj = mapShipModel(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<ShipModel> getAllShipModel() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship_Model ORDER BY ship_model_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<ShipModel> list = new ArrayList<>();
            while (rs.next()) list.add(mapShipModel(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<ShipModel> getAllActiveShipModel() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship_Model WHERE is_active = TRUE ORDER BY ship_model_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<ShipModel> list = new ArrayList<>();
            while (rs.next()) list.add(mapShipModel(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<ShipModel> getAllInactiveShipModel() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Ship_Model WHERE is_active = FALSE ORDER BY ship_model_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<ShipModel> list = new ArrayList<>();
            while (rs.next()) list.add(mapShipModel(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static ShipModel mapShipModel(ResultSet rs) throws SQLException {
        ShipModel obj = new ShipModel();
        obj.setShipModelId(rs.getInt("ship_model_id"));
        obj.setModelName(rs.getString("model_name"));
        obj.setProductionYear(rs.getInt("production_year"));
        obj.setMaxPassenger(rs.getInt("max_passenger"));
        obj.setMaxCrew(rs.getInt("max_crew"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
