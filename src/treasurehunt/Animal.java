/*
 * Animal.java
 * 
 * Purpose: Represents a wild animal enemy.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

/**
 * Represents a wild animal that moves around and can hurt the player.
 */
public class Animal {

    private int x;
    private int y;
    private int direction;
    private int animalType;
    private int damage;
    private Random random;
    private int moveCounter; // Counter for movement timing

    /**
     * Creates a new animal at the specified position.
     * 
     * @param x          X coordinate
     * @param y          Y coordinate
     * @param animalType Type of animal
     */
    public Animal(int x, int y, int animalType) {
        this.x = x;
        this.y = y;
        this.animalType = animalType;
        this.damage = Constants.ANIMAL_DAMAGE;
        this.random = new Random();
        this.direction = random.nextInt(4);
        this.moveCounter = 0;
    }

    /**
     * Moves the animal based on AI pattern.
     */
    public void move() {
        moveCounter++;

        // Only move every N ticks based on animal type
        int moveInterval = getMovementSpeed();
        if (moveCounter < moveInterval) {
            return;
        }
        moveCounter = 0;

        // Randomly change direction (10% chance)
        if (random.nextDouble() < 0.1) {
            changeDirection();
        }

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

        // Check boundaries - change direction if hitting wall
        if (newX < 0 || newX >= Constants.GRID_WIDTH ||
                newY < 0 || newY >= Constants.GRID_HEIGHT) {
            changeDirection();
        } else {
            x = newX;
            y = newY;
        }
    }

    /**
     * Changes animal's direction randomly.
     */
    public void changeDirection() {
        direction = random.nextInt(4);
    }

    /**
     * Gets movement speed based on animal type.
     * 
     * @return Number of ticks between moves
     */
    private int getMovementSpeed() {
        switch (animalType) {
            case Constants.ANIMAL_SNAKE:
                return 2; // Fastest
            case Constants.ANIMAL_WOLF:
                return 3; // Medium
            case Constants.ANIMAL_BEAR:
                return 4; // Slowest
            default:
                return 3;
        }
    }

    /**
     * Gets color based on animal type.
     * 
     * @return Color for this animal
     */
    private Color getAnimalColor() {
        switch (animalType) {
            case Constants.ANIMAL_BEAR:
                return new Color(101, 67, 33); // Brown
            case Constants.ANIMAL_SNAKE:
                return new Color(0, 128, 0); // Dark green
            case Constants.ANIMAL_WOLF:
                return new Color(128, 128, 128); // Gray
            default:
                return Constants.COLOR_ANIMAL;
        }
    }

    /**
     * Checks if animal is at specified position.
     * 
     * @param checkX X coordinate
     * @param checkY Y coordinate
     * @return true if animal is at position
     */
    public boolean isAt(int checkX, int checkY) {
        return x == checkX && y == checkY;
    }

    /**
     * Draws the animal.
     * 
     * @param g Graphics context
     */
    public void draw(Graphics g) {
        int pixelX = x * Constants.TILE_SIZE;
        int pixelY = y * Constants.TILE_SIZE;

        g.setColor(getAnimalColor());
        g.fillOval(pixelX + 2, pixelY + 2, Constants.TILE_SIZE - 4, Constants.TILE_SIZE - 4);

        // Draw eyes
        g.setColor(Color.WHITE);
        g.fillOval(pixelX + 8, pixelY + 8, 5, 5);
        g.fillOval(pixelX + 17, pixelY + 8, 5, 5);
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

    public int getAnimalType() {
        return animalType;
    }
}
