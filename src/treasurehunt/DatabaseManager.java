/*
 * DatabaseManager.java
 * 
 * Purpose: Manages SQLite database connection and operations.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Manages the SQLite database connection.
 * Creates and maintains the database file and tables.
 * Implemented as a Singleton pattern.
 */
public class DatabaseManager {

    /** Database file name */
    private static final String DB_NAME = Constants.DATABASE_NAME;
    /** Database connection URL */
    private static final String DB_URL = "jdbc:sqlite:" + DB_NAME;
    /** Singleton instance */
    private static DatabaseManager instance;
    /** Active database connection */
    private Connection connection;

    /**
     * Private constructor for singleton pattern.
     * Initializes database on creation.
     */
    private DatabaseManager() {
        initializeDatabase();
    }

    /**
     * Gets the singleton instance of DatabaseManager.
     * Creates instance if it doesn't exist.
     * 
     * @return The DatabaseManager singleton instance
     */
    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    /**
     * Initializes the database connection and creates tables.
     * Uses SQLite JDBC driver for database operations.
     */
    private void initializeDatabase() {
        try {
            // Load SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");

            // Create database connection
            connection = DriverManager.getConnection(DB_URL);

            // Create tables if they don't exist
            createTables();

            System.out.println("SQLite Database initialized successfully: " + DB_NAME);

        } catch (ClassNotFoundException e) {
            System.err.println("SQLite JDBC driver not found!");
            System.err.println("Please add sqlite-jdbc JAR to project libraries.");
            System.err.println("Download from: https://github.com/xerial/sqlite-jdbc/releases");
            connection = null;
        } catch (SQLException e) {
            System.err.println("Database initialization failed: " + e.getMessage());
            connection = null;
        }
    }

    /**
     * Creates the database tables if they don't exist.
     * 
     * @throws SQLException if SQL execution fails
     */
    private void createTables() throws SQLException {
        if (connection == null)
            return;

        // Create leaderboard table
        String sqlLeaderboard = "CREATE TABLE IF NOT EXISTS LEADERBOARD ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "player_name TEXT NOT NULL, "
                + "treasures_collected INTEGER NOT NULL, "
                + "time_seconds INTEGER NOT NULL, "
                + "level_number INTEGER NOT NULL, "
                + "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                + ")";

        // Create saved games table
        String sqlSavedGames = "CREATE TABLE IF NOT EXISTS SAVED_GAMES ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "player_name TEXT NOT NULL, "
                + "level_number INTEGER NOT NULL, "
                + "player_x INTEGER NOT NULL, "
                + "player_y INTEGER NOT NULL, "
                + "health INTEGER NOT NULL, "
                + "lives INTEGER NOT NULL, "
                + "treasures_collected INTEGER NOT NULL, "
                + "time_elapsed INTEGER NOT NULL, "
                + "collected_treasure_positions TEXT, "
                + "saved_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP"
                + ")";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sqlLeaderboard);
            stmt.execute(sqlSavedGames);
        }
    }

    /**
     * Gets the database connection.
     * Reconnects if connection was lost.
     * 
     * @return Active Connection object, or null if unavailable
     */
    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Try to reconnect
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(DB_URL);
            }
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Cannot get database connection: " + e.getMessage());
            return null;
        }
        return connection;
    }

    /**
     * Checks if database is available and connected.
     * 
     * @return true if database connection is active
     */
    public boolean isAvailable() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    /**
     * Closes the database connection.
     * Should be called when application exits.
     */
    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database: " + e.getMessage());
        }
    }

    /**
     * Resets the singleton instance.
     * Used for testing or reinitializing the database.
     */
    public static void resetInstance() {
        if (instance != null) {
            instance.close();
            instance = null;
        }
    }
}
