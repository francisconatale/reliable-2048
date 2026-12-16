package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.unrc.game2048.model.Board;
import ar.edu.unrc.game2048.model.Cell;
import ar.edu.unrc.game2048.model.Direction;
import ar.edu.unrc.game2048.model.Game;
import ar.edu.unrc.game2048.model.NoTileSpawner;
import ar.edu.unrc.game2048.model.Position;
import ar.edu.unrc.game2048.model.RandomTileSpawner;
import ar.edu.unrc.game2048.model.TileSpawner;
import ar.edu.unrc.game2048.manual.utils.BoardParser;
import java.util.Random;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

public class GameTest {

    @Test
    void defaultGameStartsWithTwoTiles() {
        Game game = new Game();

        assertEquals(14, game.getBoard().getEmptyPositions().size());
    }

    @Test
    void tileSpawnerRejectsNullRandom() {
        assertThrows(IllegalArgumentException.class, () -> new RandomTileSpawner(null));
    }

    @Test
    void gameRejectsNullTileSpawner() {
        Board board = new Board(4);

        assertThrows(NullPointerException.class, () -> new Game(board, (TileSpawner) null));
    }

    @Test
    void gameRejectsNullScore() {
        Board board = new Board(4);

        assertThrows(NullPointerException.class, () -> new Game(board, null, new NoTileSpawner()));
    }

    @Test
    void moveOnFullBoardReportsNotMoved() {
        Board board = new Board(1);
        board.setCell(0, 0, new Cell(2));
        Game game = new Game(board, new RandomTileSpawner(new Random(1)));

        boolean moved = game.move(Direction.LEFT);

        assertFalse(moved);
    }

    @Test
    void moveOnFullBoardDoesNotSpawnTile() {
        Board board = new Board(1);
        board.setCell(0, 0, new Cell(2));
        Game game = new Game(board, new RandomTileSpawner(new Random(1)));

        game.move(Direction.LEFT);

        assertFalse(game.hasEmptyCells());
    }

    @Test
    void spawnedTileUsesIndexProvidedBySpawner() {
        int spawnerIndex = 11;
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        Position expectedPosition = board.getEmptyPositions().stream().skip(spawnerIndex).findFirst().get();
        TileSpawner fixedSpawner =
            new TileSpawner() {
                @Override
                public Cell nextCell() {
                    return new Cell(2);
                }

                @Override
                public int nextIndex(int bound) {
                    return spawnerIndex;
                }
            };
        Game game = new Game(board, fixedSpawner);

        game.move(Direction.RIGHT);

        assertEquals(2, board.getCell(expectedPosition.row, expectedPosition.col).getValue());
    }

    @ParameterizedTest(name = "random value {0} spawns tile {1}")
    @CsvSource({"0.90, 4", "0.80, 2"})
    void randomSpawnerSelectsTileValueFromRandomValue(double randomValue, int expectedTileValue) {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        Random controlledRandom = new ControlledRandom(0.0, randomValue);
        Game game = new Game(board, new RandomTileSpawner(controlledRandom));

        game.move(Direction.RIGHT);

        assertTrue(countCellsWithValue(board, expectedTileValue) >= 1);
    }

    static Stream<Arguments> scoreAfterMoveCases() {
        return Stream.of(
            Arguments.of(
                "no-op move earns zero points",
                "2 4 8 16\n0 0 0 0\n0 0 0 0\n0 0 0 0",
                Direction.LEFT,
                0),
            Arguments.of(
                "compacting without merge earns zero points",
                "0 0 2 4\n0 0 0 0\n0 0 0 0\n0 0 0 0",
                Direction.LEFT,
                0),
            Arguments.of(
                "UP merges two pairs in one column",
                "2 0 0 0\n2 0 0 0\n4 0 0 0\n4 0 0 0",
                Direction.UP,
                12),
            Arguments.of(
                "LEFT merges two pairs in one row",
                "2 2 4 4\n0 0 0 0\n0 0 0 0\n0 0 0 0",
                Direction.LEFT,
                12));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("scoreAfterMoveCases")
    void moveUpdatesScore(
            String scenario, String initialBoardText, Direction direction, int expectedScore) {
        Game game = new Game(BoardParser.parse(initialBoardText));

        game.move(direction);

        assertEquals(expectedScore, game.getScore());
    }

    @Test
    void scoreAccumulatesAcrossConsecutiveMoves() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(4));
        board.setCell(0, 1, new Cell(4));
        board.setCell(0, 2, new Cell(8));
        Game game = new Game(board);

        game.move(Direction.LEFT);
        game.move(Direction.LEFT);

        assertEquals(24, game.getScore());
    }

    @Test
    void gamesWithSameSeedEndWithSameBoardAfterSameMoves() {
        Game firstGame = new Game(new Board(4), new RandomTileSpawner(new Random(123L)));
        Game secondGame = new Game(new Board(4), new RandomTileSpawner(new Random(123L)));
        firstGame.getBoard().setCell(0, 0, new Cell(2));
        secondGame.getBoard().setCell(0, 0, new Cell(2));

        for (Direction direction : Direction.values()) {
            firstGame.move(direction);
            secondGame.move(direction);
        }

        assertEquals(firstGame.getBoard(), secondGame.getBoard());
    }

    @Test
    void gameIsWinningWhenBoardContains2048() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(Game.WINNING_VALUE));

        assertTrue(new Game(board).isWinning());
    }

    @Test
    void isNotWinningOnEmptyBoard() {
        assertFalse(new Game(new Board()).isWinning());
    }

    @Test
    void mergingTwo1024TilesMakesGameWinning() {
        Board board = new Board(2);
        board.setCell(0, 0, new Cell(1024));
        board.setCell(0, 1, new Cell(1024));
        Game game = new Game(board);

        game.move(Direction.LEFT);

        assertTrue(game.isWinning());
    }

    @Test
    void fullBoardWith2048IsWinning() {
        Board board = fullCheckerboard(3);
        board.setCell(2, 2, new Cell(Game.WINNING_VALUE));

        assertTrue(new Game(board).isWinning());
    }

    @Test
    void emptyBoardIsNotFull() {
        assertFalse(new Game(new Board(2)).isFull());
    }

    @Test
    void isFullWhenNoEmptyCellsRemain() {
        assertTrue(new Game(fullCheckerboard(4)).isFull());
    }

    @Test
    void fullBoardWithoutAdjacentMatchesIsLosing() {
        assertTrue(new Game(fullCheckerboard(3)).isLosing());
    }

    @Test
    void fullBoardWithAdjacentMatchIsNotLosing() {
        Board board = fullCheckerboard(2);
        board.setCell(0, 1, new Cell(2));

        assertFalse(new Game(board).isLosing());
    }

    @Test
    void moveDoesNotSpawnWhenSpawnerReturnsNull() {
        Board board = new Board(2);
        board.setCell(0, 1, new Cell(2));
        TileSpawner nullCellSpawner =
            new TileSpawner() {
                @Override
                public int nextIndex(int bound) {
                    return 0;
                }

                @Override
                public Cell nextCell() {
                    return null;
                }

                @Override
                public TileSpawner copy() {
                    return this;
                }
            };
        Game game = new Game(board, nullCellSpawner);

        game.move(Direction.LEFT);

        assertEquals(1, countCellsWithValue(board, 2));
    }

    @Test
    void randomTileSpawnerNextIndexScalesRandomDouble() {
        RandomTileSpawner spawner = new RandomTileSpawner(new ControlledRandom(0.5));

        int index = spawner.nextIndex(4);

        assertEquals(2, index);
    }

    @Test
    void randomTileSpawnerCopyCreatesNewInstance() {
        RandomTileSpawner spawner = new RandomTileSpawner();

        TileSpawner copy = spawner.copy();

        assertNotNull(copy);
    }

    @Test
    void noTileSpawnerReturnsEmptyCell() {
        NoTileSpawner spawner = new NoTileSpawner();

        Cell cell = spawner.nextCell();

        assertEquals(Cell.EMPTY, cell);
    }

    private static Board fullCheckerboard(int size) {
        Board board = new Board(size);
        for (int row = 0; row < size; row++) {
            for (int column = 0; column < size; column++) {
                int value = ((row + column) % 2 == 0) ? 2 : 4;
                board.setCell(row, column, new Cell(value));
            }
        }
        return board;
    }

    private static int countCellsWithValue(Board board, int expectedValue) {
        int count = 0;
        for (int row = 0; row < board.getSize(); row++) {
            for (int column = 0; column < board.getSize(); column++) {
                if (board.getCell(row, column).getValue() == expectedValue) {
                    count++;
                }
            }
        }
        return count;
    }

    private static class ControlledRandom extends Random {
        private final double[] values;
        private int index;

        ControlledRandom(double... values) {
            this.values = values;
        }

        @Override
        public double nextDouble() {
            return values[index++];
        }
    }
}
