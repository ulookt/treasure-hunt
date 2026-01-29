/*
 * GameOverDialog.java
 * 
 * Purpose: Dialog shown when game ends.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog displayed when game ends (win or lose).
 */
public class GameOverDialog extends JDialog {

    private Game game;
    private int treasuresCollected;
    private int timeSeconds;
    private int levelNumber;
    private boolean victory;
    private JTextField nameField;
    private ScoreRepository scoreRepository;

    /**
     * Creates a game over dialog.
     * 
     * @param parent             Parent frame
     * @param game               Game instance
     * @param treasuresCollected Number of treasures collected
     * @param timeSeconds        Time in seconds
     * @param levelNumber        Level number
     * @param victory            true if player won
     */
    public GameOverDialog(JFrame parent, Game game, int treasuresCollected,
            int timeSeconds, int levelNumber, boolean victory) {
        super(parent, victory ? "Victory!" : "Game Over", true);
        this.game = game;
        this.treasuresCollected = treasuresCollected;
        this.timeSeconds = timeSeconds;
        this.levelNumber = levelNumber;
        this.victory = victory;
        this.scoreRepository = new ScoreRepository();

        setSize(400, 350);
        setLocationRelativeTo(parent);
        setResizable(false);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);

        initializeComponents();
    }

    /**
     * Initializes dialog components.
     */
    private void initializeComponents() {
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(Constants.COLOR_BACKGROUND);

        // Title panel
        JPanel titlePanel = createTitlePanel();
        add(titlePanel, BorderLayout.NORTH);

        // Info panel
        JPanel infoPanel = createInfoPanel();
        add(infoPanel, BorderLayout.CENTER);

        // Input panel
        JPanel inputPanel = createInputPanel();
        add(inputPanel, BorderLayout.SOUTH);
    }

    /**
     * Creates the title panel.
     */
    private JPanel createTitlePanel() {
        JPanel panel = new JPanel();
        panel.setBackground(victory ? new Color(0, 200, 0) : new Color(200, 0, 0));

        JLabel titleLabel = new JLabel(victory ? "VICTORY!" : "GAME OVER");
        titleLabel.setFont(Constants.FONT_TITLE.deriveFont(36f));
        titleLabel.setForeground(Color.WHITE);
        panel.add(titleLabel);

        return panel;
    }

    /**
     * Creates the info panel.
     */
    private JPanel createInfoPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Constants.COLOR_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel treasureLabel = new JLabel("Treasures Collected: " + treasuresCollected);
        treasureLabel.setFont(Constants.FONT_SCORE);
        treasureLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(treasureLabel);

        panel.add(Box.createVerticalStrut(10));

        int minutes = timeSeconds / 60;
        int seconds = timeSeconds % 60;
        JLabel timeLabel = new JLabel(String.format("Time: %02d:%02d", minutes, seconds));
        timeLabel.setFont(Constants.FONT_SCORE);
        timeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(timeLabel);

        panel.add(Box.createVerticalStrut(10));

        JLabel levelLabel = new JLabel("Level: " + levelNumber);
        levelLabel.setFont(Constants.FONT_SCORE);
        levelLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(levelLabel);

        panel.add(Box.createVerticalStrut(15));

        int score = treasuresCollected * Constants.TREASURE_POINTS;
        JLabel scoreLabel = new JLabel("Total Score: " + score + " points");
        scoreLabel.setFont(Constants.FONT_SCORE.deriveFont(Font.BOLD, 24f));
        scoreLabel.setForeground(Constants.COLOR_TREASURE);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(scoreLabel);

        panel.add(Box.createVerticalStrut(5));
        JLabel scoreBreakdown = new JLabel(
                "(" + treasuresCollected + " treasures × " + Constants.TREASURE_POINTS + " pts)");
        scoreBreakdown.setFont(Constants.FONT_TEXT.deriveFont(14f));
        scoreBreakdown.setForeground(Color.DARK_GRAY);
        scoreBreakdown.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(scoreBreakdown);

        return panel;
    }

    /**
     * Creates the input panel with name field and buttons.
     */
    private JPanel createInputPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Constants.COLOR_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        // Name input
        JPanel namePanel = new JPanel(new FlowLayout());
        namePanel.setBackground(Constants.COLOR_BACKGROUND);
        JLabel nameLabel = new JLabel("Your Name:");
        nameLabel.setFont(Constants.FONT_TEXT);
        namePanel.add(nameLabel);

        nameField = new JTextField(15);
        nameField.setFont(Constants.FONT_TEXT);
        namePanel.add(nameField);

        panel.add(namePanel);
        panel.add(Box.createVerticalStrut(15));

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(Constants.COLOR_BACKGROUND);

        JButton saveButton = new JButton("Save & Exit");
        saveButton.setFont(Constants.FONT_BUTTON.deriveFont(16f));
        saveButton.addActionListener(e -> {
            saveScore();
            dispose();
            game.showHome();
        });
        buttonPanel.add(saveButton);

        JButton restartButton = new JButton("Restart");
        restartButton.setFont(Constants.FONT_BUTTON.deriveFont(16f));
        restartButton.addActionListener(e -> {
            dispose();
            game.startGame(levelNumber);
        });
        buttonPanel.add(restartButton);

        JButton homeButton = new JButton("Home");
        homeButton.setFont(Constants.FONT_BUTTON.deriveFont(16f));
        homeButton.addActionListener(e -> {
            dispose();
            game.showHome();
        });
        buttonPanel.add(homeButton);

        panel.add(buttonPanel);

        return panel;
    }

    /**
     * Saves the score to database.
     */
    private void saveScore() {
        String playerName = nameField.getText().trim();
        if (playerName.isEmpty()) {
            playerName = "Anonymous";
        }

        scoreRepository.saveScore(playerName, treasuresCollected, timeSeconds, levelNumber);
        JOptionPane.showMessageDialog(this,
                "Score saved successfully!",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }
}
