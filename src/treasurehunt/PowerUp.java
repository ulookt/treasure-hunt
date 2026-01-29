/*
 * PowerUp.java
 * 
 * Purpose: Represents a power-up that gives temporary abilities.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.awt.Graphics;

/**
 * Represents a collectible power-up.
 */
public class PowerUp {

    private int x;
    private int y;
    private int powerUpType;
    private boolean collected;

    /**
     * Creates a new power-up at the specified position.
     * 
     * @param x           X coordinate
     * @param y           Y coordinate
     * @param powerUpType Type of power-up
     */
    public PowerUp(int x, int y, int powerUpType) {
        this.x = x;
        this.y = y;
        this.powerUpType = powerUpType;
        this.collected = false;
    }

    /**
     * Checks if power-up is at specified position.
     * 
     * @param checkX X coordinate
     * @param checkY Y coordinate
     * @return true if power-up is at position
     */
    public boolean isAt(int checkX, int checkY) {
        return x == checkX && y == checkY;
    }

    /**
     * Applies power-up effect to player.
     * 
     * @param player The player to apply effect to
     */
    public void apply(Player player) {
        if (collected) {
            return;
        }

        collected = true;

        switch (powerUpType) {
            case Constants.POWERUP_HEALTH:
                player.restoreHealth(Constants.HEALTH_POTION_RESTORE);
                System.out.println("Health restored!");
                break;
            case Constants.POWERUP_SPEED:
                player.activateSpeedBoost(100); // 100 ticks
                System.out.println("Speed boost activated!");
                break;
            case Constants.POWERUP_SHIELD:
                player.activateShield(150); // 150 ticks
                System.out.println("Shield activated!");
                break;
        }
    }

    /**
     * Draws the power-up if not collected.
     * 
     * @param g Graphics context
     */
    public void draw(Graphics g) {
        if (!collected) {
            int pixelX = x * Constants.TILE_SIZE;
            int pixelY = y * Constants.TILE_SIZE;

            g.setColor(Constants.COLOR_POWERUP);
            g.fillOval(pixelX + 7, pixelY + 7, Constants.TILE_SIZE - 14, Constants.TILE_SIZE - 14);

            // Draw symbol based on type
            g.setColor(Constants.COLOR_TEXT);
            switch (powerUpType) {
                case Constants.POWERUP_HEALTH:
                    // Draw + symbol
                    g.fillRect(pixelX + 13, pixelY + 10, 4, 10);
                    g.fillRect(pixelX + 10, pixelY + 13, 10, 4);
                    break;
                case Constants.POWERUP_SPEED:
                    // Draw > symbol
                    g.fillPolygon(
                            new int[] { pixelX + 10, pixelX + 20, pixelX + 10 },
                            new int[] { pixelY + 10, pixelY + 15, pixelY + 20 },
                            3);
                    break;
                case Constants.POWERUP_SHIELD:
                    // Draw shield outline
                    g.drawOval(pixelX + 10, pixelY + 10, 10, 10);
                    break;
            }
        }
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getPowerUpType() {
        return powerUpType;
    }

    public boolean isCollected() {
        return collected;
    }
}
