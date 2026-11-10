package database.crud;

import java.sql.*;
import database.DatabaseConnection;

import java.util.ArrayList;
import java.util.List;
import classes.VoyageType;

public class VoyageTypeCRUD {

    public static void addVoyageType(VoyageType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Voyage_Type (type_name) VALUES (?)");
        pstmt.setString(1, obj.getTypeName());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void deleteVoyageType(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Voyage_Type WHERE voyage_type_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void updateVoyageType(VoyageType obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Voyage_Type SET type_name = ? WHERE voyage_type_id = ?");
        pstmt.setString(1, obj.getTypeName());
        pstmt.setInt(2, obj.getVoyageTypeId());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static VoyageType getVoyageTypeById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Type WHERE voyage_type_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        VoyageType obj = null;
        if (rs.next()) obj = mapVoyageType(rs);
        rs.close(); pstmt.close(); conn.close();
        return obj;
    }

    public static List<VoyageType> getAllVoyageType() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Type");
        ResultSet rs = pstmt.executeQuery();
        List<VoyageType> list = new ArrayList<>();
        while (rs.next()) list.add(mapVoyageType(rs));
        rs.close(); pstmt.close(); conn.close();
        return list;
    }

    private static VoyageType mapVoyageType(ResultSet rs) throws SQLException {
        VoyageType obj = new VoyageType();
        obj.setVoyageTypeId(rs.getInt("voyage_type_id"));
        obj.setTypeName(rs.getString("type_name"));
        return obj;
    }
}
