package battleship;

import javax.swing.*;
import java.awt.*;

public class StatusPanel extends JPanel {

    private final JLabel missCounterLabel;
    private final JLabel strikeCounterLabel;
    private final JLabel totalMissLabel;
    private final JLabel totalHitLabel;

    private final JLabel[] strikePips = new JLabel[GameState.MAX_STRIKES];

    public StatusPanel() {
        setLayout(new GridBagLayout());
        setBackground(new Color(15, 30, 55));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 120, 200), 2),
                BorderFactory.createEmptyBorder(12, 18, 12, 18)
        ));

        Font labelFont  = new Font("Monospaced", Font.BOLD, 13);
        Font valueFont  = new Font("Monospaced", Font.BOLD, 22);
        Color labelColor = new Color(150, 200, 255);
        Color valueColor = Color.WHITE;

        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(4, 10, 4, 10);
        gc.fill   = GridBagConstraints.HORIZONTAL;

        gc.gridx = 0; gc.gridy = 0;
        add(makeLabel("MISS STREAK", labelFont, labelColor), gc);
        gc.gridx = 1;
        missCounterLabel = makeLabel("0 / 5", valueFont, new Color(255, 210, 80));
        add(missCounterLabel, gc);

        // ── Strike Counter ────────────────────────────────────────────────────
        gc.gridx = 0; gc.gridy = 1;
        add(makeLabel("STRIKES", labelFont, labelColor), gc);
        gc.gridx = 1;
        strikeCounterLabel = makeLabel("0 / 3", valueFont, new Color(255, 100, 100));
        add(strikeCounterLabel, gc);
        gc.gridx = 0; gc.gridy = 2; gc.gridwidth = 2;
        JPanel pipPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 6, 0));
        pipPanel.setBackground(new Color(15, 30, 55));
        for (int i = 0; i < GameState.MAX_STRIKES; i++) {
            strikePips[i] = new JLabel("☆");
            strikePips[i].setFont(new Font("Segoe UI Emoji", Font.PLAIN, 26));
            strikePips[i].setForeground(new Color(255, 100, 100));
            pipPanel.add(strikePips[i]);
        }
        add(pipPanel, gc);
        gc.gridwidth = 1;

        // ── Separator ─────────────────────────────────────────────────────────
        gc.gridx = 0; gc.gridy = 3; gc.gridwidth = 2;
        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(60, 100, 160));
        add(sep, gc);
        gc.gridwidth = 1;

        // ── Total Miss ────────────────────────────────────────────────────────
        gc.gridx = 0; gc.gridy = 4;
        add(makeLabel("TOTAL MISS", labelFont, labelColor), gc);
        gc.gridx = 1;
        totalMissLabel = makeLabel("0 / 83", valueFont, valueColor);
        add(totalMissLabel, gc);

        // ── Total Hit ─────────────────────────────────────────────────────────
        gc.gridx = 0; gc.gridy = 5;
        add(makeLabel("TOTAL HIT", labelFont, labelColor), gc);
        gc.gridx = 1;
        totalHitLabel = makeLabel("0 / 17", valueFont, new Color(100, 255, 150));
        add(totalHitLabel, gc);
    }

    private static JLabel makeLabel(String text, Font font, Color fg) {
        JLabel l = new JLabel(text);
        l.setFont(font);
        l.setForeground(fg);
        return l;
    }

    public void update(GameState gs) {
        missCounterLabel.setText(gs.getMissCounter()   + " / " + GameState.MISSES_PER_STRIKE);
        strikeCounterLabel.setText(gs.getStrikeCounter() + " / " + GameState.MAX_STRIKES);
        totalMissLabel.setText(gs.getTotalMiss() + " / 83");
        totalHitLabel.setText(gs.getTotalHit()  + " / 17");

        int strikes = gs.getStrikeCounter();
        for (int i = 0; i < GameState.MAX_STRIKES; i++) {
            strikePips[i].setText(i < strikes ? "★" : "☆");
        }
    }
}