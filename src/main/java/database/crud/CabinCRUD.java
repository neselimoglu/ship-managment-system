    package database.crud;

    import java.sql.Connection;
    import java.sql.PreparedStatement;
    import java.sql.ResultSet;
    import java.sql.SQLException;
    import java.util.ArrayList;
    import java.util.List;

    import classes.Cabin;
    import database.DatabaseConnection;

    public class CabinCRUD {

        public static void addCabin(Cabin obj) throws SQLException {
            Connection conn = DatabaseConnection.getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement("INSERT INTO Cabin (ship_id, cabin_type_id, door_number, floor, bed_count) VALUES (?, ?, ?, ?, ?)")) {
                pstmt.setInt(1, obj.getShipId());
                pstmt.setInt(2, obj.getCabinTypeId());
                pstmt.setString(3, obj.getDoorNumber());
                pstmt.setInt(4, obj.getFloor());
                pstmt.setInt(5, obj.getBedCount());
                pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
        }

        public static void deleteCabin(int id) throws SQLException {
            Connection conn = DatabaseConnection.getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement("DELETE FROM Cabin WHERE cabin_id = ? ORDER BY cabin_id")) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
        }

        public static void unactivateCabin(int id) throws SQLException {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "UPDATE Cabin SET is_active = FALSE WHERE cabin_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
        }

        public static void activateCabin(int id) throws SQLException {
            Connection conn = DatabaseConnection.getConnection();
            String sql = "UPDATE Cabin SET is_active = TRUE WHERE cabin_id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, id);
                pstmt.executeUpdate();
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
        }

        public static void updateCabin(Cabin obj) throws SQLException {
            Connection conn = DatabaseConnection.getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement("UPDATE Cabin SET is_active = ?, ship_id = ?, cabin_type_id = ?, door_number = ?, floor = ?, bed_count = ? WHERE cabin_id = ?")) {
                pstmt.setBoolean(1, obj.isActive());
                pstmt.setInt(2, obj.getShipId());
                pstmt.setInt(3, obj.getCabinTypeId());
                pstmt.setString(4, obj.getDoorNumber());
                pstmt.setInt(5, obj.getFloor());
                pstmt.setInt(6, obj.getBedCount());
                pstmt.setInt(7, obj.getCabinId());
                pstmt.executeUpdate(); 
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
        }

        public static Cabin getCabinById(int id) throws SQLException {
            Connection conn = DatabaseConnection.getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cabin WHERE cabin_id = ? ORDER BY cabin_id")) {
                pstmt.setInt(1, id);
                try (ResultSet rs = pstmt.executeQuery()) {
                Cabin obj = null;
                if (rs.next()) obj = mapCabin(rs);
                return obj;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
        }

        public static List<Cabin> getAllCabin() throws SQLException {
            Connection conn = DatabaseConnection.getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cabin ORDER BY cabin_id")) {
                try (ResultSet rs = pstmt.executeQuery()) {
                List<Cabin> list = new ArrayList<>();
                while (rs.next()) list.add(mapCabin(rs));
                return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
        }

        public static List<Cabin> getAllActiveCabin() throws SQLException {
            Connection conn = DatabaseConnection.getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cabin WHERE is_active = TRUE ORDER BY cabin_id")) {
                try (ResultSet rs = pstmt.executeQuery()) {
                List<Cabin> list = new ArrayList<>();
                while (rs.next()) list.add(mapCabin(rs));
                return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
        }

        public static List<Cabin> getAllInactiveCabin() throws SQLException {
            Connection conn = DatabaseConnection.getConnection();
            try (PreparedStatement pstmt = conn.prepareStatement("SELECT * FROM Cabin WHERE is_active = FALSE ORDER BY cabin_id")) {
                try (ResultSet rs = pstmt.executeQuery()) {
                List<Cabin> list = new ArrayList<>();
                while (rs.next()) list.add(mapCabin(rs));
                return list;
    }
    } finally {
        DatabaseConnection.closeConnection(conn);
    }
        }

        private static Cabin mapCabin(ResultSet rs) throws SQLException {
            Cabin obj = new Cabin();
            obj.setCabinId(rs.getInt("cabin_id"));
            obj.setShipId(rs.getInt("ship_id"));
            obj.setCabinTypeId(rs.getInt("cabin_type_id"));
            obj.setDoorNumber(rs.getString("door_number"));
            obj.setFloor(rs.getInt("floor"));
            obj.setBedCount(rs.getInt("bed_count"));
            obj.setIsActive(rs.getBoolean("is_active"));
            return obj;
        }
    }
