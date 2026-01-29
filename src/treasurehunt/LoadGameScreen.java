/*
 * LoadGameScreen.java
 * 
 * Purpose: Screen for loading saved games.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Screen showing saved games that can be loaded.
 */
public class LoadGameScreen extends JPanel {

    private Game game;
    private JTable saveTable;
    private DefaultTableModel tableModel;
    private SaveGameRepository saveGameRepository;

    /**
     * Creates the load game screen.
     * 
     * @param game Game instance
     */
    public LoadGameScreen(Game game) {
        this.game = game;
        this.saveGameRepository = new SaveGameRepository();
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
        JLabel titleLabel = new JLabel("LOAD GAME");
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

        JButton loadButton = new JButton("Load");
        loadButton.setFont(Constants.FONT_BUTTON);
        loadButton.addActionListener(e -> loadSelectedGame());
        buttonPanel.add(loadButton);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setFont(Constants.FONT_BUTTON);
        deleteButton.addActionListener(e -> deleteSelectedGame());
        buttonPanel.add(deleteButton);

        JButton backButton = new JButton("Back");
        backButton.setFont(Constants.FONT_BUTTON);
        backButton.addActionListener(e -> game.showHome());
        buttonPanel.add(backButton);

        add(buttonPanel, BorderLayout.SOUTH);

        // Load initial saves
        refreshSaves();
    }

    /**
     * Creates the table panel.
     */
    private JPanel createTablePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Constants.COLOR_BACKGROUND);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 50, 10, 50));

        String[] columnNames = { "ID", "Player", "Level", "Treasures", "Date" };
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        saveTable = new JTable(tableModel);
        saveTable.setFont(Constants.FONT_TEXT);
        saveTable.setRowHeight(30);
        saveTable.getTableHeader().setFont(Constants.FONT_TABLE_HEADER);
        saveTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(saveTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Refreshes the saved games list.
     */
    public void refreshSaves() {
        tableModel.setRowCount(0);
        List<SaveGameRepository.SavedGameEntry> saves = saveGameRepository.getSavedGames();

        for (SaveGameRepository.SavedGameEntry save : saves) {
            Object[] row = {
                    save.getId(),
                    save.getPlayerName(),
                    "Level " + save.getLevelNumber(),
                    save.getTreasuresCollected() + " Treasures",
                    save.getSavedAt().substring(0, 16) // Truncate timestamp
            };
            tableModel.addRow(row);
        }
    }

    /**
     * Loads the selected saved game.
     */
    private void loadSelectedGame() {
        int selectedRow = saveTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a saved game to load.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int saveId = (int) tableModel.getValueAt(selectedRow, 0);
        SaveGameRepository.SavedGameEntry savedGame = saveGameRepository.loadGame(saveId);

        if (savedGame != null) {
            game.loadSavedGame(savedGame);
        } else {
            JOptionPane.showMessageDialog(this,
                    "Failed to load saved game.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Deletes the selected saved game.
     */
    private void deleteSelectedGame() {
        int selectedRow = saveTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a saved game to delete.",
                    "No Selection",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        int saveId = (int) tableModel.getValueAt(selectedRow, 0);

        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this saved game?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            saveGameRepository.deleteSaveGame(saveId);
            refreshSaves();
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
