/*
 * CollisionDetector.java
 * 
 * Purpose: Handles all collision detection logic.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.util.List;

/**
 * Detects collisions between game entities.
 */
public class CollisionDetector {

    /**
     * Creates a new CollisionDetector.
     */
    public CollisionDetector() {
    }

    /**
     * Checks for treasure collision.
     * 
     * @param player    The player
     * @param treasures List of treasures
     * @return The collected treasure or null
     */
    public Treasure checkTreasureCollision(Player player, List<Treasure> treasures) {
        for (Treasure treasure : treasures) {
            if (!treasure.isCollected() && treasure.isAt(player.getX(), player.getY())) {
                return treasure;
            }
        }
        return null;
    }

    /**
     * Checks for trap collision.
     * 
     * @param player The player
     * @param traps  List of traps
     * @return The triggered trap or null
     */
    public Trap checkTrapCollision(Player player, List<Trap> traps) {
        for (Trap trap : traps) {
            if (trap.isAt(player.getX(), player.getY())) {
                return trap;
            }
        }
        return null;
    }

    /**
     * Checks for animal collision.
     * 
     * @param player  The player
     * @param animals List of animals
     * @return The colliding animal or null
     */
    public Animal checkAnimalCollision(Player player, List<Animal> animals) {
        for (Animal animal : animals) {
            if (animal.isAt(player.getX(), player.getY())) {
                return animal;
            }
        }
        return null;
    }

    /**
     * Checks for power-up collision.
     * 
     * @param player   The player
     * @param powerUps List of power-ups
     * @return The collected power-up or null
     */
    public PowerUp checkPowerUpCollision(Player player, List<PowerUp> powerUps) {
        for (PowerUp powerUp : powerUps) {
            if (!powerUp.isCollected() && powerUp.isAt(player.getX(), player.getY())) {
                return powerUp;
            }
        }
        return null;
    }

    /**
     * Checks if player is hitting a wall.
     * 
     * @param player The player
     * @return true if hitting wall
     */
    public boolean checkWallCollision(Player player) {
        int x = player.getX();
        int y = player.getY();
        return x < 0 || x >= Constants.GRID_WIDTH || y < 0 || y >= Constants.GRID_HEIGHT;
    }
}
