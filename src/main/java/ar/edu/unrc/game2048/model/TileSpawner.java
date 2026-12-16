package ar.edu.unrc.game2048;

/**
 * Strategy for generating new tiles for a {@link Board}.
 */
@FunctionalInterface
public interface TileSpawner {

    TileSpawner NONE = () -> Cell.EMPTY;

    Cell nextCell();

    default int nextIndex(int bound) {
        return 0;
    }

    default TileSpawner copy() {
        return this;
    }
}
