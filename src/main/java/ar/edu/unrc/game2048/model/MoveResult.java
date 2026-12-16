package ar.edu.unrc.game2048.model;

/**
 * Result of executing a move on a {@link Board}.
 */
public final class MoveResult {

    private final boolean moved;
    private final int points;

    public MoveResult(boolean moved, int points) {
        this.moved = moved;
        this.points = points;
    }

    public boolean isMoved() {
        return moved;
    }

    public int getPoints() {
        return points;
    }
}
