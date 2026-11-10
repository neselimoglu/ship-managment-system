package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.VoyageCrew;

public class VoyageCrewCRUD {

    public static void addVoyageCrew(VoyageCrew obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Voyage_Crew (voyage_id, employee_id, task_details) VALUES (?, ?, ?)");
        pstmt.setInt(1, obj.getVoyageId());
        pstmt.setInt(2, obj.getEmployeeId());
        pstmt.setString(3, obj.getTaskDetails());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void deleteVoyageCrew(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Voyage_Crew WHERE voyage_crew_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void updateVoyageCrew(VoyageCrew obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Voyage_Crew SET voyage_id = ?, employee_id = ?, task_details = ? WHERE voyage_crew_id = ?");
        pstmt.setInt(1, obj.getVoyageId());
        pstmt.setInt(2, obj.getEmployeeId());
        pstmt.setString(3, obj.getTaskDetails());
        pstmt.setInt(4, obj.getVoyageCrewId());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static VoyageCrew getVoyageCrewById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Crew WHERE voyage_crew_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        VoyageCrew obj = null;
        if (rs.next()) obj = mapVoyageCrew(rs);
        rs.close(); pstmt.close(); conn.close();
        return obj;
    }

    public static List<VoyageCrew> getAllVoyageCrew() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Crew");
        ResultSet rs = pstmt.executeQuery();
        List<VoyageCrew> list = new ArrayList<>();
        while (rs.next()) list.add(mapVoyageCrew(rs));
        rs.close(); pstmt.close(); conn.close();
        return list;
    }

    private static VoyageCrew mapVoyageCrew(ResultSet rs) throws SQLException {
        VoyageCrew obj = new VoyageCrew();
        obj.setVoyageCrewId(rs.getInt("voyage_crew_id"));
        obj.setVoyageId(rs.getInt("voyage_id"));
        obj.setEmployeeId(rs.getInt("employee_id"));
        obj.setTaskDetails(rs.getString("task_details"));
        return obj;
    }
}
