/*
 * Player.java
 * 
 * Purpose: Represents the player character.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.List;

/**
 * Represents the player character exploring the island.
 */
public class Player {

    private int x;
    private int y;
    private int health;
    private int lives;
    private List<Treasure> inventory;
    private boolean hasShield;
    private int shieldDuration; // Ticks remaining for shield
    private boolean hasSpeedBoost;
    private int speedBoostDuration;

    /**
     * Creates a new player at the specified position.
     * 
     * @param x Initial X position
     * @param y Initial Y position
     */
    public Player(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = Constants.INITIAL_HEALTH;
        this.lives = Constants.MAX_LIVES;
        this.inventory = new ArrayList<>();
        this.hasShield = false;
        this.hasSpeedBoost = false;
        this.shieldDuration = 0;
        this.speedBoostDuration = 0;
    }

    /**
     * Moves the player in the specified direction.
     * 
     * @param direction Direction constant (DIR_UP, DIR_DOWN, DIR_LEFT, DIR_RIGHT)
     */
    public void move(int direction) {
        int newX = x;
        int newY = y;

        switch (direction) {
            case Constants.DIR_UP:
                newY--;
                break;
            case Constants.DIR_DOWN:
                newY++;
                break;
            case Constants.DIR_LEFT:
                newX--;
                break;
            case Constants.DIR_RIGHT:
                newX++;
                break;
        }

        // Check boundaries
        if (newX >= 0 && newX < Constants.GRID_WIDTH && newY >= 0 && newY < Constants.GRID_HEIGHT) {
            x = newX;
            y = newY;
        }
    }

    /**
     * Player takes damage.
     * 
     * @param amount Damage amount
     */
    public void takeDamage(int amount) {
        if (hasShield) {
            System.out.println("Shield protected you!");
            return;
        }

        health -= amount;
        if (health <= 0) {
            health = 0;
            loseLife();
        }
    }

    /**
     * Loses one life and resets health.
     */
    private void loseLife() {
        lives--;
        if (lives > 0) {
            health = Constants.INITIAL_HEALTH;
            System.out.println("Lost a life! Lives remaining: " + lives);
        }
    }

    /**
     * Collects a treasure and adds to inventory.
     * 
     * @param treasure The treasure to collect
     */
    public void collectTreasure(Treasure treasure) {
        inventory.add(treasure);
        treasure.collect();
    }

    /**
     * Restores health.
     * 
     * @param amount Amount to restore
     */
    public void restoreHealth(int amount) {
        health = Math.min(health + amount, Constants.INITIAL_HEALTH);
    }

    /**
     * Activates shield power-up.
     * 
     * @param duration Duration in ticks
     */
    public void activateShield(int duration) {
        hasShield = true;
        shieldDuration = duration;
    }

    /**
     * Activates speed boost power-up.
     * 
     * @param duration Duration in ticks
     */
    public void activateSpeedBoost(int duration) {
        hasSpeedBoost = true;
        speedBoostDuration = duration;
    }

    /**
     * Updates power-up durations each tick.
     */
    public void updatePowerUps() {
        if (hasShield) {
            shieldDuration--;
            if (shieldDuration <= 0) {
                hasShield = false;
                shieldDuration = 0;
            }
        }
        if (hasSpeedBoost) {
            speedBoostDuration--;
            if (speedBoostDuration <= 0) {
                hasSpeedBoost = false;
                speedBoostDuration = 0;
            }
        }
    }

    /**
     * Checks if player is alive.
     * 
     * @return true if player has lives remaining
     */
    public boolean isAlive() {
        return lives > 0;
    }

    /**
     * Checks if player is at specified position.
     * 
     * @param checkX X coordinate
     * @param checkY Y coordinate
     * @return true if player is at position
     */
    public boolean isAt(int checkX, int checkY) {
        return x == checkX && y == checkY;
    }

    /**
     * Resets player to initial state.
     * 
     * @param startX Starting X position
     * @param startY Starting Y position
     */
    public void reset(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.health = Constants.INITIAL_HEALTH;
        this.lives = Constants.MAX_LIVES;
        this.inventory.clear();
        this.hasShield = false;
        this.hasSpeedBoost = false;
        this.shieldDuration = 0;
        this.speedBoostDuration = 0;
    }

    /**
     * Draws the player.
     * 
     * @param g Graphics context
     */
    public void draw(Graphics g) {
        int pixelX = x * Constants.TILE_SIZE;
        int pixelY = y * Constants.TILE_SIZE;

        // Draw player
        g.setColor(Constants.COLOR_PLAYER);
        g.fillRect(pixelX + 3, pixelY + 3, Constants.TILE_SIZE - 6, Constants.TILE_SIZE - 6);

        // Draw shield if active
        if (hasShield) {
            g.setColor(new Color(0, 255, 255, 128));
            g.fillOval(pixelX, pixelY, Constants.TILE_SIZE, Constants.TILE_SIZE);
        }

        // Draw speed boost indicator
        if (hasSpeedBoost) {
            g.setColor(Color.YELLOW);
            g.drawOval(pixelX + 1, pixelY + 1, Constants.TILE_SIZE - 2, Constants.TILE_SIZE - 2);
        }
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHealth() {
        return health;
    }

    public int getLives() {
        return lives;
    }

    public List<Treasure> getInventory() {
        return inventory;
    }

    public int getTreasureCount() {
        return inventory.size();
    }

    public boolean hasShield() {
        return hasShield;
    }

    public boolean hasSpeedBoost() {
        return hasSpeedBoost;
    }

    // Setters for loading saved games
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setLives(int lives) {
        this.lives = lives;
    }
}
