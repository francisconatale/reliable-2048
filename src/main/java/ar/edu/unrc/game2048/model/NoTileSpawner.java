package ar.edu.unrc.game2048.model;

/**
 * Null-object {@link TileSpawner} that never spawns a tile.
 */
public class NoTileSpawner implements TileSpawner {

    @Override
    public Cell nextCell() {
        return Cell.EMPTY;
    }
}
