/*
 * Game.java
 * 
 * Purpose: Main application entry point and screen controller.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import javax.swing.*;
import java.awt.*;

/**
 * Main game application class.
 * Uses CardLayout to switch between different screens.
 */
public class Game {

    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel mainPanel;

    // Screens
    private HomePage homePage;
    private LevelSelectScreen levelSelectScreen;
    private LoadGameScreen loadGameScreen;
    private LeaderboardScreen leaderboardScreen;
    private GameFrame gameFrame;

    /**
     * Creates the game application.
     */
    public Game() {
        initializeFrame();
        initializeScreens();
    }

    /**
     * Initializes the main frame.
     */
    private void initializeFrame() {
        frame = new JFrame("Treasure Hunt");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        frame.add(mainPanel);
    }

    /**
     * Initializes all screens.
     */
    private void initializeScreens() {
        homePage = new HomePage(this);
        levelSelectScreen = new LevelSelectScreen(this);
        loadGameScreen = new LoadGameScreen(this);
        leaderboardScreen = new LeaderboardScreen(this);
        gameFrame = new GameFrame(this);

        mainPanel.add(homePage, Constants.SCREEN_HOME);
        mainPanel.add(levelSelectScreen, Constants.SCREEN_LEVEL_SELECT);
        mainPanel.add(loadGameScreen, Constants.SCREEN_LOAD_GAME);
        mainPanel.add(leaderboardScreen, Constants.SCREEN_LEADERBOARD);
        mainPanel.add(gameFrame, Constants.SCREEN_GAME);

        frame.pack();
        frame.setLocationRelativeTo(null);
        showHome();
        frame.setVisible(true);
    }

    /**
     * Shows the home screen.
     */
    public void showHome() {
        cardLayout.show(mainPanel, Constants.SCREEN_HOME);
    }

    /**
     * Shows the level select screen.
     */
    public void showLevelSelect() {
        cardLayout.show(mainPanel, Constants.SCREEN_LEVEL_SELECT);
    }

    /**
     * Shows the load game screen.
     */
    public void showLoadGame() {
        loadGameScreen.refreshSaves(); // Refresh the list
        cardLayout.show(mainPanel, Constants.SCREEN_LOAD_GAME);
    }

    /**
     * Shows the leaderboard screen.
     */
    public void showLeaderboard() {
        leaderboardScreen.refreshScores(); // Refresh scores
        cardLayout.show(mainPanel, Constants.SCREEN_LEADERBOARD);
    }

    /**
     * Starts a game at the specified level.
     * 
     * @param level Level number (1-10)
     */
    public void startGame(int level) {
        cardLayout.show(mainPanel, Constants.SCREEN_GAME);
        gameFrame.startGame(level);
    }

    /**
     * Loads a saved game.
     * 
     * @param savedGame The saved game data
     */
    public void loadSavedGame(SaveGameRepository.SavedGameEntry savedGame) {
        cardLayout.show(mainPanel, Constants.SCREEN_GAME);
        gameFrame.loadSavedGame(savedGame);
    }

    /**
     * Gets the main frame.
     * 
     * @return The JFrame
     */
    public JFrame getFrame() {
        return frame;
    }

    /**
     * Main entry point.
     * 
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        // Set look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Failed to set look and feel: " + e.getMessage());
        }

        // Create and show game
        SwingUtilities.invokeLater(() -> {
            new Game();
        });
    }
}
