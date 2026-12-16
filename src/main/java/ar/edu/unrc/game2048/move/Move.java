package ar.edu.unrc.game2048.move;

import ar.edu.unrc.game2048.model.Cell;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Movement strategy for sliding and merging tiles along a row or column.
 */
public class Move {

    private final boolean column;
    private final boolean reversed;

    public Move(boolean column, boolean reversed) {
        this.column = column;
        this.reversed = reversed;
    }

    /**
     * Executes the move on the board's grid and returns the points earned from merges.
     */
    public int execute(Cell[][] grid) {
        int size = grid.length;
        int totalPoints = 0;
        for (int i = 0; i < size; i++) {
            totalPoints += slideLine(i, grid, size);
        }
        return totalPoints;
    }

    private int slideLine(int index, Cell[][] grid, int size) {
        List<Cell> line = extractLine(index, grid, size);
        if (reversed) {
            Collections.reverse(line);
        }

        List<Cell> merged = new ArrayList<>(size);
        int points = mergeLine(line, merged, size);

        if (reversed) {
            Collections.reverse(merged);
        }
        writeLine(index, grid, merged, size);
        return points;
    }

    private List<Cell> extractLine(int index, Cell[][] grid, int size) {
        List<Cell> line = new ArrayList<>(size);
        for (int j = 0; j < size; j++) {
            Cell c = column ? grid[j][index] : grid[index][j];
            if (!c.isEmpty()) {
                line.add(c);
            }
        }
        return line;
    }

    private void writeLine(int index, Cell[][] grid, List<Cell> line, int size) {
        for (int j = 0; j < size; j++) {
            if (column) {
                grid[j][index] = line.get(j);
            } else {
                grid[index][j] = line.get(j);
            }
        }
    }

    private int mergeLine(List<Cell> line, List<Cell> merged, int size) {
        int points = 0;
        int i = 0;
        while (i < line.size()) {
            if (i + 1 < line.size() && line.get(i).canMergeWith(line.get(i + 1))) {
                Cell combined = line.get(i).mergeWith(line.get(i + 1));
                merged.add(combined);
                points += combined.getValue();
                i += 2;
            } else {
                merged.add(line.get(i));
                i++;
            }
        }
        while (merged.size() < size) {
            merged.add(Cell.EMPTY);
        }
        return points;
    }
}
