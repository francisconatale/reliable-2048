package ar.edu.unrc.game2048.manual;

import ar.edu.unrc.game2048.Board;
import ar.edu.unrc.game2048.Cell;
import ar.utils.BoardParser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class BoardParserTest {

    @Test
    public void parseValidBoardWithZerosAndWhitespaceTest() {
        Board board = BoardParser.parse(new String[]{" 2 ", "0", " 4", "8 "});

        assertEquals(2, board.getSize());
        assertEquals(new Cell(2), board.getCell(0, 0));
        assertEquals(Cell.EMPTY, board.getCell(0, 1));
        assertEquals(new Cell(4), board.getCell(1, 0));
        assertEquals(new Cell(8), board.getCell(1, 1));
    }

    @Test
    public void parseSingleCellBoardTest() {
        Board board = BoardParser.parse(new String[]{"16"});

        assertEquals(1, board.getSize());
        assertEquals(new Cell(16), board.getCell(0, 0));
    }

    @ParameterizedTest(name = "parse con entrada vacía o null lanza IllegalArgumentException")
    @MethodSource("emptyOrNullInputs")
    public void parseNullOrEmptyThrowsIllegalArgumentTest(String[] input) {
        assertThrows(IllegalArgumentException.class, () -> BoardParser.parse(input));
    }

    private static Stream<Arguments> emptyOrNullInputs() {
        return Stream.of(
            Arguments.of((Object) null),
            Arguments.of((Object) new String[]{}),
            Arguments.of((Object) new String[]{"", "   ", "\t"})
        );
    }

    @ParameterizedTest(name = "parse con {0} elementos (no cuadrado perfecto) lanza IllegalArgumentException")
    @ValueSource(ints = {2, 3, 5, 6})
    public void parseNonSquareLengthThrowsIllegalArgumentTest(int count) {
        String[] input = new String[count];
        for (int i = 0; i < count; i++) {
            input[i] = "2";
        }
        assertThrows(IllegalArgumentException.class, () -> BoardParser.parse(input));
    }

    @Test
    public void parseNonNumericValueThrowsNumberFormatTest() {
        assertThrows(NumberFormatException.class, () -> BoardParser.parse(new String[]{"2", "abc", "4", "8"}));
    }

    @ParameterizedTest(name = "parse con valor de celda inválido {0} lanza IllegalArgumentException")
    @ValueSource(strings = {"3", "-2", "1"})
    public void parseInvalidCellValueThrowsIllegalArgumentTest(String invalidValue) {
        assertThrows(IllegalArgumentException.class, () -> BoardParser.parse(new String[]{invalidValue}));
    }
}
