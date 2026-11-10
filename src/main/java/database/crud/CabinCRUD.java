package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Cabin;

public class CabinCRUD {

    public static void addCabin(Cabin obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Cabin (ship_id, cabin_type_id, door_number, floor, bed_count) VALUES (?, ?, ?, ?, ?)");
        pstmt.setInt(1, obj.getShipId());
        pstmt.setInt(2, obj.getCabinTypeId());
        pstmt.setString(3, obj.getDoorNumber());
        pstmt.setInt(4, obj.getFloor());
        pstmt.setInt(5, obj.getBedCount());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void deleteCabin(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Cabin WHERE cabin_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void updateCabin(Cabin obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Cabin SET ship_id = ?, cabin_type_id = ?, door_number = ?, floor = ?, bed_count = ? WHERE cabin_id = ?");
        pstmt.setInt(1, obj.getShipId());
        pstmt.setInt(2, obj.getCabinTypeId());
        pstmt.setString(3, obj.getDoorNumber());
        pstmt.setInt(4, obj.getFloor());
        pstmt.setInt(5, obj.getBedCount());
        pstmt.setInt(6, obj.getCabinId());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static Cabin getCabinById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cabin WHERE cabin_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        Cabin obj = null;
        if (rs.next()) obj = mapCabin(rs);
        rs.close(); pstmt.close(); conn.close();
        return obj;
    }

    public static List<Cabin> getAllCabin() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cabin");
        ResultSet rs = pstmt.executeQuery();
        List<Cabin> list = new ArrayList<>();
        while (rs.next()) list.add(mapCabin(rs));
        rs.close(); pstmt.close(); conn.close();
        return list;
    }

    private static Cabin mapCabin(ResultSet rs) throws SQLException {
        Cabin obj = new Cabin();
        obj.setCabinId(rs.getInt("cabin_id"));
        obj.setShipId(rs.getInt("ship_id"));
        obj.setCabinTypeId(rs.getInt("cabin_type_id"));
        obj.setDoorNumber(rs.getString("door_number"));
        obj.setFloor(rs.getInt("floor"));
        obj.setBedCount(rs.getInt("bed_count"));
        return obj;
    }
}
