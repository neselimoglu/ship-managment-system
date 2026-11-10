package database.crud;

import database.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import classes.Country;

public class CountryCRUD {

    public static void addCountry(Country obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Country (region_id, country_name) VALUES (?, ?)");
        pstmt.setInt(1, obj.getRegionId());
        pstmt.setString(2, obj.getCountryName());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void deleteCountry(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Country WHERE country_id = ?");
        pstmt.setInt(1, id);
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static void updateCountry(Country obj) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("UPDATE Country SET region_id = ?, country_name = ? WHERE country_id = ?");
        pstmt.setInt(1, obj.getRegionId());
        pstmt.setString(2, obj.getCountryName());
        pstmt.setInt(3, obj.getCountryId());
        pstmt.executeUpdate(); pstmt.close(); conn.close();
    }

    public static Country getCountryById(int id) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Country WHERE country_id = ?");
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        Country obj = null;
        if (rs.next()) obj = mapCountry(rs);
        rs.close(); pstmt.close(); conn.close();
        return obj;
    }

    public static List<Country> getAllCountry() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();
        PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Country");
        ResultSet rs = pstmt.executeQuery();
        List<Country> list = new ArrayList<>();
        while (rs.next()) list.add(mapCountry(rs));
        rs.close(); pstmt.close(); conn.close();
        return list;
    }

    private static Country mapCountry(ResultSet rs) throws SQLException {
        Country obj = new Country();
        obj.setCountryId(rs.getInt("country_id"));
        obj.setRegionId(rs.getInt("region_id"));
        obj.setCountryName(rs.getString("country_name"));
        return obj;
    }
}
