package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.unrc.game2048.model.Board;
import ar.edu.unrc.game2048.model.Cell;
import ar.edu.unrc.game2048.model.Direction;
import ar.edu.unrc.game2048.manual.utils.BoardParser;
import ar.edu.unrc.game2048.manual.utils.Seeder;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class BoardTest {

    private final Seeder seeder = new Seeder();

    @ParameterizedTest(name = "invalid size: {0}")
    @ValueSource(ints = {0, -1, -5, 301, 400})
    void rejectsInvalidBoardSize(int invalidSize) {
        assertThrows(IllegalArgumentException.class, () -> new Board(invalidSize));
    }

    @Test
    void copyConstructorCopiesBoardState() {
        Board board = new Board(4);
        seeder.fillWithRandomTiles(board, 5);

        Board copiedBoard = new Board(board);

        assertEquals(board, copiedBoard);
    }

    @ParameterizedTest(name = "out of bounds: ({0}, {1})")
    @CsvSource({"-1, 2", "4, 2", "2, -1", "2, 4", "4, 0", "0, 4"})
    void setCellRejectsOutOfBoundsPosition(int row, int column) {
        Board board = new Board(4);
        Cell cell = new Cell(2);

        IndexOutOfBoundsException error =
            assertThrows(IndexOutOfBoundsException.class, () -> board.setCell(row, column, cell));

        assertEquals(
            "Position (" + row + ", " + column + ") is outside the 4x4 board",
            error.getMessage());
    }

    @ParameterizedTest(name = "valid position: ({0}, {1})")
    @CsvSource({"0, 0", "3, 3", "0, 3", "3, 0"})
    void setCellStoresValueAtValidPosition(int row, int column) {
        Board board = new Board(4);
        Cell cell = new Cell(2);

        board.setCell(row, column, cell);

        assertEquals(cell, board.getCell(row, column));
    }

    @ParameterizedTest(name = "out of bounds: ({0}, {1})")
    @CsvSource({"-1, 0", "4, 0", "0, -1", "0, 4"})
    void getCellRejectsOutOfBoundsPosition(int row, int column) {
        Board board = new Board();

        IndexOutOfBoundsException error =
            assertThrows(IndexOutOfBoundsException.class, () -> board.getCell(row, column));

        assertEquals(
            "Position (" + row + ", " + column + ") is outside the 4x4 board",
            error.getMessage());
    }

    @Test
    void equalsReturnsFalseWhenBoardStateDiffers() {
        Board board = new Board(4);
        Board differentBoard = new Board(4);
        differentBoard.setCell(0, 0, new Cell(2));

        assertFalse(board.equals(differentBoard));
    }

    @ParameterizedTest(name = "move {2} from ({0},{1}) changes board: {3}")
    @CsvSource({"0, 0, RIGHT, true", "0, 3, RIGHT, false", "0, 0, UP, false", "3, 0, UP, true"})
    void moveReportsWhetherBoardChanged(int row, int column, Direction direction, boolean expectedMoved) {
        Board board = new Board(4);
        board.setCell(row, column, new Cell(2));

        boolean moved = board.move(direction).isMoved();

        assertEquals(expectedMoved, moved);
    }

    @ParameterizedTest(name = "null cell at ({0}, {1})")
    @CsvSource({"0, 0", "99, 99"})
    void setCellRejectsNullCell(int row, int column) {
        Board board = new Board(4);

        assertThrows(IllegalArgumentException.class, () -> board.setCell(row, column, null));
    }

    @ParameterizedTest(name = "valid boundary size: {0}")
    @ValueSource(ints = {1, Board.MAX_SIZE})
    void acceptsBoundaryBoardSizes(int size) {
        Board board = new Board(size);

        assertEquals(size, board.getSize());
    }

    @Test
    void copyConstructorRejectsNullBoard() {
        assertThrows(IllegalArgumentException.class, () -> new Board((Board) null));
    }

    @Test
    void equalsIsReflexive() {
        Board board = new Board(4);

        assertTrue(board.equals(board));
    }

    @Test
    void copyHasSameHashCodeAsOriginal() {
        Board board = new Board(4);
        seeder.fillWithRandomTiles(board, 5);

        Board copiedBoard = new Board(board);

        assertEquals(board.hashCode(), copiedBoard.hashCode());
    }

    @ParameterizedTest(name = "not equal to: {0}")
    @MethodSource("nonEqualBoardCandidates")
    void equalsReturnsFalseForDifferentObjects(Object other) {
        Board board = new Board(4);

        assertFalse(board.equals(other));
    }

    private static Stream<Object> nonEqualBoardCandidates() {
        return Stream.of(null, "not a board", new Board(2));
    }

    private static final String FULL_COLUMN =
        "2 0 0 0\n"
            + "4 0 0 0\n"
            + "8 0 0 0\n"
            + "16 0 0 0";
    private static final String FULL_ROW =
        "2 4 8 16\n"
            + "0 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";
    private static final String BOTTOM_COLUMN_PAIR =
        "0 0 0 0\n"
            + "0 0 0 0\n"
            + "2 0 0 0\n"
            + "4 0 0 0";
    private static final String COMPACTED_TOP_COLUMN =
        "2 0 0 0\n"
            + "4 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";
    private static final String RIGHT_ROW_PAIR =
        "0 0 2 4\n"
            + "0 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";
    private static final String COMPACTED_LEFT_ROW =
        "2 4 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";
    private static final String DOUBLE_PAIR_COLUMN =
        "2 0 0 0\n"
            + "2 0 0 0\n"
            + "4 0 0 0\n"
            + "4 0 0 0";
    private static final String MERGED_TOP_COLUMN =
        "4 0 0 0\n"
            + "8 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";
    private static final String DOUBLE_PAIR_ROW =
        "2 2 4 4\n"
            + "0 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";
    private static final String MERGED_LEFT_ROW =
        "4 8 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0\n"
            + "0 0 0 0";

    static Stream<Arguments> boardAfterMoveCases() {
        return Stream.of(
            Arguments.of("RIGHT preserves tile order", COMPACTED_LEFT_ROW, Direction.RIGHT, RIGHT_ROW_PAIR),
            Arguments.of("UP keeps a full column unchanged", FULL_COLUMN, Direction.UP, FULL_COLUMN),
            Arguments.of("UP compacts tiles from the bottom", BOTTOM_COLUMN_PAIR, Direction.UP, COMPACTED_TOP_COLUMN),
            Arguments.of("UP merges two pairs in one column", DOUBLE_PAIR_COLUMN, Direction.UP, MERGED_TOP_COLUMN),
            Arguments.of("LEFT keeps a full row unchanged", FULL_ROW, Direction.LEFT, FULL_ROW),
            Arguments.of("LEFT compacts tiles from the right", RIGHT_ROW_PAIR, Direction.LEFT, COMPACTED_LEFT_ROW),
            Arguments.of("LEFT merges two pairs in one row", DOUBLE_PAIR_ROW, Direction.LEFT, MERGED_LEFT_ROW));
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("boardAfterMoveCases")
    void moveUpdatesBoardState(
            String scenario, String initialBoardText, Direction direction, String expectedBoardText) {
        Board board = BoardParser.parse(initialBoardText);
        Board expectedBoard = BoardParser.parse(expectedBoardText);

        board.move(direction);

        assertEquals(expectedBoard, board);
    }

    @Test
    void moveRejectsNullDirection() {
        Board board = new Board(4);

        assertThrows(IllegalArgumentException.class, () -> board.move(null));
    }

    @Test
    void boardWithTilesSatisfiesRepresentationInvariant() {
        Board board = new Board(2);
        board.setCell(0, 0, new Cell(2));

        assertTrue(board.repOK());
    }

    @Test
    void hashCodeIsNonZeroForBoard() {
        Board board = new Board(2);

        assertNotEquals(0, board.hashCode());
    }

    @Test
    void toStringFormatsGridWithBorders() {
        Board board = new Board(2);
        board.setCell(0, 0, new Cell(2));
        String expectedBoardText =
            "+-----+-----+\n"
                + "|    2|     |\n"
                + "+-----+-----+\n"
                + "|     |     |\n"
                + "+-----+-----+\n";

        assertEquals(expectedBoardText, board.toString());
    }
}
