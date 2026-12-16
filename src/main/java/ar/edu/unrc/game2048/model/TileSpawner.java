package ar.edu.unrc.game2048.model;

/**
 * Strategy for generating new tiles for a {@link Board}.
 */
public interface TileSpawner {

    Cell nextCell();

    default int nextIndex(int bound) {
        return 0;
    }

    default TileSpawner copy() {
        return this;
    }
}
