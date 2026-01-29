/*
 * Constants.java
 * 
 * Purpose: Contains all game constants including dimensions, colors, and timing values.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import java.awt.Color;
import java.awt.Font;

/**
 * Game constants and configuration values.
 * All magic numbers and configuration values are centralized here.
 */
public final class Constants {

    // Prevent instantiation
    private Constants() {
    }

    // ===== Window Dimensions =====
    /** Game window width in pixels */
    public static final int WINDOW_WIDTH = 800;
    /** Game window height in pixels (increased to accommodate menu bar) */
    public static final int WINDOW_HEIGHT = 640;
    /** Size of each game tile in pixels */
    public static final int TILE_SIZE = 30;
    /** Number of tiles horizontally */
    public static final int GRID_WIDTH = WINDOW_WIDTH / TILE_SIZE;
    /** Number of tiles vertically */
    public static final int GRID_HEIGHT = WINDOW_HEIGHT / TILE_SIZE;

    // ===== Game Timing =====
    /** Game tick interval in milliseconds */
    public static final int GAME_DELAY = 100;
    /** Timer update interval in milliseconds */
    public static final int TIMER_DELAY = 1000;
    /** Animal movement interval (every N ticks) */
    public static final int ANIMAL_MOVE_INTERVAL = 3;

    // ===== Island Theme Colors =====
    /** Background color - grass green */
    public static final Color COLOR_BACKGROUND = new Color(144, 238, 144);
    /** Darker grass for accents */
    public static final Color COLOR_GRASS_DARK = new Color(107, 142, 35);
    /** Player color - explorer */
    public static final Color COLOR_PLAYER = new Color(139, 69, 19);
    /** Treasure color - gold */
    public static final Color COLOR_TREASURE = new Color(255, 215, 0);
    /** Trap color - dark red */
    public static final Color COLOR_TRAP = new Color(139, 0, 0);
    /** Animal color - brown */
    public static final Color COLOR_ANIMAL = new Color(101, 67, 33);
    /** Power-up color - cyan */
    public static final Color COLOR_POWERUP = new Color(0, 255, 255);
    /** Water color - blue */
    public static final Color COLOR_WATER = new Color(65, 105, 225);
    /** Text color */
    public static final Color COLOR_TEXT = new Color(34, 34, 34);
    /** Button background */
    public static final Color COLOR_BUTTON = new Color(210, 180, 140);
    /** Button hover */
    public static final Color COLOR_BUTTON_HOVER = new Color(244, 164, 96);
    /** Title color */
    public static final Color COLOR_TITLE = new Color(139, 69, 19);
    /** Health bar - full */
    public static final Color COLOR_HEALTH_FULL = new Color(0, 255, 0);
    /** Health bar - low */
    public static final Color COLOR_HEALTH_LOW = new Color(255, 0, 0);

    // ===== Fonts =====
    /** Title font */
    public static final Font FONT_TITLE = new Font("Arial", Font.BOLD, 48);
    /** Button font */
    public static final Font FONT_BUTTON = new Font("Arial", Font.BOLD, 20);
    /** Regular text font */
    public static final Font FONT_TEXT = new Font("Arial", Font.PLAIN, 16);
    /** Score display font */
    public static final Font FONT_SCORE = new Font("Arial", Font.BOLD, 18);
    /** Table header font */
    public static final Font FONT_TABLE_HEADER = new Font("Arial", Font.BOLD, 14);
    /** HUD font */
    public static final Font FONT_HUD = new Font("Arial", Font.BOLD, 16);

    // ===== Game Settings =====
    /** Initial player health (out of 100) */
    public static final int INITIAL_HEALTH = 100;
    /** Maximum player lives */
    public static final int MAX_LIVES = 3;
    /** Number of levels available */
    public static final int TOTAL_LEVELS = 10;
    /** Maximum leaderboard entries to display */
    public static final int LEADERBOARD_SIZE = 10;
    /** Trap damage amount */
    public static final int TRAP_DAMAGE = 25;
    /** Animal damage amount */
    public static final int ANIMAL_DAMAGE = 20;
    /** Health potion restore amount */
    public static final int HEALTH_POTION_RESTORE = 30;
    /** Points per treasure */
    public static final int TREASURE_POINTS = 10;

    // ===== Direction Values =====
    /** Direction: Up */
    public static final int DIR_UP = 0;
    /** Direction: Down */
    public static final int DIR_DOWN = 1;
    /** Direction: Left */
    public static final int DIR_LEFT = 2;
    /** Direction: Right */
    public static final int DIR_RIGHT = 3;

    // ===== Screen Names for CardLayout =====
    /** Home screen identifier */
    public static final String SCREEN_HOME = "HOME";
    /** Level select screen identifier */
    public static final String SCREEN_LEVEL_SELECT = "LEVEL_SELECT";
    /** Load game screen identifier */
    public static final String SCREEN_LOAD_GAME = "LOAD_GAME";
    /** Leaderboard screen identifier */
    public static final String SCREEN_LEADERBOARD = "LEADERBOARD";
    /** Game screen identifier */
    public static final String SCREEN_GAME = "GAME";

    // ===== Database =====
    /** Database file name */
    public static final String DATABASE_NAME = "treasurehunt.db";
    /** Leaderboard table name */
    public static final String TABLE_LEADERBOARD = "LEADERBOARD";
    /** Saved games table name */
    public static final String TABLE_SAVED_GAMES = "SAVED_GAMES";

    // ===== Entity Types =====
    /** Animal type: Bear */
    public static final int ANIMAL_BEAR = 0;
    /** Animal type: Snake */
    public static final int ANIMAL_SNAKE = 1;
    /** Animal type: Wolf */
    public static final int ANIMAL_WOLF = 2;

    /** Power-up type: Health Potion */
    public static final int POWERUP_HEALTH = 0;
    /** Power-up type: Speed Boost */
    public static final int POWERUP_SPEED = 1;
    /** Power-up type: Shield */
    public static final int POWERUP_SHIELD = 2;

    /** Trap type: Spike Pit */
    public static final int TRAP_SPIKE = 0;
    /** Trap type: Falling Rock */
    public static final int TRAP_ROCK = 1;
}
