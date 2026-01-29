/*
 * Level.java
 * 
 * Purpose: Data structure representing a game level.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.util.ArrayList;
import java.util.List;

/**
 * Represents a single level with its entities.
 */
public class Level {

    private int levelNumber;
    private List<Treasure> treasures;
    private List<Trap> traps;
    private List<Animal> animals;
    private List<PowerUp> powerUps;
    private int startX;
    private int startY;

    /**
     * Creates a new level.
     * 
     * @param levelNumber The level number
     */
    public Level(int levelNumber) {
        this.levelNumber = levelNumber;
        this.treasures = new ArrayList<>();
        this.traps = new ArrayList<>();
        this.animals = new ArrayList<>();
        this.powerUps = new ArrayList<>();
        this.startX = Constants.GRID_WIDTH / 2;
        this.startY = Constants.GRID_HEIGHT / 2;
    }

    /**
     * Adds a treasure to the level.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    public void addTreasure(int x, int y) {
        treasures.add(new Treasure(x, y));
    }

    /**
     * Adds a treasure with custom points.
     * 
     * @param x      X coordinate
     * @param y      Y coordinate
     * @param points Point value
     */
    public void addTreasure(int x, int y, int points) {
        treasures.add(new Treasure(x, y, points));
    }

    /**
     * Adds a trap to the level.
     * 
     * @param x        X coordinate
     * @param y        Y coordinate
     * @param trapType Trap type
     */
    public void addTrap(int x, int y, int trapType) {
        traps.add(new Trap(x, y, trapType));
    }

    /**
     * Adds an animal to the level.
     * 
     * @param x          X coordinate
     * @param y          Y coordinate
     * @param animalType Animal type
     */
    public void addAnimal(int x, int y, int animalType) {
        animals.add(new Animal(x, y, animalType));
    }

    /**
     * Adds a power-up to the level.
     * 
     * @param x           X coordinate
     * @param y           Y coordinate
     * @param powerUpType Power-up type
     */
    public void addPowerUp(int x, int y, int powerUpType) {
        powerUps.add(new PowerUp(x, y, powerUpType));
    }

    /**
     * Sets the starting position for the player.
     * 
     * @param x X coordinate
     * @param y Y coordinate
     */
    public void setStartPosition(int x, int y) {
        this.startX = x;
        this.startY = y;
    }

    // Getters
    public int getLevelNumber() {
        return levelNumber;
    }

    public List<Treasure> getTreasures() {
        return treasures;
    }

    public List<Trap> getTraps() {
        return traps;
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public List<PowerUp> getPowerUps() {
        return powerUps;
    }

    public int getStartX() {
        return startX;
    }

    public int getStartY() {
        return startY;
    }
}
