package ar.edu.unrc.game2048.model;

import ar.edu.unrc.game2048.move.MoveProvider;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import randoop.CheckRep;

/**
 * Represents the 2048 game board.
 * The board is a square grid of Cells, typically 4x4.
 *
 * Representation Invariants:
 * - grid is a non-null square matrix (rows == cols)
 * - all cells in the grid are non-null (they may be EMPTY)
 * - all cell values are valid per Cell invariants
 * - the board is always in a valid game state
 *
 * Thread-safety: This class is not thread-safe.
 */
public class Board {

    public static final int DEFAULT_SIZE = 4;
    public static final int MAX_SIZE = 300;

    private final int size;
    private final Cell[][] grid;

    public Board() {
        this(DEFAULT_SIZE);
    }

    // @oasis-include
    public Board(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Board size must be positive: " + size);
        }
        if (size > MAX_SIZE) {
            throw new IllegalArgumentException("Board size must be less than or equal to " + MAX_SIZE + ": " + size);
        }

        this.size = size;
        this.grid = new Cell[size][size];
        initializeEmpty();
    }

    /**
     * Copy constructor - creates a deep copy of another board.
     *
     * @param other the board to copy
     */
    public Board(Board other) {
        if (other == null) {
            throw new IllegalArgumentException("other no puede ser null");
        }
        this.size = other.size;
        this.grid = new Cell[size][size];

        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                this.grid[row][col] = other.grid[row][col];
            }
        }
    }

    public MoveResult move(Direction direction) {
        if (direction == null) {
            throw new IllegalArgumentException("direction no puede ser null");
        }
        Board previous = new Board(this);
        int points = MoveProvider.provide(direction).execute(grid);
        boolean moved = !this.equals(previous);
        return new MoveResult(moved, points);
    }

    /**
     * Gets all empty cells on the board.
     *
     * @return a set of positions of all empty cells
     */
    public Set<Position> getEmptyPositions() {
        Set<Position> empty = new HashSet<>();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (grid[r][c].isEmpty()) {
                    empty.add(new Position(r, c));
                }
            }
        }
        return empty;
    }

    public int getSize() {
        return size;
    }

    public Cell getCell(int row, int col) {
        checkBounds(row, col);
        return grid[row][col];
    }

    public void setCell(int row, int col, Cell cell) {
        if (cell == null) {
            throw new IllegalArgumentException("Cell cannot be null");
        }
        checkBounds(row, col);
        grid[row][col] = cell;
    }

    @CheckRep
    public boolean repOK() {
        if (size <= 0 || MAX_SIZE < size || grid == null || grid.length != size) {
            return false;
        }
        for (int row = 0; row < size; row++) {
            if (grid[row] == null || grid[row].length != size) {
                return false;
            }
            for (int column = 0; column < size; column++) {
                Cell cell = grid[row][column];
                if (cell == null || !cell.repOK() || (cell.isEmpty() && cell != Cell.EMPTY)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Checks if this board is structurally identical to another.
     * Uses deep equality including score.
     *
     * @param o the object to compare
     * @return true if the boards are identical
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Board board = (Board) o;
        return size == board.size && Arrays.deepEquals(grid, board.grid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(size, Arrays.deepHashCode(grid));
    }

    /**
     * Returns a string representation of the board.
     * The board is displayed in a grid format with the current score.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < size; r++) {
            appendHorizontalBorder(sb);
            appendRow(sb, r);
        }
        appendHorizontalBorder(sb);
        return sb.toString();
    }

    private void initializeEmpty() {
        for (int r = 0; r < size; r++) {
            Arrays.fill(grid[r], Cell.EMPTY);
        }
    }

    private void checkBounds(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            throw new ArrayIndexOutOfBoundsException(
                    "Position (" + row + ", " + col + ") is outside the " + size + "x" + size + " board");
        }
    }

    private void appendHorizontalBorder(StringBuilder sb) {
        sb.append("+");
        for (int c = 0; c < size; c++) {
            sb.append("-----+");
        }
        sb.append("\n");
    }

    private void appendRow(StringBuilder sb, int row) {
        sb.append("|");
        for (int c = 0; c < size; c++) {
            String val = grid[row][c].isEmpty() ? "     " :
                    String.format("%5d", grid[row][c].getValue());
            sb.append(val).append("|");
        }
        sb.append("\n");
    }
}
