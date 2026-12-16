package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.unrc.game2048.Board;
import ar.edu.unrc.game2048.Cell;
import ar.edu.unrc.game2048.Direction;
import ar.edu.unrc.game2048.Game;
import ar.edu.unrc.game2048.Position;
import ar.edu.unrc.game2048.RandomTileSpawner;
import ar.edu.unrc.game2048.TileSpawner;
import ar.edu.unrc.game2048.manual.utils.BoardParser;
import java.util.Random;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class GameTest {

    private static final String VERTICAL_PAIR =
        "2 0 0 0\n"
            + "2 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";
    private static final String HORIZONTAL_PAIR =
        "2 2 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";
    private static final String TOP_LEFT_MERGED =
        "4 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";
    private static final String BOTTOM_LEFT_MERGED =
        "0 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0\n"
            + "4 0 0 0";
    private static final String TOP_RIGHT_MERGED =
        "0 0 0 4\n"
            + "0 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";

    static Stream<Arguments> moveTestCases() {
        return Stream.of(
            Arguments.of("UP merges the vertical pair into top-left", VERTICAL_PAIR, Direction.UP, TOP_LEFT_MERGED, 4),
            Arguments.of("DOWN merges the vertical pair into bottom-left", VERTICAL_PAIR, Direction.DOWN, BOTTOM_LEFT_MERGED, 4),
            Arguments.of("LEFT merges the horizontal pair into top-left", HORIZONTAL_PAIR, Direction.LEFT, TOP_LEFT_MERGED, 4),
            Arguments.of("RIGHT merges the horizontal pair into top-right", HORIZONTAL_PAIR, Direction.RIGHT, TOP_RIGHT_MERGED, 4));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("moveTestCases")
    void moveMergesTilesAndUpdatesScore(
            String scenario, String initialBoardText, Direction direction, String expectedBoardText, int expectedScore) {
        Board board = BoardParser.parse(initialBoardText);
        Board expectedBoard = BoardParser.parse(expectedBoardText);
        Game game = new Game(board);

        game.move(direction);

        assertEquals(expectedBoard, board);
        assertEquals(expectedScore, game.getScore());
    }

    @Test
    void defaultGameStartsWithTwoTiles() {
        Game game = new Game();

        assertEquals(14, game.getBoard().getEmptyPositions().size());
        assertEquals(0, game.getScore());
        assertFalse(game.isLosing());
        assertFalse(game.isWinning());
    }

    @Test
    void rejectsNullDependencies() {
        Board board = new Board(4);

        assertThrows(IllegalArgumentException.class, () -> new RandomTileSpawner(null));
        assertThrows(NullPointerException.class, () -> new Game(board, (TileSpawner) null));
        assertThrows(NullPointerException.class, () -> new Game(board, null, TileSpawner.NONE));
    }

    @Test
    void noMoveOnFullBoardDoesNotAddTile() {
        Board board = new Board(1);
        board.setCell(0, 0, new Cell(2));
        Game game = new Game(board, new RandomTileSpawner(new Random(1)));

        boolean moved = game.move(Direction.LEFT);

        assertFalse(moved);
        assertFalse(game.hasEmptyCells());
    }

    @Test
    void spawnedTileUsesIndexProvidedBySpawner() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        Position expectedPosition = board.getEmptyPositions().stream().skip(11).findFirst().get();
        TileSpawner fixedSpawner =
            new TileSpawner() {
                @Override
                public Cell nextCell() {
                    return new Cell(2);
                }

                @Override
                public int nextIndex(int bound) {
                    return 11;
                }
            };
        Game game = new Game(board, fixedSpawner);

        boolean moved = game.move(Direction.RIGHT);

        assertTrue(moved);
        assertEquals(2, board.getCell(expectedPosition.row, expectedPosition.col).getValue());
    }

    @ParameterizedTest(name = "random value {0} spawns tile {1}")
    @CsvSource({"0.95, 4", "0.90, 4", "0.80, 2"})
    void randomSpawnerUsesProbabilityBoundary(double randomValue, int expectedTileValue) {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        Random controlledRandom = new ControlledRandom(0.0, randomValue);
        Game game = new Game(board, new RandomTileSpawner(controlledRandom));

        boolean moved = game.move(Direction.RIGHT);

        assertTrue(moved);
        int spawnedTilesWithExpectedValue = countCellsWithValue(board, expectedTileValue);
        assertTrue(spawnedTilesWithExpectedValue >= 1, "Expected at least one spawned tile with value " + expectedTileValue);
    }

    @Test
    void scoreAccumulatesAcrossMoves() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(4));
        board.setCell(0, 1, new Cell(4));
        board.setCell(0, 2, new Cell(8));
        board.setCell(0, 3, new Cell(16));
        Game game = new Game(board);

        assertTrue(game.move(Direction.LEFT));
        assertEquals(8, game.getScore());

        assertTrue(game.move(Direction.LEFT));
        assertEquals(24, game.getScore());

        assertTrue(game.move(Direction.LEFT));
        assertEquals(56, game.getScore());
        assertEquals(32, board.getCell(0, 0).getValue());
    }

    @Test
    void gamesWithSameSeedFollowSameMoveSequence() {
        Game firstGame = new Game(new Board(4), new RandomTileSpawner(new Random(123L)));
        Game secondGame = new Game(new Board(4), new RandomTileSpawner(new Random(123L)));
        firstGame.getBoard().setCell(0, 0, new Cell(2));
        secondGame.getBoard().setCell(0, 0, new Cell(2));

        assertEquals(firstGame.getBoard(), secondGame.getBoard());

        for (Direction direction : Direction.values()) {
            firstGame.move(direction);
            secondGame.move(direction);
        }

        assertEquals(firstGame.getBoard(), secondGame.getBoard());
    }

    @Test
    void isWinningWhenBoardContains2048() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2048));

        assertTrue(new Game(board).isWinning());
    }

    @Test
    void isNotWinningOnEmptyBoard() {
        assertFalse(new Game(new Board()).isWinning());
    }

    @Test
    void isFullWhenNoEmptyCellsRemain() {
        Board board = new Board(4);
        fillCheckerboard(board);

        assertTrue(new Game(board).isFull());
    }

    @ParameterizedTest(name = "board size: {0}")
    @ValueSource(ints = {2, 3, 5})
    void isFullWorksForNonStandardSizes(int size) {
        Board board = new Board(size);

        assertFalse(new Game(board).isFull());

        fillCheckerboard(board);

        assertTrue(new Game(board).isFull(), "size " + size);
    }

    @ParameterizedTest(name = "board size: {0}")
    @ValueSource(ints = {2, 3, 5, 6})
    void isLosingWorksForNonStandardSizes(int size) {
        Board board = new Board(size);
        fillCheckerboard(board);

        assertTrue(new Game(board).isLosing(), "size " + size);
    }

    @Test
    void isLosingWhenBoardIsFullAndNoMergeIsPossible() {
        Board board = new Board(2);
        board.setCell(0, 0, new Cell(2));
        board.setCell(0, 1, new Cell(4));
        board.setCell(1, 0, new Cell(8));
        board.setCell(1, 1, new Cell(16));

        assertTrue(new Game(board).isLosing());
        for (Direction direction : Direction.values()) {
            assertFalse(board.move(direction).isMoved());
        }
    }

    @Test
    void fullBoardWithPossibleMergeIsNotLosing() {
        for (int size : new int[] {2, 3, 5}) {
            Board board = new Board(size);
            fillCheckerboard(board);
            board.setCell(0, 1, new Cell(2));

            assertTrue(new Game(board).isFull());
            assertFalse(new Game(board).isLosing(), "size " + size);
        }
    }

    @Test
    void reaching2048WinsOnNonStandardSizes() {
        for (int size : new int[] {2, 3, 5}) {
            Board board = new Board(size);
            board.setCell(0, 0, new Cell(1024));
            board.setCell(0, 1, new Cell(1024));
            Game game = new Game(board);

            assertFalse(game.isWinning());
            assertTrue(game.move(Direction.LEFT));

            assertEquals(2048, board.getCell(0, 0).getValue());
            assertTrue(game.isWinning(), "size " + size);
            assertEquals(2048, game.getScore());
            assertTrue(board.repOK());
        }
    }

    @Test
    void fullBoardWith2048IsWinning() {
        for (int size : new int[] {3, 5}) {
            Board board = new Board(size);
            fillCheckerboard(board);
            board.setCell(size - 1, size - 1, new Cell(2048));

            assertTrue(new Game(board).isFull());
            assertTrue(new Game(board).isWinning(), "size " + size);
        }
    }

    @Test
    void seededGameCanContainWinningTile() {
        Game game = new Game(new Board(4), new RandomTileSpawner(new Random(3L)));
        game.getBoard().setCell(2, 2, new Cell(2048));

        assertTrue(game.isWinning());
        assertFalse(game.isLosing());
    }

    @Test
    void seededGameCanBeInLosingState() {
        Board losingBoard = new Board(4);
        fillCheckerboard(losingBoard);
        Game game = new Game(losingBoard, new RandomTileSpawner(new Random(3L)));

        assertTrue(game.isLosing());
    }

    private static void fillCheckerboard(Board board) {
        for (int row = 0; row < board.getSize(); row++) {
            for (int column = 0; column < board.getSize(); column++) {
                int value = ((row + column) % 2 == 0) ? 2 : 4;
                board.setCell(row, column, new Cell(value));
            }
        }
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
