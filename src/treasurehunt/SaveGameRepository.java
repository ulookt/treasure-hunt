/*
 * SaveGameRepository.java
 * 
 * Purpose: Handles save/load game operations.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for saved game database operations.
 */
public class SaveGameRepository {

    /** Reference to database manager */
    private DatabaseManager dbManager;

    /**
     * Creates a new SaveGameRepository.
     */
    public SaveGameRepository() {
        this.dbManager = DatabaseManager.getInstance();
    }

    /**
     * Saves current game state to database.
     * 
     * @param playerName                 The player's name
     * @param levelNumber                Current level number
     * @param playerX                    Player X position
     * @param playerY                    Player Y position
     * @param health                     Current health
     * @param lives                      Current lives
     * @param treasuresCollected         Number of treasures collected
     * @param timeElapsed                Time elapsed in seconds
     * @param collectedTreasurePositions Comma-separated treasure positions (e.g.,
     *                                   "5,10;7,12")
     * @return true if save was successful
     */
    public boolean saveGame(String playerName, int levelNumber, int playerX, int playerY,
            int health, int lives, int treasuresCollected, int timeElapsed,
            String collectedTreasurePositions) {
        Connection conn = dbManager.getConnection();
        if (conn == null) {
            System.err.println("Database not available. Game not saved.");
            return false;
        }

        // Delete any existing save for this player and level
        String deleteSql = "DELETE FROM SAVED_GAMES WHERE player_name = ? AND level_number = ?";

        String insertSql = "INSERT INTO SAVED_GAMES "
                + "(player_name, level_number, player_x, player_y, health, lives, "
                + "treasures_collected, time_elapsed, collected_treasure_positions) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            // First delete old save
            try (PreparedStatement deletePstmt = conn.prepareStatement(deleteSql)) {
                deletePstmt.setString(1, playerName.trim());
                deletePstmt.setInt(2, levelNumber);
                deletePstmt.executeUpdate();
            }

            // Then insert new save
            try (PreparedStatement insertPstmt = conn.prepareStatement(insertSql)) {
                String safeName = playerName.trim();
                if (safeName.isEmpty()) {
                    safeName = "Anonymous";
                }

                insertPstmt.setString(1, safeName);
                insertPstmt.setInt(2, levelNumber);
                insertPstmt.setInt(3, playerX);
                insertPstmt.setInt(4, playerY);
                insertPstmt.setInt(5, health);
                insertPstmt.setInt(6, lives);
                insertPstmt.setInt(7, treasuresCollected);
                insertPstmt.setInt(8, timeElapsed);
                insertPstmt.setString(9, collectedTreasurePositions);

                int rowsAffected = insertPstmt.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Game saved: " + safeName + " - Level " + levelNumber);
                    return true;
                }
            }
        } catch (SQLException e) {
            System.err.println("Failed to save game: " + e.getMessage());
        }
        return false;
    }

    /**
     * Retrieves all saved games from database.
     * 
     * @return List of SavedGameEntry objects
     */
    public List<SavedGameEntry> getSavedGames() {
        List<SavedGameEntry> savedGames = new ArrayList<>();
        Connection conn = dbManager.getConnection();

        if (conn == null) {
            return savedGames;
        }

        String sql = "SELECT id, player_name, level_number, player_x, player_y, health, lives, "
                + "treasures_collected, time_elapsed, collected_treasure_positions, saved_at "
                + "FROM SAVED_GAMES "
                + "ORDER BY saved_at DESC";

        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                SavedGameEntry entry = new SavedGameEntry(
                        rs.getInt("id"),
                        rs.getString("player_name"),
                        rs.getInt("level_number"),
                        rs.getInt("player_x"),
                        rs.getInt("player_y"),
                        rs.getInt("health"),
                        rs.getInt("lives"),
                        rs.getInt("treasures_collected"),
                        rs.getInt("time_elapsed"),
                        rs.getString("collected_treasure_positions"),
                        rs.getString("saved_at"));
                savedGames.add(entry);
            }
        } catch (SQLException e) {
            System.err.println("Failed to retrieve saved games: " + e.getMessage());
        }

        return savedGames;
    }

    /**
     * Loads a specific saved game by ID.
     * 
     * @param saveId The save game ID
     * @return SavedGameEntry or null if not found
     */
    public SavedGameEntry loadGame(int saveId) {
        Connection conn = dbManager.getConnection();
        if (conn == null) {
            return null;
        }

        String sql = "SELECT id, player_name, level_number, player_x, player_y, health, lives, "
                + "treasures_collected, time_elapsed, collected_treasure_positions, saved_at "
                + "FROM SAVED_GAMES WHERE id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, saveId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new SavedGameEntry(
                        rs.getInt("id"),
                        rs.getString("player_name"),
                        rs.getInt("level_number"),
                        rs.getInt("player_x"),
                        rs.getInt("player_y"),
                        rs.getInt("health"),
                        rs.getInt("lives"),
                        rs.getInt("treasures_collected"),
                        rs.getInt("time_elapsed"),
                        rs.getString("collected_treasure_positions"),
                        rs.getString("saved_at"));
            }
        } catch (SQLException e) {
            System.err.println("Failed to load game: " + e.getMessage());
        }
        return null;
    }

    /**
     * Deletes a saved game.
     * 
     * @param saveId The save game ID to delete
     * @return true if successful
     */
    public boolean deleteSaveGame(int saveId) {
        Connection conn = dbManager.getConnection();
        if (conn == null) {
            return false;
        }

        String sql = "DELETE FROM SAVED_GAMES WHERE id = ?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, saveId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Saved game deleted: ID " + saveId);
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Failed to delete saved game: " + e.getMessage());
        }
        return false;
    }

    /**
     * Inner class representing a saved game entry.
     */
    public static class SavedGameEntry {
        private int id;
        private String playerName;
        private int levelNumber;
        private int playerX;
        private int playerY;
        private int health;
        private int lives;
        private int treasuresCollected;
        private int timeElapsed;
        private String collectedTreasurePositions;
        private String savedAt;

        public SavedGameEntry(int id, String playerName, int levelNumber, int playerX, int playerY,
                int health, int lives, int treasuresCollected, int timeElapsed,
                String collectedTreasurePositions, String savedAt) {
            this.id = id;
            this.playerName = playerName;
            this.levelNumber = levelNumber;
            this.playerX = playerX;
            this.playerY = playerY;
            this.health = health;
            this.lives = lives;
            this.treasuresCollected = treasuresCollected;
            this.timeElapsed = timeElapsed;
            this.collectedTreasurePositions = collectedTreasurePositions;
            this.savedAt = savedAt;
        }

        // Getters
        public int getId() {
            return id;
        }

        public String getPlayerName() {
            return playerName;
        }

        public int getLevelNumber() {
            return levelNumber;
        }

        public int getPlayerX() {
            return playerX;
        }

        public int getPlayerY() {
            return playerY;
        }

        public int getHealth() {
            return health;
        }

        public int getLives() {
            return lives;
        }

        public int getTreasuresCollected() {
            return treasuresCollected;
        }

        public int getTimeElapsed() {
            return timeElapsed;
        }

        public String getCollectedTreasurePositions() {
            return collectedTreasurePositions;
        }

        public String getSavedAt() {
            return savedAt;
        }

        @Override
        public String toString() {
            return String.format("%s - Level %d - %d Treasures",
                    playerName, levelNumber, treasuresCollected);
        }
    }
}
