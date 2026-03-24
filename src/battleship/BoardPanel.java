package battleship;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class BoardPanel extends JPanel {

    private final CellButton[][] cells = new CellButton[Board.SIZE][Board.SIZE];

    public BoardPanel(ActionListener cellClickHandler) {
        setLayout(new GridLayout(Board.SIZE, Board.SIZE, 2, 2));
        setBackground(new Color(20, 50, 90));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(60, 130, 210), 3),
                BorderFactory.createEmptyBorder(4, 4, 4, 4)
        ));

        for (int r = 0; r < Board.SIZE; r++) {
            for (int c = 0; c < Board.SIZE; c++) {
                CellButton btn = new CellButton(r, c);
                btn.addActionListener(cellClickHandler);
                cells[r][c] = btn;
                add(btn);
            }
        }
    }

    public void showHit(int row, int col) {
        cells[row][col].showHit();
    }

    public void showMiss(int row, int col) {
        cells[row][col].showMiss();
    }

    public void reset() {
        for (int r = 0; r < Board.SIZE; r++)
            for (int c = 0; c < Board.SIZE; c++)
                cells[r][c].setBlank();
    }

    public CellButton getCell(int row, int col) {
        return cells[row][col];
    }
}