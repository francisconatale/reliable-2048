package ar.edu.unrc.game2048.model;

import java.util.Objects;
import java.util.Set;

/**
 * Domain model representing a 2048 game session (board + score + tile spawning + game rules).
 */
public class Game {

    public static final int WINNING_VALUE = 2048;

    private final Board board;
    private final Score score;
    private final TileSpawner tileSpawner;

    public Game() {
        this(new Board(), new Score(0), new RandomTileSpawner());
        spawnTile();
        spawnTile();
    }

    public Game(Board board) {
        this(board, new Score(0), new NoTileSpawner());
    }

    public Game(Board board, TileSpawner tileSpawner) {
        this(board, new Score(0), tileSpawner);
    }

    public Game(Board board, Score score, TileSpawner tileSpawner) {
        this.board = Objects.requireNonNull(board, "board must not be null");
        this.score = Objects.requireNonNull(score, "score must not be null");
        this.tileSpawner = Objects.requireNonNull(tileSpawner, "tileSpawner must not be null");
    }

    public boolean move(Direction direction) {
        MoveResult result = board.move(direction);
        if (result.getPoints() > 0) {
            score.increaseScore(result.getPoints());
        }
        if (result.isMoved()) {
            spawnTile();
        }
        return result.isMoved();
    }

    public boolean isWinning() {
        int size = board.getSize();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board.getCell(r, c).getValue() == WINNING_VALUE) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isLosing() {
        if (hasEmptyCells()) {
            return false;
        }
        int size = board.getSize();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (canMergeAt(r, c, size)) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isFull() {
        return !hasEmptyCells();
    }

    public boolean hasEmptyCells() {
        int size = board.getSize();
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                if (board.getCell(r, c).isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getScore() {
        return score.getScore();
    }

    public Board getBoard() {
        return board;
    }

    private void spawnTile() {
        Set<Position> empty = board.getEmptyPositions();
        if (empty.isEmpty()) {
            return;
        }
        int index = tileSpawner.nextIndex(empty.size());
        Cell cell = tileSpawner.nextCell();
        if (cell == null || cell.isEmpty()) {
            return;
        }
        Position pos = empty.stream().skip(index).findFirst().get();
        board.setCell(pos.row, pos.col, cell);
    }

    private boolean canMergeAt(int row, int col, int size) {
        Cell current = board.getCell(row, col);
        return canMergeNeighbor(current, row, col + 1, size)
                || canMergeNeighbor(current, row + 1, col, size);
    }

    private boolean canMergeNeighbor(Cell current, int neighborRow, int neighborCol, int size) {
        return neighborRow < size && neighborCol < size
                && current.canMergeWith(board.getCell(neighborRow, neighborCol));
    }
}
