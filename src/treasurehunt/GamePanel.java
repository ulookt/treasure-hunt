/*
 * GamePanel.java
 * 
 * Purpose: Main game canvas with game loop and rendering.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main game panel where gameplay occurs.
 */
public class GamePanel extends JPanel implements ActionListener {

    private Game game;
    private Player player;
    private Level currentLevel;
    private CollisionDetector collisionDetector;
    private InputHandler inputHandler;
    private GameTimer gameTimer;
    private Timer gameLoop;
    private LevelLoader levelLoader;
    private SaveGameRepository saveGameRepository;

    private int levelNumber;
    private boolean running;
    private boolean paused;

    /**
     * Creates the game panel.
     * 
     * @param game Game instance
     */
    public GamePanel(Game game) {
        this.game = game;
        this.collisionDetector = new CollisionDetector();
        this.inputHandler = new InputHandler();
        this.gameTimer = new GameTimer();
        this.levelLoader = new LevelLoader();
        this.saveGameRepository = new SaveGameRepository();
        this.running = false;
        this.paused = false;

        setPreferredSize(new Dimension(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT));
        setBackground(Constants.COLOR_BACKGROUND);
        setFocusable(true);
        addKeyListener(inputHandler);
        inputHandler.setGamePanel(this);

        gameLoop = new Timer(Constants.GAME_DELAY, this);
    }

    /**
     * Starts a game at the specified level.
     * 
     * @param level Level number
     */
    public void startGame(int level) {
        this.levelNumber = level;
        currentLevel = levelLoader.loadLevel(level);

        // Create new player at starting position
        player = new Player(currentLevel.getStartX(), currentLevel.getStartY());
        inputHandler.setPlayer(player);

        // Start timer and game loop
        gameTimer.start();
        running = true;
        paused = false;
        gameLoop.start();

        requestFocusInWindow();
    }

    /**
     * Loads a saved game.
     * 
     * @param savedGame The saved game data
     */
    public void loadSavedGame(SaveGameRepository.SavedGameEntry savedGame) {
        this.levelNumber = savedGame.getLevelNumber();
        currentLevel = levelLoader.loadLevel(levelNumber);

        // Create player with saved state
        player = new Player(savedGame.getPlayerX(), savedGame.getPlayerY());
        player.setHealth(savedGame.getHealth());
        player.setLives(savedGame.getLives());
        inputHandler.setPlayer(player);

        // Mark already collected treasures
        String[] positions = savedGame.getCollectedTreasurePositions().split(";");
        for (String pos : positions) {
            if (pos.isEmpty())
                continue;
            String[] coords = pos.split(",");
            int x = Integer.parseInt(coords[0]);
            int y = Integer.parseInt(coords[1]);

            for (Treasure treasure : currentLevel.getTreasures()) {
                if (treasure.isAt(x, y)) {
                    treasure.collect();
                    player.collectTreasure(treasure);
                }
            }
        }

        // Start timer and game loop
        gameTimer.start();
        running = true;
        paused = false;
        gameLoop.start();

        requestFocusInWindow();
    }

    /**
     * Stops the game.
     */
    public void stopGame() {
        running = false;
        gameLoop.stop();
        gameTimer.stop();
    }

    /**
     * Pauses the game.
     */
    public void pauseGame() {
        if (running && !paused) {
            paused = true;
            gameTimer.pause();
        }
    }

    /**
     * Resumes the game.
     */
    public void resumeGame() {
        if (running && paused) {
            paused = false;
            gameTimer.resume();
            requestFocusInWindow();
        }
    }

    /**
     * Saves the current game.
     */
    public void saveGame() {
        String playerName = JOptionPane.showInputDialog(this, "Enter your name:",
                "Save Game", JOptionPane.PLAIN_MESSAGE);

        if (playerName != null && !playerName.trim().isEmpty()) {
            // Build collected treasure positions string
            StringBuilder collectedPositions = new StringBuilder();
            for (Treasure treasure : player.getInventory()) {
                if (collectedPositions.length() > 0) {
                    collectedPositions.append(";");
                }
                collectedPositions.append(treasure.getX()).append(",").append(treasure.getY());
            }

            boolean success = saveGameRepository.saveGame(
                    playerName,
                    levelNumber,
                    player.getX(),
                    player.getY(),
                    player.getHealth(),
                    player.getLives(),
                    player.getTreasureCount(),
                    gameTimer.getElapsedSeconds(),
                    collectedPositions.toString());

            if (success) {
                JOptionPane.showMessageDialog(this, "Game saved successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save game.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Toggles the inventory dialog.
     */
    public void toggleInventory() {
        if (running) {
            pauseGame();
            InventoryDialog dialog = new InventoryDialog(game.getFrame(), player);
            dialog.setVisible(true);
            resumeGame();
        }
    }

    /**
     * Checks if game is running.
     */
    public boolean isRunning() {
        return running;
    }

    /**
     * Checks if game is paused.
     */
    public boolean isPaused() {
        return paused;
    }

    /**
     * Game loop - called every GAME_DELAY milliseconds.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!running || paused) {
            return;
        }

        // Update animals
        for (Animal animal : currentLevel.getAnimals()) {
            animal.move();
        }

        // Update player power-ups
        player.updatePowerUps();

        // Check collisions
        checkCollisions();

        // Check win condition
        checkWinCondition();

        // Repaint
        repaint();
    }

    /**
     * Checks for collisions.
     */
    private void checkCollisions() {
        // Treasure collision
        Treasure treasure = collisionDetector.checkTreasureCollision(player, currentLevel.getTreasures());
        if (treasure != null) {
            player.collectTreasure(treasure);
            System.out.println("Treasure collected! Total: " + player.getTreasureCount());
        }

        // Trap collision
        Trap trap = collisionDetector.checkTrapCollision(player, currentLevel.getTraps());
        if (trap != null && !trap.isTriggered()) {
            int damage = trap.trigger();
            player.takeDamage(damage);
            System.out.println("Hit trap! Health: " + player.getHealth());
            checkGameOver();
        }

        // Animal collision
        Animal animal = collisionDetector.checkAnimalCollision(player, currentLevel.getAnimals());
        if (animal != null) {
            player.takeDamage(animal.getDamage());
            System.out.println("Hit by animal! Health: " + player.getHealth());
            checkGameOver();
        }

        // Power-up collision
        PowerUp powerUp = collisionDetector.checkPowerUpCollision(player, currentLevel.getPowerUps());
        if (powerUp != null) {
            powerUp.apply(player);
        }
    }

    /**
     * Checks if player won (all treasures collected).
     */
    private void checkWinCondition() {
        int totalTreasures = currentLevel.getTreasures().size();
        int collectedTreasures = player.getTreasureCount();

        if (collectedTreasures >= totalTreasures) {
            // Capture the time BEFORE stopping
            final int finalTime = gameTimer.getElapsedSeconds();
            final int finalTreasures = player.getTreasureCount();
            final int finalLevel = levelNumber;

            stopGame();
            SwingUtilities.invokeLater(() -> {
                GameOverDialog dialog = new GameOverDialog(
                        game.getFrame(),
                        game,
                        finalTreasures,
                        finalTime, // Use captured time
                        finalLevel,
                        true // victory
                );
                dialog.setVisible(true);
            });
        }
    }

    /**
     * Checks if game is over (player dead).
     */
    private void checkGameOver() {
        if (!player.isAlive()) {
            // Capture the time BEFORE stopping
            final int finalTime = gameTimer.getElapsedSeconds();
            final int finalTreasures = player.getTreasureCount();
            final int finalLevel = levelNumber;

            stopGame();
            SwingUtilities.invokeLater(() -> {
                GameOverDialog dialog = new GameOverDialog(
                        game.getFrame(),
                        game,
                        finalTreasures,
                        finalTime, // Use captured time
                        finalLevel,
                        false // not victory
                );
                dialog.setVisible(true);
            });
        }
    }

    /**
     * Paints the game.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        if (!running || player == null) {
            // Show message
            g2d.setColor(Constants.COLOR_TEXT);
            g2d.setFont(Constants.FONT_TITLE.deriveFont(24f));
            String msg = "Press WASD to move";
            FontMetrics fm = g2d.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(msg)) / 2;
            int y = getHeight() / 2;
            g2d.drawString(msg, x, y);
            return;
        }

        // Draw grid
        drawGrid(g2d);

        // Draw entities
        for (Trap trap : currentLevel.getTraps()) {
            trap.draw(g2d);
        }

        for (PowerUp powerUp : currentLevel.getPowerUps()) {
            powerUp.draw(g2d);
        }

        for (Treasure treasure : currentLevel.getTreasures()) {
            treasure.draw(g2d);
        }

        for (Animal animal : currentLevel.getAnimals()) {
            animal.draw(g2d);
        }

        player.draw(g2d);

        // Draw HUD
        drawHUD(g2d);

        // Draw pause overlay
        if (paused) {
            drawPauseOverlay(g2d);
        }
    }

    /**
     * Draws the grid.
     */
    private void drawGrid(Graphics2D g2d) {
        g2d.setColor(Constants.COLOR_GRASS_DARK);
        for (int x = 0; x < Constants.GRID_WIDTH; x++) {
            for (int y = 0; y < Constants.GRID_HEIGHT; y++) {
                if ((x + y) % 2 == 0) {
                    g2d.fillRect(x * Constants.TILE_SIZE, y * Constants.TILE_SIZE,
                            Constants.TILE_SIZE, Constants.TILE_SIZE);
                }
            }
        }
    }

    /**
     * Draws the HUD.
     */
    private void drawHUD(Graphics2D g2d) {
        g2d.setFont(Constants.FONT_HUD);
        g2d.setColor(Color.WHITE);

        // Health bar
        int healthBarX = 10;
        int healthBarY = 10;
        int healthBarWidth = 200;
        int healthBarHeight = 20;

        g2d.setColor(Color.DARK_GRAY);
        g2d.fillRect(healthBarX, healthBarY, healthBarWidth, healthBarHeight);

        int healthWidth = (int) ((player.getHealth() / (double) Constants.INITIAL_HEALTH) * healthBarWidth);
        Color healthColor = player.getHealth() > 50 ? Constants.COLOR_HEALTH_FULL : Constants.COLOR_HEALTH_LOW;
        g2d.setColor(healthColor);
        g2d.fillRect(healthBarX, healthBarY, healthWidth, healthBarHeight);

        g2d.setColor(Color.WHITE);
        g2d.drawRect(healthBarX, healthBarY, healthBarWidth, healthBarHeight);
        g2d.drawString("Health: " + player.getHealth(), healthBarX + 5, healthBarY + 15);

        // Lives
        g2d.drawString("Lives: " + player.getLives(), healthBarX + 220, healthBarY + 15);

        // Treasures
        g2d.setColor(Constants.COLOR_TREASURE);
        g2d.drawString("Treasures: " + player.getTreasureCount() + "/" + currentLevel.getTreasures().size(),
                healthBarX, healthBarY + 40);

        // Timer
        g2d.setColor(Color.WHITE);
        g2d.drawString("Time: " + gameTimer.getFormattedTime(), healthBarX, healthBarY + 60);

        // Level
        g2d.drawString("Level: " + levelNumber, healthBarX, healthBarY + 80);

        // Controls hint
        g2d.setFont(Constants.FONT_TEXT.deriveFont(12f));
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.drawString("WASD: Move | I: Inventory | ESC: Pause | Menu: Save/Quit", healthBarX, getHeight() - 10);
    }

    /**
     * Draws pause overlay.
     */
    private void drawPauseOverlay(Graphics2D g2d) {
        g2d.setColor(new Color(0, 0, 0, 128));
        g2d.fillRect(0, 0, getWidth(), getHeight());

        g2d.setColor(Color.WHITE);
        g2d.setFont(Constants.FONT_TITLE);
        String msg = "PAUSED";
        FontMetrics fm = g2d.getFontMetrics();
        int x = (getWidth() - fm.stringWidth(msg)) / 2;
        int y = getHeight() / 2;
        g2d.drawString(msg, x, y);
    }
}
