package ar.edu.unrc.game2048.manual;

import ar.edu.unrc.game2048.*;
import ar.edu.unrc.game2048.manual.utils.BoardParser;
import ar.edu.unrc.game2048.manual.utils.Seeder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Random;
import java.util.Set;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

    private static final String VERTICAL_PAIR =
            "2 0 0 0\n" +
            "2 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";
    private static final String HORIZONTAL_PAIR =
            "2 2 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";
    private static final String TOP_LEFT_MERGED =
            "4 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";
    private static final String BOTTOM_LEFT_MERGED =
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "4 0 0 0";
    private static final String TOP_RIGHT_MERGED =
            "0 0 0 4\n" +
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";

    private final Seeder seeder = new Seeder();

    @ParameterizedTest(name = "Tablero con tamaño inválido {0} lanza IllegalArgumentException")
    @ValueSource(ints = {0, -1, -5, 301, 400})
    public void invalidBoardTest(int invalidSize) {
        assertThrows(IllegalArgumentException.class, () -> new Board(invalidSize));
    }

    @Test
    public void copyABoardTest() {
        Board board = new Board(4);
        seeder.seederBoard(board, 5);
        Board copyOfBoard = new Board(board);
        assertEquals(board, copyOfBoard);
    }

    static Stream<Arguments> moveTestCases() {
        return Stream.of(
            Arguments.of("Move UP merges (0,0) and (1,0) into (0,0)", VERTICAL_PAIR, Direction.UP, TOP_LEFT_MERGED, 4),
            Arguments.of("Move DOWN merges (0,0) and (1,0) into (3,0)", VERTICAL_PAIR, Direction.DOWN, BOTTOM_LEFT_MERGED, 4),
            Arguments.of("Move LEFT merges (0,0) and (0,1) into (0,0)", HORIZONTAL_PAIR, Direction.LEFT, TOP_LEFT_MERGED, 4),
            Arguments.of("Move RIGHT merges (0,0) and (0,1) into (0,3)", HORIZONTAL_PAIR, Direction.RIGHT, TOP_RIGHT_MERGED, 4)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("moveTestCases")
    public void testMoveInGame(String testName, String initialBoardStr, Direction direction, String expectedBoardStr, int expectedScore) {
        Board actualBoard = BoardParser.parse(initialBoardStr);
        Board expectedBoard = BoardParser.parse(expectedBoardStr);

        Game game = new Game(actualBoard);
        game.move(direction);
        assertEquals(expectedBoard, actualBoard);
        assertEquals(expectedScore, game.getScore());
    }

    @ParameterizedTest(name = "setCell fuera de límites ({0}, {1}) lanza IndexOutOfBoundsException")
    @CsvSource({
        "-1, 2",
        "4, 2",
        "2, -1",
        "2, 4",
        "4, 0",
        "0, 4"
    })
    public void setCellOutOfBoundsTest(int row, int col) {
        Board board = new Board(4);
        Cell cell = new Cell(2);
        IndexOutOfBoundsException ex = assertThrows(
            IndexOutOfBoundsException.class,
            () -> board.setCell(row, col, cell)
        );
        assertEquals("Position (" + row + ", " + col + ") is outside the 4x4 board", ex.getMessage());
    }

    @ParameterizedTest(name = "setCell en posición válida ({0}, {1})")
    @CsvSource({
        "0, 0",
        "3, 3",
        "0, 3",
        "3, 0"
    })
    public void setCellValidPositionsTest(int row, int col) {
        Board board = new Board(4);
        Cell cell = new Cell(2);
        board.setCell(row, col, cell);
        assertEquals(cell, board.getCell(row, col));
    }

    @ParameterizedTest(name = "getCell fuera de límites ({0}, {1}) lanza IndexOutOfBoundsException")
    @CsvSource({
        "-1, 0",
        "4, 0",
        "0, -1",
        "0, 4"
    })
    public void testBoardIndexOutOfBoundsException(int row, int col) {
        Board board = new Board();
        IndexOutOfBoundsException ex = assertThrows(IndexOutOfBoundsException.class, () -> {
            board.getCell(row, col);
        });
        assertEquals("Position (" + row + ", " + col + ") is outside the 4x4 board", ex.getMessage());
    }

    @Test
    public void testBoardEqualsDifferentBoardState() {
        Board first = new Board(4);
        Board second = new Board(4);
        second.setCell(0, 0, new Cell(2));
        assertFalse(first.equals(second));
    }

    @Test
    public void testBoardIsWinningBoard() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2048));
        boolean isWinning = new Game(board).isWinning();
        assertTrue(isWinning);
    }

    @Test
    public void testBoardIsNotWinningBoard() {
        Board board = new Board();
        boolean isWinning = new Game(board).isWinning();
        assertFalse(isWinning);
    }

    @Test
    public void testBoardIsFull() {
        Board board = new Board(4);
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                board.setCell(i, j, new Cell(2));
            }
        }
        boolean isFull = new Game(board).isFull();
        assertTrue(isFull);
    }

    @Test
    public void testBoardIsNotFull() {
        Board board = new Board();
        boolean isFull = new Game(board).isFull();
        assertFalse(isFull);
    }

    @ParameterizedTest(name = "move({2}) con ficha en ({0},{1}) retorna {3}")
    @CsvSource({
        "0, 0, RIGHT, true",
        "0, 3, RIGHT, false",
        "0, 0, UP,    false",
        "3, 0, UP,    true"
    })
    public void testMoveReturnsWhetherBoardChanges(int row, int col, Direction direction, boolean expectedResult) {
        Board board = new Board(4);
        board.setCell(row, col, new Cell(2));
        assertEquals(expectedResult, board.move(direction).isMoved());
    }

    @Test
    public void testAddRandomTileOnFullBoardDoesNothing() {
        Board board = new Board(1);
        board.setCell(0, 0, new Cell(2));
        Game game = new Game(board, new RandomTileSpawner(new Random(1)));
        assertFalse(game.move(Direction.LEFT));
        assertFalse(new Game(board).hasEmptyCells());
    }

    @Test
    public void testAddRandomTileSelectsPositionUsingRandomIndex() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        Position expectedPosition = board.getEmptyPositions().stream()
                .skip(11)
                .findFirst()
                .get();
        Random controlledRandom = new ControlledRandom(0.75, 0.1);
        Game game = new Game(board, new RandomTileSpawner(controlledRandom));
        assertTrue(game.move(Direction.RIGHT));
        assertEquals(2, board.getCell(expectedPosition.row, expectedPosition.col).getValue());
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

    @ParameterizedTest(name = "Probabilidad random {0} genera ficha con valor {1}")
    @CsvSource({
        "0.95, 4",
        "0.90, 4",
        "0.80, 2"
    })
    public void testAddRandomTileProbabilityBoundary(double randomVal, int expectedValue) {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        Random mockRandom = new ControlledRandom(0.0, randomVal);
        Game game = new Game(board, new RandomTileSpawner(mockRandom));

        assertTrue(game.move(Direction.RIGHT));

        int countExpected = 0;
        for (int i = 0; i < board.getSize(); i++) {
            for (int j = 0; j < board.getSize(); j++) {
                if (board.getCell(i, j).getValue() == expectedValue) {
                    countExpected++;
                }
            }
        }
        assertTrue(countExpected >= 1, "Debe haber generado la ficha esperada");
    }

    @Test
    public void setCellNullThrowsIllegalArgumentTest() {
        Board board = new Board(4);
        assertThrows(IllegalArgumentException.class, () -> board.setCell(0, 0, null));
        assertThrows(IllegalArgumentException.class, () -> board.setCell(99, 99, null));
    }

    @Test
    public void moveDoesNotConsumeRandomSequenceOfBoardTest() {
        Game a = new Game(new Board(4), new RandomTileSpawner(new Random(123L)));
        Game b = new Game(new Board(4), new RandomTileSpawner(new Random(123L)));
        a.getBoard().setCell(0, 0, new Cell(2));
        b.getBoard().setCell(0, 0, new Cell(2));
        assertEquals(a.getBoard(), b.getBoard());
        for (Direction d : Direction.values()) {
            a.move(d);
            b.move(d);
        }
        assertEquals(a.getBoard(), b.getBoard());
    }
    
    private void fillCheckerboard(Board board) {
        for (int r = 0; r < board.getSize(); r++) {
            for (int c = 0; c < board.getSize(); c++) {
                board.setCell(r, c, new Cell(((r + c) % 2 == 0) ? 2 : 4));
            }
        }
    }

    @ParameterizedTest(name = "isFull en tamaño no estándar {0}")
    @ValueSource(ints = {2, 3, 5})
    public void isFullInNonStandardSizesTest(int size) {
        Board board = new Board(size);
        assertFalse(new Game(board).isFull());
        fillCheckerboard(board);
        assertTrue(new Game(board).isFull(), "size " + size);
    }

    @ParameterizedTest(name = "isLosingBoard en tamaño no estándar {0}")
    @ValueSource(ints = {2, 3, 5, 6})
    public void losingBoardInNonStandardSizesTest(int size) {
        Board board = new Board(size);
        fillCheckerboard(board);
        assertTrue(new Game(board).isLosing(), "size " + size);
    }

    @Test
    public void losingBoard2x2AllDifferentTest() {
        Board board = new Board(2);
        board.setCell(0, 0, new Cell(2));
        board.setCell(0, 1, new Cell(4));
        board.setCell(1, 0, new Cell(8));
        board.setCell(1, 1, new Cell(16));
        assertTrue(new Game(board).isLosing());
        for (Direction d : Direction.values()) {
            assertFalse(board.move(d).isMoved());
        }
    }

    @Test
    public void fullBoardWithPossibleMergeIsNotLosingInOtherSizesTest() {
        for (int size : new int[] {2, 3, 5}) {
            Board board = new Board(size);
            fillCheckerboard(board);
            board.setCell(0, 1, new Cell(2)); // ahora (0,0) y (0,1) pueden mergear
            assertTrue(new Game(board).isFull());
            assertFalse(new Game(board).isLosing(), "size " + size);
        }
    }

    @Test
    public void winningBoardInNonStandardSizesTest() {
        for (int size : new int[] {2, 3, 5}) {
            Board board = new Board(size);
            assertFalse(new Game(board).isWinning());
            board.setCell(0, 0, new Cell(1024));
            board.setCell(0, 1, new Cell(1024));
            assertFalse(new Game(board).isWinning());
            Game game = new Game(board);
            assertTrue(game.move(Direction.LEFT));
            assertEquals(2048, board.getCell(0, 0).getValue());
            assertTrue(new Game(board).isWinning(), "size " + size);
            assertEquals(2048, game.getScore());
            assertTrue(board.repOK());
        }
    }

    @Test
    public void winningAndFullBoardInNonStandardSizesTest() {
        for (int size : new int[] {3, 5}) {
            Board board = new Board(size);
            fillCheckerboard(board);
            board.setCell(size - 1, size - 1, new Cell(2048));
            assertTrue(new Game(board).isFull());
            assertTrue(new Game(board).isWinning(), "size " + size);
        }
    }

    @Test
    public void accumulatedScoreGreaterThanDefaultSizeTest() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(4));
        board.setCell(0, 1, new Cell(4));
        board.setCell(0, 2, new Cell(8));
        board.setCell(0, 3, new Cell(16));
        Game game = new Game(board);
        assertTrue(game.move(Direction.LEFT));   // 4+4 -> 8
        assertEquals(8, game.getScore());
        assertTrue(game.move(Direction.LEFT));   // 8+8 -> 16
        assertEquals(24, game.getScore());
        assertTrue(game.move(Direction.LEFT));   // 16+16 -> 32
        assertEquals(56, game.getScore());
        assertEquals(32, board.getCell(0, 0).getValue());
        assertTrue(game.getScore() > Board.DEFAULT_SIZE);
        assertTrue(board.repOK());
    }

    @Test
    public void moveOnDeterministicBoardDoesNotAddTileTest() {
        Board board = new Board(4);
        board.setCell(0, 3, new Cell(2));
        assertTrue(board.move(Direction.LEFT).isMoved());
        assertEquals(1, 16 - board.getEmptyPositions().size());
    }

    @Test
    public void moveReturnsFalseInEveryDirectionTest() {
        Board board = new Board(4);
        assertFalse(board.move(Direction.UP).isMoved());
        assertFalse(board.move(Direction.DOWN).isMoved());
        assertFalse(board.move(Direction.LEFT).isMoved());
        assertFalse(board.move(Direction.RIGHT).isMoved());
    }

    @Test
    public void nonDeterministicBoardCanWinTest() {
        Game game = new Game(new Board(4), new RandomTileSpawner(new Random(3L)));
        game.getBoard().setCell(2, 2, new Cell(2048));
        assertTrue(game.isWinning());
        assertFalse(game.isLosing());
    }

    @Test
    public void nonDeterministicBoardCanLoseTest() {
        Board losing = new Board(4);
        fillCheckerboard(losing);
        Game game = new Game(losing, new RandomTileSpawner(new Random(3L)));
        assertTrue(game.isLosing());
    }

    @Test
    public void nullRandomThrowsTest() {
        assertThrows(IllegalArgumentException.class, () -> new RandomTileSpawner(null));
        assertThrows(NullPointerException.class, () -> new Game(new Board(4), (TileSpawner) null));
        assertThrows(NullPointerException.class, () -> new Game(new Board(4), null, TileSpawner.NONE));
    }

    @Test
    public void boardBoundarySizesAndNullCopyTest() {
        assertEquals(1, new Board(1).getSize());
        assertEquals(Board.MAX_SIZE, new Board(Board.MAX_SIZE).getSize());
        assertThrows(IllegalArgumentException.class, () -> new Board((Board) null));

        Board board = new Board(4);
        assertTrue(board.equals(board));
        assertEquals(board.hashCode(), new Board(board).hashCode());
        assertFalse(board.equals(null));
        assertFalse(board.equals("not a board"));
        assertFalse(board.equals(new Board(2)));
    }

    @Test
    public void defaultGameStartsWithTwoTilesTest() {
        Game game = new Game();
        assertEquals(14, game.getBoard().getEmptyPositions().size());
        assertEquals(0, game.getScore());
        assertFalse(game.isLosing());
        assertFalse(game.isWinning());
    }
}
