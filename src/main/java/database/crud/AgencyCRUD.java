package database.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import classes.Agency;
import database.DatabaseConnection;

public class AgencyCRUD {

    public static void addAgency(Agency obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Agency (agency_name, contact_person, commission_rate) VALUES (?, ?, ?)");
        pstmt.setString(1, obj.getAgencyName());
        pstmt.setString(2, obj.getContactPerson());
        pstmt.setBigDecimal(3, obj.getCommissionRate());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void deleteAgency(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Agency WHERE agency_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void updateAgency(Agency obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Agency SET agency_name = ?, contact_person = ?, commission_rate = ? WHERE agency_id = ?");
        pstmt.setString(1, obj.getAgencyName());
        pstmt.setString(2, obj.getContactPerson());
        pstmt.setBigDecimal(3, obj.getCommissionRate());
        pstmt.setInt(4, obj.getAgencyId());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static Agency getAgencyById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Agency WHERE agency_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        Agency obj = null;
        if (rs.next()) obj = mapAgency(rs);
        rs.close(); pstmt.close(); conn.close();
        return obj;
    }

    public static List<Agency> getAllAgency() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Agency");
        ResultSet rs = pstmt.executeQuery();
        List<Agency> list = new ArrayList<>();
        while (rs.next()) list.add(mapAgency(rs));
        rs.close(); pstmt.close(); conn.close();
        return list;
    }

    private static Agency mapAgency(ResultSet rs) throws SQLException {
        Agency obj = new Agency();
        obj.setAgencyId(rs.getInt("agency_id"));
        obj.setAgencyName(rs.getString("agency_name"));
        obj.setContactPerson(rs.getString("contact_person"));
        obj.setCommissionRate(rs.getBigDecimal("commission_rate"));
        return obj;
    }
}
