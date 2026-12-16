package ar.edu.unrc.game2048.manual;

import ar.edu.unrc.game2048.*;
import ar.edu.unrc.game2048.manual.utils.Seeder;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class BoardTest {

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

    @ParameterizedTest(name = "setCell con null en ({0}, {1}) lanza IllegalArgumentException")
    @CsvSource({
        "0, 0",
        "99, 99"
    })
    public void setCellNullThrowsIllegalArgumentTest(int row, int col) {
        Board board = new Board(4);
        assertThrows(IllegalArgumentException.class, () -> board.setCell(row, col, null));
    }

    @Test
    public void moveOnDeterministicBoardDoesNotAddTileTest() {
        Board board = new Board(4);
        board.setCell(0, 3, new Cell(2));
        assertTrue(board.move(Direction.LEFT).isMoved());
        assertEquals(1, 16 - board.getEmptyPositions().size());
    }

    @ParameterizedTest(name = "move({0}) en tablero vacío retorna false")
    @EnumSource(Direction.class)
    public void moveReturnsFalseInEveryDirectionTest(Direction direction) {
        Board board = new Board(4);
        assertFalse(board.move(direction).isMoved());
    }

    @ParameterizedTest(name = "Tablero con tamaño límite válido {0}")
    @ValueSource(ints = {1, Board.MAX_SIZE})
    public void validBoundarySizesTest(int size) {
        assertEquals(size, new Board(size).getSize());
    }

    @Test
    public void copyNullBoardThrowsIllegalArgumentTest() {
        assertThrows(IllegalArgumentException.class, () -> new Board((Board) null));
    }

    @Test
    public void boardEqualsReflexiveAndHashCodeTest() {
        Board board = new Board(4);
        assertTrue(board.equals(board));
        assertEquals(board.hashCode(), new Board(board).hashCode());
    }

    @ParameterizedTest(name = "equals retorna false para {0}")
    @MethodSource("nonEqualBoardCandidates")
    public void boardEqualsReturnsFalseForNonEqualObjectsTest(Object other) {
        Board board = new Board(4);
        assertFalse(board.equals(other));
    }

    private static Stream<Object> nonEqualBoardCandidates() {
        return Stream.of(null, "not a board", new Board(2));
    }

}
