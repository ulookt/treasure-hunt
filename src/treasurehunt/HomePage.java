/*
 * HomePage.java
 * 
 * Purpose: Main menu screen.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import javax.swing.*;
import java.awt.*;

/**
 * Main menu screen with game options.
 */
public class HomePage extends JPanel {

    private Game game;

    /**
     * Creates the home page.
     * 
     * @param game Game instance
     */
    public HomePage(Game game) {
        this.game = game;
        setPreferredSize(new Dimension(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT));
        setLayout(new BorderLayout());
        initializeComponents();
    }

    /**
     * Initializes UI components.
     */
    private void initializeComponents() {
        // Title panel
        JPanel titlePanel = createTitlePanel();
        add(titlePanel, BorderLayout.NORTH);

        // Button panel
        JPanel buttonPanel = createButtonPanel();
        add(buttonPanel, BorderLayout.CENTER);
    }

    /**
     * Creates the title panel.
     */
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(Constants.COLOR_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(50, 20, 30, 20));

        JLabel titleLabel = new JLabel("TREASURE HUNT");
        titleLabel.setFont(Constants.FONT_TITLE);
        titleLabel.setForeground(Constants.COLOR_TITLE);
        panel.add(titleLabel);

        return panel;
    }

    /**
     * Creates the button panel.
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Constants.COLOR_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 100, 50, 100));

        panel.add(createStyledButton("New Game", () -> game.startGame(1)));
        panel.add(Box.createVerticalStrut(15));
        panel.add(createStyledButton("Load Game", () -> game.showLoadGame()));
        panel.add(Box.createVerticalStrut(15));
        panel.add(createStyledButton("Level Select", () -> game.showLevelSelect()));
        panel.add(Box.createVerticalStrut(15));
        panel.add(createStyledButton("Leaderboard", () -> game.showLeaderboard()));
        panel.add(Box.createVerticalStrut(15));
        panel.add(createStyledButton("Exit", () -> System.exit(0)));

        return panel;
    }

    /**
     * Creates a styled button.
     * 
     * @param text   Button text
     * @param action Action to perform
     * @return Styled button
     */
    private JButton createStyledButton(String text, Runnable action) {
        JButton button = new JButton(text);
        button.setFont(Constants.FONT_BUTTON);
        button.setBackground(Constants.COLOR_BUTTON);
        button.setForeground(Constants.COLOR_TEXT);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(300, 50));
        button.setMaximumSize(new Dimension(300, 50));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);

        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(Constants.COLOR_BUTTON_HOVER);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(Constants.COLOR_BUTTON);
            }
        });

        button.addActionListener(e -> action.run());

        return button;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background gradient
        Graphics2D g2d = (Graphics2D) g;
        GradientPaint gradient = new GradientPaint(
                0, 0, Constants.COLOR_BACKGROUND,
                0, getHeight(), Constants.COLOR_GRASS_DARK);
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, getWidth(), getHeight());
    }
}
