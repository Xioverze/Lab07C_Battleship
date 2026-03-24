package battleship;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Board {

    public static final int SIZE = 10;
    private static final int[] SHIP_SIZES = {5, 4, 3, 3, 2};

    private final CellState[][] cellStates;
    private final Ship[][] shipGrid;
    private final List<Ship> ships;
    private final Random random;

    public Board() {
        cellStates = new CellState[SIZE][SIZE];
        shipGrid   = new Ship[SIZE][SIZE];
        ships      = new ArrayList<>();
        random     = new Random();
        reset();
    }

    public void reset() {
        ships.clear();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                cellStates[r][c] = CellState.BLANK;
                shipGrid[r][c]   = null;
            }
        }
        placeAllShips();
    }

    private void placeAllShips() {
        for (int size : SHIP_SIZES) {
            Ship ship = new Ship(size);
            ships.add(ship);
            placeShip(ship);
        }
    }

    private void placeShip(Ship ship) {
        int size = ship.getSize();
        boolean placed = false;

        while (!placed) {
            boolean horizontal = random.nextBoolean();

            if (horizontal) {
                List<int[]> candidates = new ArrayList<>();
                for (int row = 0; row < SIZE; row++) {
                    for (int startCol = 0; startCol <= SIZE - size; startCol++) {
                        if (canPlace(row, startCol, size, true)) {
                            candidates.add(new int[]{row, startCol});
                        }
                    }
                }
                if (!candidates.isEmpty()) {
                    Collections.shuffle(candidates, random);
                    int[] choice = candidates.get(0);
                    doPlace(ship, choice[0], choice[1], size, true);
                    placed = true;
                }
            } else {
                List<int[]> candidates = new ArrayList<>();
                for (int col = 0; col < SIZE; col++) {
                    for (int startRow = 0; startRow <= SIZE - size; startRow++) {
                        if (canPlace(startRow, col, size, false)) {
                            candidates.add(new int[]{startRow, col});
                        }
                    }
                }
                if (!candidates.isEmpty()) {
                    Collections.shuffle(candidates, random);
                    int[] choice = candidates.get(0);
                    doPlace(ship, choice[0], choice[1], size, false);
                    placed = true;
                }
            }
        }
    }

    private boolean canPlace(int row, int col, int size, boolean horizontal) {
        for (int i = 0; i < size; i++) {
            int r = horizontal ? row : row + i;
            int c = horizontal ? col + i : col;
            if (r >= SIZE || c >= SIZE) return false;
            if (shipGrid[r][c] != null) return false;
        }
        return true;
    }

    private void doPlace(Ship ship, int row, int col, int size, boolean horizontal) {
        for (int i = 0; i < size; i++) {
            int r = horizontal ? row : row + i;
            int c = horizontal ? col + i : col;
            shipGrid[r][c] = ship;
            ship.addCell(r, c);
        }
    }

    public Ship fire(int row, int col) {
        Ship ship = shipGrid[row][col];
        if (ship != null) {
            ship.recordHit();
            cellStates[row][col] = CellState.HIT;
            return ship;
        } else {
            cellStates[row][col] = CellState.MISS;
            return null;
        }
    }

    public CellState getCellState(int row, int col) {
        return cellStates[row][col];
    }

    public boolean allShipsSunk() {
        return ships.stream().allMatch(Ship::isSunk);
    }

    public List<Ship> getShips() {
        return Collections.unmodifiableList(ships);
    }
}