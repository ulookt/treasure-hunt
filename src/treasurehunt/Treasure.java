/*
 * Treasure.java
 * 
 * Purpose: Represents a treasure chest in the game.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.awt.Graphics;

/**
 * Represents a collectible treasure chest.
 */
public class Treasure {

    private int x;
    private int y;
    private boolean collected;
    private int points;

    /**
     * Creates a new treasure at the specified position.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    public Treasure(int x, int y) {
        this.x = x;
        this.y = y;
        this.collected = false;
        this.points = Constants.TREASURE_POINTS;
    }

    /**
     * Creates a treasure with custom point value.
     * 
     * @param x      X coordinate
     * @param y      Y coordinate
     * @param points Point value
     */
    public Treasure(int x, int y, int points) {
        this.x = x;
        this.y = y;
        this.collected = false;
        this.points = points;
    }

    /**
     * Checks if treasure is at specified position.
     * 
     * @param checkX X coordinate
     * @param checkY Y coordinate
     * @return true if treasure is at position
     */
    public boolean isAt(int checkX, int checkY) {
        return x == checkX && y == checkY;
    }

    /**
     * Marks treasure as collected.
     */
    public void collect() {
        collected = true;
    }

    /**
     * Draws the treasure if not collected.
     * 
     * @param g Graphics context
     */
    public void draw(Graphics g) {
        if (!collected) {
            int pixelX = x * Constants.TILE_SIZE;
            int pixelY = y * Constants.TILE_SIZE;

            // Draw treasure chest (gold box)
            g.setColor(Constants.COLOR_TREASURE);
            g.fillRect(pixelX + 5, pixelY + 5, Constants.TILE_SIZE - 10, Constants.TILE_SIZE - 10);

            // Draw chest details
            g.setColor(Constants.COLOR_TEXT);
            g.drawRect(pixelX + 5, pixelY + 5, Constants.TILE_SIZE - 10, Constants.TILE_SIZE - 10);
        }
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public boolean isCollected() {
        return collected;
    }

    public int getPoints() {
        return points;
    }
}
