/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Admin
 */
public class DBConnection {

    // Using placeholders or environment variables is best practice.
    // For this implementation, we ensure the structure allows connection pooling or direct connection.
    private static final String DB_NAME = "library_system";
    private static final String DB_USER_NAME = "sa"; // Default SQL Server user
    private static final String DB_PASSWORD = "password"; // Placeholder
    private static final String PORT = "1433";
    private static final String HOST_NAME = "localhost";

    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Connection conn = null;
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        String url = "jdbc:sqlserver://" + HOST_NAME + ":" + PORT + ";databaseName=" + DB_NAME + ";encrypt=true;trustServerCertificate=true;";
        conn = DriverManager.getConnection(url, DB_USER_NAME, DB_PASSWORD);
        return conn;
    }
}
