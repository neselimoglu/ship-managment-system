package database;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class selectAllMethods2 {

    // 1. Kullanıcı Bilgileri (sp_GetUserInfo)
    public static Object[] getUserInfo(int personId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetUserInfo(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setInt(1, personId);

        ResultSet rs = cstmt.executeQuery();
        Object[] userInfo = null;

        if (rs.next()) {
            userInfo = new Object[]{
                rs.getString("name"),
                rs.getString("surname"),
                rs.getString("gender"),
                rs.getDate("birth_date"),
                rs.getString("nationality"),
                rs.getString("identity_document"),
                rs.getString("line_type"),
                rs.getString("phone_number"),
                rs.getString("address_country"),
                rs.getString("postal_code"),
                rs.getString("address")
            };
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return userInfo;
    }

    // 2. Sefer Tablosu (sp_GetVoyageList)
    public static List<Object[]> getVoyageList(String voyageType, String voyageDate, String destination) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetVoyageList(?, ?, ?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setString(1, voyageType);
        cstmt.setString(2, voyageDate);
        cstmt.setString(3, destination);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("voyage_id"),
                rs.getString("voyage_type"),
                rs.getDate("voyage_date"),
                rs.getString("destination")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 3. Sepet Tablosu (sp_GetUserCart)
    public static List<Object[]> getUserCart(int passengerId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetUserCart(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setInt(1, passengerId);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("cart_item_id"),
                rs.getString("route"),
                rs.getString("voyage_date"),
                rs.getString("ticket_type"),
                rs.getString("cabin"),
                rs.getBigDecimal("price")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 4. Geçmiş Biletler Tablosu (sp_GetPastTickets)
    public static List<Object[]> getPastTickets(int passengerId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetPastTickets(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setInt(1, passengerId);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("ticket_id"),
                rs.getString("pnr_code"),
                rs.getString("route"),
                rs.getString("voyage_date"),
                rs.getString("ticket_type"),
                rs.getString("cabin"),
                rs.getBigDecimal("price"),
                rs.getString("status"),
                rs.getInt("voyage_id"),
                rs.getInt("cabin_id"),
                rs.getTimestamp("sale_date"),
                rs.getString("cabin_number"),
                rs.getString("cabin_type")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }

    // 5. Sefer Bilgileri (sp_GetVoyageDetails)
    public static Object[] getVoyageDetails(int voyageId) throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetVoyageDetails(?)}";
        CallableStatement cstmt = conn.prepareCall(sql);
        cstmt.setInt(1, voyageId);

        ResultSet rs = cstmt.executeQuery();
        Object[] details = null;

        if (rs.next()) {
            details = new Object[]{
                rs.getInt("voyage_id"),
                rs.getString("voyage_type"),
                rs.getString("status"),
                rs.getString("departure_time"),
                rs.getString("estimated_arrival"),
                rs.getInt("duration_hours"),
                rs.getString("route_name"),
                rs.getString("departure_location"),
                rs.getString("departure_port_type"),
                rs.getString("departure_region"),
                rs.getString("destination_location"),
                rs.getString("destination_port_type"),
                rs.getString("destination_region"),
                rs.getInt("total_stops"),
                rs.getString("ship_name"),
                rs.getString("ship_model"),
                rs.getInt("production_year"),
                rs.getInt("max_passenger"),
                rs.getInt("available_cabins"),
                rs.getBigDecimal("starting_price"),
                rs.getBigDecimal("max_price"),
                rs.getInt("min_baggage_kg"),
                rs.getInt("route_id"),
                rs.getInt("ship_id")
            };
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return details;
    }

    // 6. Kullanıcı Sefer Listeleme (sp_GetVoyageBrowse)
    public static List<Object[]> getVoyageBrowse() throws SQLException {
        Connection conn = DatabaseConnection.getConnection();

        String sql = "{call sp_GetVoyageBrowse()}";
        CallableStatement cstmt = conn.prepareCall(sql);

        ResultSet rs = cstmt.executeQuery();
        List<Object[]> list = new ArrayList<>();

        while (rs.next()) {
            Object[] row = {
                rs.getInt("voyage_id"),
                rs.getString("voyage_type"),
                rs.getString("route_name"),
                rs.getString("ship_name"),
                rs.getString("departure_time"),
                rs.getDate("voyage_date"),
                rs.getString("status"),
                rs.getString("destination")
            };
            list.add(row);
        }

        rs.close();
        cstmt.close();
        DatabaseConnection.closeConnection(conn);

        return list;
    }
}