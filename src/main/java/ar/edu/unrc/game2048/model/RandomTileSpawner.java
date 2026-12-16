package ar.edu.unrc.game2048.model;

import java.util.Random;

/**
 * Standard 2048 tile generator returning a 2 (90%) or 4 (10%) using a {@link Random} source.
 */
public class RandomTileSpawner implements TileSpawner {

    private final Random random;

    public RandomTileSpawner() {
        this(new Random());
    }

    public RandomTileSpawner(Random random) {
        if (random == null) {
            throw new IllegalArgumentException("The param 'random' must not be null");
        }
        this.random = random;
    }

    @Override
    public int nextIndex(int bound) {
        return (int) (random.nextDouble() * bound);
    }

    @Override
    public Cell nextCell() {
        int value = random.nextDouble() < 0.9 ? 2 : 4;
        return new Cell(value);
    }

    @Override
    public TileSpawner copy() {
        return new RandomTileSpawner();
    }
}
