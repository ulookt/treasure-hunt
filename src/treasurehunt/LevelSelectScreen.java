/*
 * LevelSelectScreen.java
 * 
 * Purpose: Screen for selecting game level.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import javax.swing.*;
import java.awt.*;

/**
 * Screen showing level selection grid.
 */
public class LevelSelectScreen extends JPanel {

    private Game game;

    /**
     * Creates the level select screen.
     * 
     * @param game Game instance
     */
    public LevelSelectScreen(Game game) {
        this.game = game;
        setPreferredSize(new Dimension(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT));
        setBackground(Constants.COLOR_BACKGROUND);
        setLayout(new BorderLayout());
        initializeComponents();
    }

    /**
     * Initializes UI components.
     */
    private void initializeComponents() {
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(Constants.COLOR_BACKGROUND);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));
        JLabel titleLabel = new JLabel("SELECT LEVEL");
        titleLabel.setFont(Constants.FONT_TITLE.deriveFont(36f));
        titleLabel.setForeground(Constants.COLOR_TITLE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Level grid
        JPanel levelGrid = createLevelGrid();
        add(levelGrid, BorderLayout.CENTER);

        // Back button
        JPanel bottomPanel = new JPanel();
        bottomPanel.setBackground(Constants.COLOR_BACKGROUND);
        JButton backButton = new JButton("Back");
        backButton.setFont(Constants.FONT_BUTTON);
        backButton.addActionListener(e -> game.showHome());
        bottomPanel.add(backButton);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    /**
     * Creates the level selection grid.
     */
    private JPanel createLevelGrid() {
        JPanel panel = new JPanel(new GridLayout(2, 5, 20, 20));
        panel.setBackground(Constants.COLOR_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        for (int i = 1; i <= Constants.TOTAL_LEVELS; i++) {
            panel.add(createLevelButton(i));
        }

        return panel;
    }

    /**
     * Creates a button for a specific level.
     * 
     * @param level Level number
     * @return Level button
     */
    private JButton createLevelButton(int level) {
        JButton button = new JButton("Level " + level);
        button.setFont(Constants.FONT_BUTTON);

        // Color based on difficulty
        Color buttonColor;
        if (level <= 3) {
            buttonColor = new Color(144, 238, 144); // Green - Easy
        } else if (level <= 6) {
            buttonColor = new Color(255, 200, 100); // Orange - Medium
        } else {
            buttonColor = new Color(255, 150, 150); // Red - Hard
        }

        button.setBackground(buttonColor);
        button.setForeground(Constants.COLOR_TEXT);
        button.setFocusPainted(false);

        int levelNum = level;
        button.addActionListener(e -> game.startGame(levelNum));

        return button;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        GradientPaint gradient = new GradientPaint(
                0, 0, Constants.COLOR_BACKGROUND,
                0, getHeight(), Constants.COLOR_GRASS_DARK);
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, getWidth(), getHeight());
    }
}
