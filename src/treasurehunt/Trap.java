/*
 * Trap.java
 * 
 * Purpose: Represents a dangerous trap on the island.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.awt.Graphics;

/**
 * Represents a trap that damages the player.
 */
public class Trap {

    private int x;
    private int y;
    private int damage;
    private int trapType;
    private boolean triggered;

    /**
     * Creates a new trap at the specified position.
     * 
     * @param x        X coordinate
     * @param y        Y coordinate
     * @param trapType Type of trap (TRAP_SPIKE or TRAP_ROCK)
     */
    public Trap(int x, int y, int trapType) {
        this.x = x;
        this.y = y;
        this.trapType = trapType;
        this.damage = Constants.TRAP_DAMAGE;
        this.triggered = false;
    }

    /**
     * Checks if trap is at specified position.
     * 
     * @param checkX X coordinate
     * @param checkY Y coordinate
     * @return true if trap is at position
     */
    public boolean isAt(int checkX, int checkY) {
        return x == checkX && y == checkY;
    }

    /**
     * Triggers the trap.
     * 
     * @return damage amount
     */
    public int trigger() {
        triggered = true;
        return damage;
    }

    /**
     * Draws the trap.
     * 
     * @param g Graphics context
     */
    public void draw(Graphics g) {
        int pixelX = x * Constants.TILE_SIZE;
        int pixelY = y * Constants.TILE_SIZE;

        if (triggered) {
            // Show triggered trap (red)
            g.setColor(Constants.COLOR_TRAP);
            g.fillRect(pixelX + 2, pixelY + 2, Constants.TILE_SIZE - 4, Constants.TILE_SIZE - 4);
        } else {
            // Hidden trap (slightly darker grass)
            g.setColor(Constants.COLOR_GRASS_DARK);
            g.fillRect(pixelX + 8, pixelY + 8, Constants.TILE_SIZE - 16, Constants.TILE_SIZE - 16);
        }
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getDamage() {
        return damage;
    }

    public int getTrapType() {
        return trapType;
    }

    public boolean isTriggered() {
        return triggered;
    }
}
