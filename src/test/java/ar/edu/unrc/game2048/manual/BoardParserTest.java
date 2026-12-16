package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import ar.edu.unrc.game2048.model.Board;
import ar.edu.unrc.game2048.model.Cell;
import ar.utils.BoardParser;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class BoardParserTest {

    @Test
    void parsesBoardSize() {
        String[] input = new String[] {" 2 ", "0", " 4", "8 "};
        int expectedSize = 2;

        Board board = BoardParser.parse(input);

        int actualSize = board.getSize();
        assertEquals(expectedSize, actualSize);
    }

    @Test
    void parsesBoardCellValues() {
        String[] input = new String[] {" 2 ", "0", " 4", "8 "};
        Cell expectedTopLeft = new Cell(2);
        Cell expectedTopRight = Cell.EMPTY;
        Cell expectedBottomLeft = new Cell(4);
        Cell expectedBottomRight = new Cell(8);

        Board board = BoardParser.parse(input);

        assertEquals(expectedTopLeft, board.getCell(0, 0));
        assertEquals(expectedTopRight, board.getCell(0, 1));
        assertEquals(expectedBottomLeft, board.getCell(1, 0));
        assertEquals(expectedBottomRight, board.getCell(1, 1));
    }

    @Test
    void parsesSingleCellBoard() {
        String[] input = new String[] {"16"};
        int expectedSize = 1;
        Cell expectedCell = new Cell(16);

        Board board = BoardParser.parse(input);

        assertEquals(expectedSize, board.getSize());
        assertEquals(expectedCell, board.getCell(0, 0));
    }

    @ParameterizedTest(name = "empty or null input: {0}")
    @MethodSource("emptyOrNullInputs")
    void rejectsEmptyOrNullInput(String[] input) {
        assertThrows(IllegalArgumentException.class, () -> BoardParser.parse(input));
    }

    private static Stream<Arguments> emptyOrNullInputs() {
        return Stream.of(
            Arguments.of((Object) null),
            Arguments.of((Object) new String[] {}),
            Arguments.of((Object) new String[] {"", "   ", "\t"}));
    }

    @ParameterizedTest(name = "{0} elements (not a perfect square)")
    @ValueSource(ints = {2, 3, 5, 6})
    void rejectsNonSquareInput(int elementCount) {
        String[] input = new String[elementCount];
        for (int index = 0; index < elementCount; index++) {
            input[index] = "2";
        }

        assertThrows(IllegalArgumentException.class, () -> BoardParser.parse(input));
    }

    @Test
    void rejectsNonNumericValue() {
        String[] input = new String[] {"2", "abc", "4", "8"};

        assertThrows(NumberFormatException.class, () -> BoardParser.parse(input));
    }

    @ParameterizedTest(name = "invalid cell value: {0}")
    @ValueSource(strings = {"3", "-2", "1"})
    void rejectsInvalidCellValue(String invalidValue) {
        String[] input = new String[] {invalidValue};

        assertThrows(IllegalArgumentException.class, () -> BoardParser.parse(input));
    }
}
