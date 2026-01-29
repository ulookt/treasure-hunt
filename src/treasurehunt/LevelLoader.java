/*
 * LevelLoader.java
 * 
 * Purpose: Generates procedural levels with increasing difficulty.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Generates and caches game levels.
 */
public class LevelLoader {

    private Map<Integer, Level> levels;
    private Random random;

    /**
     * Creates a new LevelLoader.
     */
    public LevelLoader() {
        this.levels = new HashMap<>();
        this.random = new Random();
        generateAllLevels();
    }

    /**
     * Loads a specific level.
     * 
     * @param levelNumber Level number (1-10)
     * @return The level
     */
    public Level loadLevel(int levelNumber) {
        if (levelNumber < 1 || levelNumber > Constants.TOTAL_LEVELS) {
            levelNumber = 1;
        }
        return levels.get(levelNumber);
    }

    /**
     * Generates all 10 levels.
     */
    private void generateAllLevels() {
        for (int i = 1; i <= Constants.TOTAL_LEVELS; i++) {
            levels.put(i, generateLevel(i));
        }
    }

    /**
     * Generates a single level based on level number.
     * 
     * @param levelNumber Level number
     * @return Generated level
     */
    private Level generateLevel(int levelNumber) {
        Level level = new Level(levelNumber);

        // Starting position (center)
        level.setStartPosition(Constants.GRID_WIDTH / 2, Constants.GRID_HEIGHT / 2);

        // Difficulty scaling
        int treasureCount = Math.max(5, 10 - levelNumber); // 10 at level 1, 5 at level 6+
        int trapCount = levelNumber + 2; // 3 at level 1, 12 at level 10
        int animalCount = Math.min(5, levelNumber / 2 + 1); // 1-2 at level 1, 5 at level 10
        int powerUpCount = Math.max(1, 4 - levelNumber / 3); // 4 at level 1, 1 at level 9+

        // Track used positions to prevent duplicates
        java.util.Set<String> usedPositions = new java.util.HashSet<>();
        String startPos = level.getStartX() + "," + level.getStartY();
        usedPositions.add(startPos);

        // Add treasures (ensure unique positions)
        int treasuresAdded = 0;
        int maxAttempts = treasureCount * 20; // Prevent infinite loop
        int attempts = 0;

        while (treasuresAdded < treasureCount && attempts < maxAttempts) {
            int x = random.nextInt(Constants.GRID_WIDTH);
            int y = random.nextInt(Constants.GRID_HEIGHT);
            String posKey = x + "," + y;

            if (!usedPositions.contains(posKey) && !isNearStart(x, y, level.getStartX(), level.getStartY(), 3)) {
                level.addTreasure(x, y);
                usedPositions.add(posKey);
                treasuresAdded++;
            }
            attempts++;
        }

        // Add traps (ensure unique positions)
        int trapsAdded = 0;
        attempts = 0;
        while (trapsAdded < trapCount && attempts < maxAttempts) {
            int x = random.nextInt(Constants.GRID_WIDTH);
            int y = random.nextInt(Constants.GRID_HEIGHT);
            String posKey = x + "," + y;

            if (!usedPositions.contains(posKey) && !isNearStart(x, y, level.getStartX(), level.getStartY(), 2)) {
                level.addTrap(x, y, random.nextInt(2));
                usedPositions.add(posKey);
                trapsAdded++;
            }
            attempts++;
        }

        // Add animals (ensure unique positions)
        int animalsAdded = 0;
        attempts = 0;
        while (animalsAdded < animalCount && attempts < maxAttempts) {
            int x = random.nextInt(Constants.GRID_WIDTH);
            int y = random.nextInt(Constants.GRID_HEIGHT);
            String posKey = x + "," + y;

            if (!usedPositions.contains(posKey) && !isNearStart(x, y, level.getStartX(), level.getStartY(), 4)) {
                int animalType;
                if (levelNumber <= 3) {
                    animalType = Constants.ANIMAL_BEAR; // Slow
                } else if (levelNumber <= 6) {
                    animalType = animalsAdded % 2 == 0 ? Constants.ANIMAL_BEAR : Constants.ANIMAL_WOLF;
                } else {
                    // Mix of all types, more snakes at higher levels
                    animalType = animalsAdded % 3;
                }
                level.addAnimal(x, y, animalType);
                usedPositions.add(posKey);
                animalsAdded++;
            }
            attempts++;
        }

        // Add power-ups (ensure unique positions)
        int powerUpsAdded = 0;
        attempts = 0;
        while (powerUpsAdded < powerUpCount && attempts < maxAttempts) {
            int x = random.nextInt(Constants.GRID_WIDTH);
            int y = random.nextInt(Constants.GRID_HEIGHT);
            String posKey = x + "," + y;

            if (!usedPositions.contains(posKey) && !isNearStart(x, y, level.getStartX(), level.getStartY(), 2)) {
                // Randomly choose power-up type
                int powerUpType = random.nextInt(3);
                level.addPowerUp(x, y, powerUpType);
                usedPositions.add(posKey);
                powerUpsAdded++;
            }
            attempts++;
        }

        return level;
    }

    /**
     * Checks if position is near the starting point.
     * 
     * @param x       X coordinate
     * @param y       Y coordinate
     * @param startX  Start X
     * @param startY  Start Y
     * @param minDist Minimum distance
     * @return true if too close
     */
    private boolean isNearStart(int x, int y, int startX, int startY, int minDist) {
        int dx = Math.abs(x - startX);
        int dy = Math.abs(y - startY);
        return dx < minDist && dy < minDist;
    }

    /**
     * Gets the number of treasures in a level.
     * 
     * @param levelNumber Level number
     * @return Treasure count
     */
    public int getTreasureCount(int levelNumber) {
        Level level = loadLevel(levelNumber);
        return level.getTreasures().size();
    }
}
