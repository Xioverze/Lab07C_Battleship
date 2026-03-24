package battleship;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;

public class BattleshipGUI extends JFrame {

    // ── Model / Controller ────────────────────────────────────────────────────
    private final GameController controller = new GameController();

    // ── View components ───────────────────────────────────────────────────────
    private BoardPanel  boardPanel;
    private StatusPanel statusPanel;
    private JButton     playAgainBtn;
    private JButton     quitBtn;
    private JLabel      messageLabel;

    // ── Constructor ───────────────────────────────────────────────────────────
    public BattleshipGUI() {
        super("⚓  BATTLESHIP  ⚓");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        buildUI();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ── UI Construction ───────────────────────────────────────────────────────

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout(12, 12));
        root.setBackground(new Color(10, 20, 45));
        root.setBorder(new EmptyBorder(16, 16, 16, 16));
        setContentPane(root);

        root.add(buildTitlePanel(),  BorderLayout.NORTH);
        root.add(buildCenterPanel(), BorderLayout.CENTER);
        root.add(buildSouthPanel(),  BorderLayout.SOUTH);
    }

    private JPanel buildTitlePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(10, 20, 45));

        JLabel title = new JLabel("⚓  B A T T L E S H I P  ⚓", SwingConstants.CENTER);
        title.setFont(new Font("Monospaced", Font.BOLD, 28));
        title.setForeground(new Color(100, 200, 255));
        title.setBorder(new EmptyBorder(0, 0, 8, 0));
        panel.add(title, BorderLayout.CENTER);

        JLabel sub = new JLabel(
                "Click a cell to fire  ·  5 misses = 1 strike  ·  3 strikes = defeat",
                SwingConstants.CENTER);
        sub.setFont(new Font("Monospaced", Font.PLAIN, 11));
        sub.setForeground(new Color(100, 140, 190));
        panel.add(sub, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel buildCenterPanel() {
        JPanel panel = new JPanel(new BorderLayout(16, 0));
        panel.setBackground(new Color(10, 20, 45));

        boardPanel = new BoardPanel(this::onCellClick);
        panel.add(boardPanel, BorderLayout.CENTER);

        statusPanel = new StatusPanel();
        panel.add(statusPanel, BorderLayout.EAST);

        return panel;
    }

    private JPanel buildSouthPanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.setBackground(new Color(10, 20, 45));
        panel.setBorder(new EmptyBorder(10, 0, 0, 0));

        messageLabel = new JLabel(" ", SwingConstants.CENTER);
        messageLabel.setFont(new Font("Monospaced", Font.BOLD, 13));
        messageLabel.setForeground(new Color(255, 220, 100));
        panel.add(messageLabel, BorderLayout.CENTER);

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        btnRow.setBackground(new Color(10, 20, 45));

        playAgainBtn = makeActionButton("▶  Play Again", new Color(40, 160, 90));
        quitBtn      = makeActionButton("✖  Quit",       new Color(180, 50, 50));

        playAgainBtn.addActionListener(e -> onPlayAgain());
        quitBtn.addActionListener(e -> onQuit());

        btnRow.add(playAgainBtn);
        btnRow.add(quitBtn);
        panel.add(btnRow, BorderLayout.SOUTH);

        return panel;
    }

    private JButton makeActionButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Monospaced", Font.BOLD, 14));
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(160, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setOpaque(true);
        return btn;
    }

    // ── Event Handlers ────────────────────────────────────────────────────────

    private void onCellClick(ActionEvent e) {
        if (controller.getGameState().isGameOver()) return; // safety guard

        CellButton btn = (CellButton) e.getSource();
        int row = btn.getRow();
        int col = btn.getCol();

        ShotResult result = controller.fire(row, col);

        if (result.isHit()) {
            boardPanel.showHit(row, col);
        } else {
            boardPanel.showMiss(row, col);
        }

        statusPanel.update(controller.getGameState());

        // ── Post-shot messages ────────────────────────────────────────────────
        if (result.isHit()) {
            if (result.isPlayerWon()) {
                showMessage("🎉 All ships sunk — YOU WIN!", new Color(80, 255, 130));
                showWinDialog();
            } else if (result.isShipSunk()) {
                String shipName = result.getHitShip().getName();
                JOptionPane.showMessageDialog(this,
                        "💥  You sunk the " + shipName + "!",
                        "Ship Sunk!", JOptionPane.INFORMATION_MESSAGE);
                showMessage("💥 " + shipName + " sunk!", new Color(255, 180, 50));
            } else {
                showMessage("🎯 HIT!", new Color(255, 180, 50));
            }
        } else {
            // MISS
            if (result.isPlayerLost()) {
                showMessage("💀 3 strikes — GAME OVER!", new Color(255, 80, 80));
                showLoseDialog();
            } else if (result.isNewStrike()) {
                showMessage("⚡ STRIKE " + controller.getGameState().getStrikeCounter()
                        + "! Miss streak reset.", new Color(255, 120, 50));
                JOptionPane.showMessageDialog(this,
                        "⚡  Strike " + controller.getGameState().getStrikeCounter()
                                + " of 3!\n If it hits 3 you're sunk!",
                        "Strike!", JOptionPane.WARNING_MESSAGE);
            } else {
                showMessage("💦 Miss. " + controller.getGameState().getMissCounter()
                        + " in a row.", Color.WHITE);
            }
        }
    }

    private void showWinDialog() {
        int choice = JOptionPane.showOptionDialog(this,
                "🎉  You won. \n\nPlay again?",
                "Victory!", JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE, null,
                new Object[]{"Play Again", "Quit"}, "Play Again");
        if (choice == JOptionPane.YES_OPTION) startNewGame();
        else quit();
    }

    private void showLoseDialog() {
        int choice = JOptionPane.showOptionDialog(this,
                "💀  3 strikes, Skill issue.\n\nPlay again?",
                "Game Over", JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE, null,
                new Object[]{"Play Again", "Quit"}, "Play Again");
        if (choice == JOptionPane.YES_OPTION) startNewGame();
        else quit();
    }

    private void onPlayAgain() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to start a new game?",
                "Play Again?", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) startNewGame();
    }

    private void onQuit() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to quit?",
                "Quit Game", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) quit();
    }

    private void startNewGame() {
        controller.newGame();
        boardPanel.reset();
        statusPanel.update(controller.getGameState());
        showMessage("New game started — good luck!", new Color(100, 200, 255));
    }

    private void quit() {
        System.exit(0);
    }

    private void showMessage(String text, Color color) {
        messageLabel.setText(text);
        messageLabel.setForeground(color);
    }

    // ── Entry Point ───────────────────────────────────────────────────────────

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new BattleshipGUI();
        });
    }
}