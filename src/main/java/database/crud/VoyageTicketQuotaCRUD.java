package database.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import classes.VoyageTicketQuota;
import database.DatabaseConnection;

public class VoyageTicketQuotaCRUD {

    public static void addVoyageTicketQuota(VoyageTicketQuota obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Voyage_Ticket_Quota (voyage_id, ticket_type_id, max_quantity) VALUES (?, ?, ?)")) {
            pstmt.setInt(1, obj.getVoyageId());
            pstmt.setInt(2, obj.getTicketTypeId());
            pstmt.setInt(3, obj.getMaxQuantity());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void deleteVoyageTicketQuota(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Voyage_Ticket_Quota WHERE voyage_ticket_quota_id = ? ORDER BY voyage_ticket_quota_id")) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }
    
    public static void unactivateVoyageTicketQuota(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Voyage_Ticket_Quota SET is_active = FALSE WHERE voyage_ticket_quota_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void activateVoyageTicketQuota(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        String sql = "UPDATE Voyage_Ticket_Quota SET is_active = TRUE WHERE voyage_ticket_quota_id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static void updateVoyageTicketQuota(VoyageTicketQuota obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Voyage_Ticket_Quota SET is_active = ?, voyage_id = ?, ticket_type_id = ?, max_quantity = ? WHERE voyage_ticket_quota_id = ?")) {
            pstmt.setBoolean(1, obj.isActive());
            pstmt.setInt(2, obj.getVoyageId());
            pstmt.setInt(3, obj.getTicketTypeId());
            pstmt.setInt(4, obj.getMaxQuantity());
            pstmt.setInt(5, obj.getVoyageTicketQuotaId());
            pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static VoyageTicketQuota getVoyageTicketQuotaById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Ticket_Quota WHERE voyage_ticket_quota_id = ? ORDER BY voyage_ticket_quota_id")) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
            VoyageTicketQuota obj = null;
            if (rs.next()) obj = mapVoyageTicketQuota(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageTicketQuota> getAllVoyageTicketQuota() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Ticket_Quota ORDER BY voyage_ticket_quota_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageTicketQuota> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageTicketQuota(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageTicketQuota> getAllActiveVoyageTicketQuota() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Ticket_Quota WHERE is_active = TRUE ORDER BY voyage_ticket_quota_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageTicketQuota> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageTicketQuota(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    public static List<VoyageTicketQuota> getAllInactiveVoyageTicketQuota() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Ticket_Quota WHERE is_active = FALSE ORDER BY voyage_ticket_quota_id")) {
            try (ResultSet rs = pstmt.executeQuery()) {
            List<VoyageTicketQuota> list = new ArrayList<>();
            while (rs.next()) list.add(mapVoyageTicketQuota(rs));
            return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    // İş kuralı kontrolü için gerekli olan ekstra metodu da senin formatına göre düzenledim
    public static VoyageTicketQuota getQuotaByVoyageAndTicketType(int voyageId, int ticketTypeId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Voyage_Ticket_Quota WHERE voyage_id = ? AND ticket_type_id = ? AND is_active = TRUE ORDER BY voyage_ticket_quota_id")) {
            pstmt.setInt(1, voyageId);
            pstmt.setInt(2, ticketTypeId);
            try (ResultSet rs = pstmt.executeQuery()) {
            VoyageTicketQuota obj = null;
            if (rs.next()) obj = mapVoyageTicketQuota(rs);
            return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
    }

    private static VoyageTicketQuota mapVoyageTicketQuota(ResultSet rs) throws SQLException {
        VoyageTicketQuota obj = new VoyageTicketQuota();
        obj.setVoyageTicketQuotaId(rs.getInt("voyage_ticket_quota_id"));
        obj.setVoyageId(rs.getInt("voyage_id"));
        obj.setTicketTypeId(rs.getInt("ticket_type_id"));
        obj.setMaxQuantity(rs.getInt("max_quantity"));
        obj.setIsActive(rs.getBoolean("is_active"));
        return obj;
    }
}