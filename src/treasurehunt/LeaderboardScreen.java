/*
 * LeaderboardScreen.java
 * 
 * Purpose: Displays top 10 high scores.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Screen showing the leaderboard.
 */
public class LeaderboardScreen extends JPanel {

    private Game game;
    private JTable scoreTable;
    private DefaultTableModel tableModel;
    private ScoreRepository scoreRepository;

    /**
     * Creates the leaderboard screen.
     * 
     * @param game Game instance
     */
    public LeaderboardScreen(Game game) {
        this.game = game;
        this.scoreRepository = new ScoreRepository();
        setPreferredSize(new Dimension(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT));
        setBackground(Constants.COLOR_BACKGROUND);
        setLayout(new BorderLayout(10, 10));
        initializeComponents();
    }

    /**
     * Initializes UI components.
     */
    private void initializeComponents() {
        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(Constants.COLOR_BACKGROUND);
        titlePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));
        JLabel titleLabel = new JLabel("LEADERBOARD");
        titleLabel.setFont(Constants.FONT_TITLE.deriveFont(36f));
        titleLabel.setForeground(Constants.COLOR_TITLE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Table panel
        JPanel tablePanel = createTablePanel();
        add(tablePanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Constants.COLOR_BACKGROUND);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.setFont(Constants.FONT_BUTTON);
        refreshButton.addActionListener(e -> refreshScores());
        buttonPanel.add(refreshButton);

        JButton clearButton = new JButton("Clear All");
        clearButton.setFont(Constants.FONT_BUTTON);
        clearButton.addActionListener(e -> clearScores());
        buttonPanel.add(clearButton);

        JButton backButton = new JButton("Back");
        backButton.setFont(Constants.FONT_BUTTON);
        backButton.addActionListener(e -> game.showHome());
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Load initial scores
        refreshScores();
    }

    /**
     * Creates the table panel.
     */
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Constants.COLOR_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));

        String[] columnNames = { "Rank", "Player", "Treasures", "Time", "Level" };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        scoreTable = new JTable(tableModel);
        scoreTable.setFont(Constants.FONT_TEXT);
        scoreTable.setRowHeight(30);
        scoreTable.getTableHeader().setFont(Constants.FONT_TABLE_HEADER);
        scoreTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(scoreTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Refreshes the scores from database.
     */
    public void refreshScores() {
        tableModel.setRowCount(0);
        List<ScoreRepository.ScoreEntry> scores = scoreRepository.getTop10Scores();

        for (ScoreRepository.ScoreEntry score : scores) {
            Object[] row = {
                    "#" + score.getRank(),
                    score.getPlayerName(),
                    score.getTreasuresCollected(),
                    score.getFormattedTime(),
                    score.getLevelNumber()
            };
            tableModel.addRow(row);
        }
    }

    /**
     * Clears all scores after confirmation.
     */
    private void clearScores() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to clear all scores?",
                "Confirm Clear",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            scoreRepository.clearScores();
            refreshScores();
        }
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
