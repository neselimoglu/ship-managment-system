    package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/CruiseManagement?allowPublicKeyRetrieval=true&useSSL=false";
    private static final String USER = "root";
    private static final String PASSWORD = "root";

    private static final ThreadLocal<Connection> txConnection = new ThreadLocal<>();

    public static Connection getConnection() throws SQLException {
        Connection tx = txConnection.get();
        if (tx != null) {
            return tx;
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void beginTransaction() throws SQLException {
        Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
        conn.setAutoCommit(false);
        txConnection.set(conn);
    }

    public static void commitTransaction() throws SQLException {
        Connection conn = txConnection.get();
        try {
            if (conn != null) {
                conn.commit();
            }
        } finally {
            closeTxConnection(conn);
        }
    }

    public static void rollbackTransaction() throws SQLException {
        Connection conn = txConnection.get();
        try {
            if (conn != null) {
                conn.rollback();
            }
        } finally {
            closeTxConnection(conn);
        }
    }

    private static void closeTxConnection(Connection conn) {
        txConnection.remove();
        if (conn != null) {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    public static void closeConnection(Connection conn) {
        if (conn != null && txConnection.get() == null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
