package battleship;

import javax.swing.*;
import java.awt.*;

public class CellButton extends JButton {

    private static final Color BLANK_BG = new Color(100, 180, 230);
    private static final Color HIT_BG   = new Color(220,  60,  60);
    private static final Color MISS_BG  = new Color(230, 210,  80);

    private final int row;
    private final int col;

    public CellButton(int row, int col) {
        this.row = row;
        this.col = col;

        setBlank();
        setFont(new Font("Segoe UI Emoji", Font.BOLD, 18));
        setFocusPainted(false);
        setBorderPainted(true);
        setBorder(BorderFactory.createLineBorder(new Color(50, 120, 180), 1));
        setPreferredSize(new Dimension(52, 52));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setOpaque(true);
    }

    public void setBlank() {
        setText("🌊");
        setBackground(BLANK_BG);
        setForeground(new Color(60, 140, 200));
        setEnabled(true);
        setToolTipText("Click to fire!");
    }

    public void showHit() {
        setText("💥");
        setBackground(HIT_BG);
        setForeground(Color.WHITE);
        setEnabled(false);
        setToolTipText("HIT!");
    }

    public void showMiss() {
        setText("💦");
        setBackground(MISS_BG);
        setForeground(new Color(180, 140, 0));
        setEnabled(false);
        setToolTipText("Miss");
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
}