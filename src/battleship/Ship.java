package battleship;

import java.util.ArrayList;
import java.util.List;

public class Ship {

    private final int size;
    private final String name;
    private int hits;
    private final List<int[]> cells;

    public Ship(int size) {
        this.size = size;
        this.hits = 0;
        this.cells = new ArrayList<>();
        this.name = nameForSize(size);
    }

    private static String nameForSize(int size) {
        return switch (size) {
            case 2 -> "Destroyer";
            case 3 -> "Submarine / Cruiser";
            case 4 -> "Battleship";
            case 5 -> "Carrier";
            default -> "Ship";
        };
    }

    public void recordHit() {
        hits++;
    }

    public boolean isSunk() {
        return hits >= size;
    }

    public void addCell(int row, int col) {
        cells.add(new int[]{row, col});
    }

    public List<int[]> getCells() {
        return cells;
    }

    public int getSize() { return size; }
    public String getName() { return name; }
    public int getHits() { return hits; }
}