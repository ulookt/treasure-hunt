/*
 * ScoreRepository.java
 * 
 * Purpose: Provides high-level SQL database operations for scores.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for score-related database operations.
 * Uses SQL queries to interact with the SQLite database.
 */
public class ScoreRepository {

    /** Reference to database manager */
    private DatabaseManager dbManager;

    /**
     * Creates a new ScoreRepository.
     * Initializes connection to the database.
     */
    public ScoreRepository() {
        this.dbManager = DatabaseManager.getInstance();
    }

    /**
     * Saves a new score to the database using SQL INSERT.
     * 
     * @param playerName         The player's name
     * @param treasuresCollected Number of treasures collected
     * @param timeSeconds        The elapsed time in seconds
     * @param levelNumber        The level number played
     * @return true if save was successful, false otherwise
     */
    public boolean saveScore(String playerName, int treasuresCollected, int timeSeconds, int levelNumber) {
        Connection conn = dbManager.getConnection();
        if (conn == null) {
            System.err.println("Database not available. Score not saved.");
            return false;
        }

        String sql = "INSERT INTO LEADERBOARD (player_name, treasures_collected, time_seconds, level_number) VALUES (?, ?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            // Sanitize player name
            String safeName = playerName.trim();
            if (safeName.isEmpty()) {
                safeName = "Anonymous";
            }
            if (safeName.length() > 50) {
                safeName = safeName.substring(0, 50);
            }

            pstmt.setString(1, safeName);
            pstmt.setInt(2, treasuresCollected);
            pstmt.setInt(3, timeSeconds);
            pstmt.setInt(4, levelNumber);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Score saved to database: " + safeName + " - " + treasuresCollected);
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Failed to save score: " + e.getMessage());
        }
        return false;
    }

    /**
     * Retrieves the top 10 scores from the database using SQL SELECT.
     * Ordered by most treasures collected, then lowest time.
     * 
     * @return List of ScoreEntry objects
     */
    public List<ScoreEntry> getTop10Scores() {
        List<ScoreEntry> scores = new ArrayList<>();
        Connection conn = dbManager.getConnection();

        if (conn == null) {
            return scores;
        }

        // SQL query: order by treasures descending, then time ascending
        String sql = "SELECT id, player_name, treasures_collected, time_seconds, level_number, created_at "
                + "FROM LEADERBOARD "
                + "ORDER BY treasures_collected DESC, time_seconds ASC "
                + "LIMIT 10";

        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            int rank = 1;
            while (rs.next()) {
                ScoreEntry entry = new ScoreEntry(
                        rank++,
                        rs.getString("player_name"),
                        rs.getInt("treasures_collected"),
                        rs.getInt("time_seconds"),
                        rs.getInt("level_number"),
                        rs.getString("created_at"));
                scores.add(entry);
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve scores: " + e.getMessage());
        }

        return scores;
    }

    /**
     * Clears all scores from the leaderboard using SQL DELETE.
     * 
     * @return true if successful, false otherwise
     */
    public boolean clearScores() {
        Connection conn = dbManager.getConnection();
        if (conn == null) {
            return false;
        }

        String sql = "DELETE FROM LEADERBOARD";

        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Leaderboard cleared.");
            return true;
        } catch (SQLException e) {
            System.err.println("Failed to clear scores: " + e.getMessage());
            return false;
        }
    }

    /**
     * Gets the total number of scores in the database.
     * 
     * @return Number of score entries
     */
    public int getScoreCount() {
        Connection conn = dbManager.getConnection();
        if (conn == null) {
            return 0;
        }

        String sql = "SELECT COUNT(*) FROM LEADERBOARD";

        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Failed to count scores: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Inner class representing a single score entry from the database.
     */
    public static class ScoreEntry {
        private int rank;
        private String playerName;
        private int treasuresCollected;
        private int timeSeconds;
        private int levelNumber;
        private String date;

        /**
         * Creates a new score entry.
         * 
         * @param rank               The rank in the leaderboard (1-10)
         * @param playerName         The player's name
         * @param treasuresCollected The treasures collected
         * @param timeSeconds        The time in seconds
         * @param levelNumber        The level played
         * @param date               The date/time when score was recorded
         */
        public ScoreEntry(int rank, String playerName, int treasuresCollected,
                int timeSeconds, int levelNumber, String date) {
            this.rank = rank;
            this.playerName = playerName;
            this.treasuresCollected = treasuresCollected;
            this.timeSeconds = timeSeconds;
            this.levelNumber = levelNumber;
            this.date = date;
        }

        /** @return The rank (1-10) */
        public int getRank() {
            return rank;
        }

        /** @return The player's name */
        public String getPlayerName() {
            return playerName;
        }

        /** @return The treasures collected */
        public int getTreasuresCollected() {
            return treasuresCollected;
        }

        /** @return The time in seconds */
        public int getTimeSeconds() {
            return timeSeconds;
        }

        /** @return The level number */
        public int getLevelNumber() {
            return levelNumber;
        }

        /** @return The date string */
        public String getDate() {
            return date;
        }

        /**
         * Gets the time formatted as MM:SS.
         * 
         * @return Formatted time string
         */
        public String getFormattedTime() {
            int minutes = timeSeconds / 60;
            int seconds = timeSeconds % 60;
            return String.format("%02d:%02d", minutes, seconds);
        }

        @Override
        public String toString() {
            return String.format("#%d %s - Treasures: %d, Time: %s, Level: %d",
                    rank, playerName, treasuresCollected, getFormattedTime(), levelNumber);
        }
    }
}
