package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Passenger;


public class PassengerCRUD {

    public static void addPassenger(Passenger obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Passenger (person_id, passenger_type_id) VALUES (?, ?)")) {
            pstmt.setInt(1, obj.getPersonId());
            pstmt.setInt(2, obj.getPassengerTypeId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deletePassenger(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Passenger WHERE person_id = ? ORDER BY person_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void unactivatePassenger(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Passenger SET is_active = FALSE WHERE person_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activatePassenger(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Passenger SET is_active = TRUE WHERE person_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updatePassenger(Passenger obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Passenger SET is_active = ?, passenger_type_id = ? WHERE person_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getPassengerTypeId());
            pstmt.setInt(3, obj.getPersonId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static Passenger getPassengerById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger WHERE person_id = ? ORDER BY person_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            Passenger obj = null;
            if (rs.next()) obj = mapPassenger(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Passenger> getAllPassenger() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Passenger> list = new ArrayList<>();
            while (rs.next()) list.add(mapPassenger(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Passenger> getAllActivePassenger() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger WHERE is_active = TRUE ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Passenger> list = new ArrayList<>();
            while (rs.next()) list.add(mapPassenger(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<Passenger> getAllInactivePassenger() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Passenger WHERE is_active = FALSE ORDER BY person_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<Passenger> list = new ArrayList<>();
            while (rs.next()) list.add(mapPassenger(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static Passenger mapPassenger(ResultSet rs) throws SQLException {
        Passenger obj = new Passenger();
        obj.setPersonId(rs.getInt("person_id"));
        obj.setPassengerTypeId(rs.getInt("passenger_type_id"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}
