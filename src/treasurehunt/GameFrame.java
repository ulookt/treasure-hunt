/*
 * GameFrame.java
 * 
 * Purpose: Container panel for game with menu bar.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import javax.swing.*;
import java.awt.*;

/**
 * Container frame that holds the game panel and menu bar.
 */
public class GameFrame extends JPanel {

    private Game game;
    private GamePanel gamePanel;

    /**
     * Creates the game frame.
     * 
     * @param game Game instance
     */
    public GameFrame(Game game) {
        this.game = game;
        setPreferredSize(new Dimension(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT));
        setLayout(new BorderLayout());
        initializeComponents();
    }

    /**
     * Initializes components.
     */
    private void initializeComponents() {
        // Create menu bar
        JMenuBar menuBar = createMenuBar();
        add(menuBar, BorderLayout.NORTH);

        // Create game panel
        gamePanel = new GamePanel(game);
        add(gamePanel, BorderLayout.CENTER);
    }

    /**
     * Creates the menu bar.
     */
    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // Game menu
        JMenu gameMenu = new JMenu("Game");

        JMenuItem pauseItem = new JMenuItem("Pause/Resume");
        pauseItem.addActionListener(e -> {
            if (gamePanel.isRunning()) {
                if (gamePanel.isPaused()) {
                    gamePanel.resumeGame();
                } else {
                    gamePanel.pauseGame();
                }
            }
        });
        gameMenu.add(pauseItem);

        JMenuItem saveItem = new JMenuItem("Save Game");
        saveItem.addActionListener(e -> {
            if (gamePanel.isRunning()) {
                gamePanel.saveGame();
            }
        });
        gameMenu.add(saveItem);

        gameMenu.addSeparator();

        JMenuItem homeItem = new JMenuItem("Return to Home");
        homeItem.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to quit? Unsaved progress will be lost.",
                    "Confirm Quit",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                gamePanel.stopGame();
                game.showHome();
            }
        });
        gameMenu.add(homeItem);

        JMenuItem exitItem = new JMenuItem("Exit Game");
        exitItem.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to exit?",
                    "Confirm Exit",
                    JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });
        gameMenu.add(exitItem);

        menuBar.add(gameMenu);

        return menuBar;
    }

    /**
     * Gets the game panel.
     * 
     * @return Game panel
     */
    public GamePanel getGamePanel() {
        return gamePanel;
    }

    /**
     * Starts a game at the specified level.
     * 
     * @param level Level number
     */
    public void startGame(int level) {
        gamePanel.startGame(level);
    }

    /**
     * Loads a saved game.
     * 
     * @param savedGame The saved game data
     */
    public void loadSavedGame(SaveGameRepository.SavedGameEntry savedGame) {
        gamePanel.loadSavedGame(savedGame);
    }
}
