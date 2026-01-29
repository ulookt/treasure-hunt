/*
 * InventoryDialog.java
 * 
 * Purpose: Shows player inventory and active power-ups.
 * Author: Ulukbek Tursunov (Neptun: EY594J)
 * Date: December 2025
 */
package treasurehunt;

import javax.swing.*;
import java.awt.*;

/**
 * Dialog showing player inventory.
 */
public class InventoryDialog extends JDialog {

    private Player player;

    /**
     * Creates an inventory dialog.
     * 
     * @param parent Parent frame
     * @param player The player
     */
    public InventoryDialog(JFrame parent, Player player) {
        super(parent, "Inventory", true);
        this.player = player;

        setSize(300, 400);
        setLocationRelativeTo(parent);
        setResizable(false);

        initializeComponents();
    }

    /**
     * Initializes dialog components.
     */
    private void initializeComponents() {
        setLayout(new BorderLayout(10, 10));

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(Constants.COLOR_TITLE);
        JLabel titleLabel = new JLabel("Inventory");
        titleLabel.setFont(Constants.FONT_TITLE.deriveFont(32f));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Treasures section
        JLabel treasureLabel = new JLabel("Treasures Collected: " + player.getTreasureCount());
        treasureLabel.setFont(Constants.FONT_TEXT);
        contentPanel.add(treasureLabel);
        contentPanel.add(Box.createVerticalStrut(10));

        int totalValue = player.getTreasureCount() * Constants.TREASURE_POINTS;
        JLabel valueLabel = new JLabel("Total Value: " + totalValue + " points");
        valueLabel.setFont(Constants.FONT_TEXT);
        contentPanel.add(valueLabel);
        contentPanel.add(Box.createVerticalStrut(20));

        // Active power-ups section
        JLabel powerUpLabel = new JLabel("Active Power-ups:");
        powerUpLabel.setFont(Constants.FONT_BUTTON.deriveFont(16f));
        contentPanel.add(powerUpLabel);
        contentPanel.add(Box.createVerticalStrut(10));

        if (player.hasShield()) {
            JLabel shieldLabel = new JLabel("✓ Shield Active");
            shieldLabel.setFont(Constants.FONT_TEXT);
            shieldLabel.setForeground(new Color(0, 200, 200));
            contentPanel.add(shieldLabel);
        }

        if (player.hasSpeedBoost()) {
            JLabel speedLabel = new JLabel("✓ Speed Boost Active");
            speedLabel.setFont(Constants.FONT_TEXT);
            speedLabel.setForeground(Color.YELLOW.darker());
            contentPanel.add(speedLabel);
        }

        if (!player.hasShield() && !player.hasSpeedBoost()) {
            JLabel noneLabel = new JLabel("None");
            noneLabel.setFont(Constants.FONT_TEXT);
            noneLabel.setForeground(Color.GRAY);
            contentPanel.add(noneLabel);
        }

        add(contentPanel, BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel();
        JButton closeButton = new JButton("Close");
        closeButton.setFont(Constants.FONT_BUTTON.deriveFont(16f));
        closeButton.addActionListener(e -> dispose());
        buttonPanel.add(closeButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
}
