/*
 * InputHandler.java
 * 
 * Purpose: Handles keyboard input for player movement.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Handles keyboard input for the game.
 */
public class InputHandler implements KeyListener {

    private Player player;
    private boolean enabled;
    private GamePanel gamePanel; // For inventory toggle

    /**
     * Creates a new InputHandler.
     */
    public InputHandler() {
        this.enabled = true;
    }

    /**
     * Sets the player to control.
     * 
     * @param player The player
     */
    public void setPlayer(Player player) {
        this.player = player;
    }

    /**
     * Sets the game panel reference.
     * 
     * @param gamePanel The game panel
     */
    public void setGamePanel(GamePanel gamePanel) {
        this.gamePanel = gamePanel;
    }

    /**
     * Enables or disables input handling.
     * 
     * @param enabled true to enable
     */
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (!enabled || player == null) {
            return;
        }

        int key = e.getKeyCode();

        // Movement keys
        switch (key) {
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
                player.move(Constants.DIR_UP);
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_DOWN:
                player.move(Constants.DIR_DOWN);
                break;
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                player.move(Constants.DIR_LEFT);
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                player.move(Constants.DIR_RIGHT);
                break;
            case KeyEvent.VK_I:
                // Toggle inventory
                if (gamePanel != null) {
                    gamePanel.toggleInventory();
                }
                break;
            case KeyEvent.VK_ESCAPE:
                // Pause/Resume game
                if (gamePanel != null) {
                    if (gamePanel.isPaused()) {
                        gamePanel.resumeGame();
                    } else {
                        gamePanel.pauseGame();
                    }
                }
                break;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Not used
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // Not used
    }
}
