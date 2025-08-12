//package config;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.util.Map; // Make sure this import is present!
//
///**
// * Manages database connection properties and provides Connection objects.
// * This class should be initialized once, typically from karate-config.js.
// */
//public class DatabaseConfig {
//
//    private static String url;
//    private static String username;
//    private static String password;
//    private static boolean initialized = false;
//
//    /**
//     * Initializes the database configuration. This method should be called once,
//     * preferably from karate-config.js, to set up the connection details.
//     *
//     * @param dbProps A Map containing "url", "username", and "password" for the database.
//     */
//    public static void initialize(Map<String, Object> dbProps) { // <--- ENSURE THIS SIGNATURE EXACTLY
//        if (!initialized) {
//            url = (String) dbProps.get("db.url"); // Use "db.url" as per application.properties
//            username = (String) dbProps.get("db.username"); // Use "db.username"
//            password = (String) dbProps.get("db.password"); // Use "db.password"
//
//            try {
//                // IMPORTANT: Change this to the correct driver for your DB
//                Class.forName("com.mysql.cj.jdbc.Driver"); // Example for MySQL
//                System.out.println("JDBC Driver loaded successfully.");
//            } catch (ClassNotFoundException e) {
//                System.err.println("ERROR: JDBC Driver not found: " + e.getMessage());
//                throw new RuntimeException("JDBC Driver not found.", e);
//            }
//            initialized = true;
//            System.out.println("DatabaseConfig initialized successfully.");
//        } else {
//            System.out.println("DatabaseConfig already initialized. Skipping re-initialization.");
//        }
//    }
//
//    /**
//     * Provides a new database connection.
//     * @return A new active database Connection.
//     * @throws SQLException If a database access error occurs or the URL is null.
//     * @throws IllegalStateException If DatabaseConfig has not been initialized.
//     */
//    public static Connection getConnection() throws SQLException {
//        if (!initialized) {
//            throw new IllegalStateException("DatabaseConfig has not been initialized. " +
//                    "Call DatabaseConfig.initialize(dbProps) from karate-config.js first.");
//        }
//        try {
//            return DriverManager.getConnection(url, username, password);
//        } catch (SQLException e) {
//            System.err.println("ERROR: Failed to establish DB connection. URL: " + url + ", User: " + username);
//            throw e;
//        }
//    }
//}