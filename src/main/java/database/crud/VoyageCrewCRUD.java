package database.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import classes.VoyageCrew;
import database.DatabaseConnection;

public class VoyageCrewCRUD {

    public static void addVoyageCrew(VoyageCrew obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Voyage_Crew (voyage_id, employee_id, task_details) VALUES (?, ?, ?)")) {
            pstmt.setInt(1, obj.getVoyageId());
            pstmt.setInt(2, obj.getEmployeeId());
            pstmt.setString(3, obj.getTaskDetails());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteVoyageCrew(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Voyage_Crew WHERE voyage_crew_id = ? ORDER BY voyage_crew_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivateVoyageCrew(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Voyage_Crew SET is_active = FALSE WHERE voyage_crew_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateVoyageCrew(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Voyage_Crew SET is_active = TRUE WHERE voyage_crew_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateVoyageCrew(VoyageCrew obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Voyage_Crew SET is_active = ?, voyage_id = ?, employee_id = ?, task_details = ? WHERE voyage_crew_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getVoyageId());
            pstmt.setInt(3, obj.getEmployeeId());
            pstmt.setString(4, obj.getTaskDetails());
            pstmt.setInt(5, obj.getVoyageCrewId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static VoyageCrew getVoyageCrewById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Crew WHERE voyage_crew_id = ? ORDER BY voyage_crew_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            VoyageCrew obj = null;
            if (rs.next()) obj = mapVoyageCrew(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageCrew> getAllVoyageCrew() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Crew ORDER BY voyage_crew_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageCrew> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageCrew(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageCrew> getAllActiveVoyageCrew() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Crew WHERE is_active = TRUE ORDER BY voyage_crew_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageCrew> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageCrew(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageCrew> getAllInactiveVoyageCrew() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Crew WHERE is_active = FALSE ORDER BY voyage_crew_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageCrew> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageCrew(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static VoyageCrew mapVoyageCrew(ResultSet rs) throws SQLException {
        VoyageCrew obj = new VoyageCrew();
        obj.setVoyageCrewId(rs.getInt("voyage_crew_id"));
        obj.setVoyageId(rs.getInt("voyage_id"));
        obj.setEmployeeId(rs.getInt("employee_id"));
        obj.setTaskDetails(rs.getString("task_details"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
