package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ar.edu.unrc.game2048.Board;
import ar.edu.unrc.game2048.Direction;
import ar.edu.unrc.game2048.Game;
import ar.edu.unrc.game2048.manual.utils.BoardParser;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class MoveStrategyTest {

    private static final String FULL_COLUMN =
            "2 0 0 0\n" +
            "4 0 0 0\n" +
            "8 0 0 0\n" +
            "16 0 0 0";
    private static final String FULL_ROW =
            "2 4 8 16\n" +
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";
    private static final String BOTTOM_COLUMN_PAIR =
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "2 0 0 0\n" +
            "4 0 0 0";
    private static final String COMPACTED_TOP_COLUMN =
            "2 0 0 0\n" +
            "4 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";
    private static final String RIGHT_ROW_PAIR =
            "0 0 2 4\n" +
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";
    private static final String COMPACTED_LEFT_ROW =
            "2 4 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";
    private static final String DOUBLE_PAIR_COLUMN =
            "2 0 0 0\n" +
            "2 0 0 0\n" +
            "4 0 0 0\n" +
            "4 0 0 0";
    private static final String MERGED_TOP_COLUMN =
            "4 0 0 0\n" +
            "8 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";
    private static final String DOUBLE_PAIR_ROW =
            "2 2 4 4\n" +
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";
    private static final String MERGED_LEFT_ROW =
            "4 8 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";
    private static final String SHIFTED_RIGHT_ROW =
            "0 0 2 4\n" +
            "0 0 0 0\n" +
            "0 0 0 0\n" +
            "0 0 0 0";

     static Stream<Arguments> strategyTestCases() {
        return Stream.of(
            Arguments.of("RIGHT preserves order", COMPACTED_LEFT_ROW, Direction.RIGHT, SHIFTED_RIGHT_ROW, 0),
            Arguments.of("UP fills column without dropping last cell", FULL_COLUMN, Direction.UP, FULL_COLUMN, 0),
            Arguments.of("UP compacts cells from bottom", BOTTOM_COLUMN_PAIR, Direction.UP, COMPACTED_TOP_COLUMN, 0),
            Arguments.of("UP merges pairs at column boundary", DOUBLE_PAIR_COLUMN, Direction.UP, MERGED_TOP_COLUMN, 12),
            Arguments.of("LEFT fills row without dropping last cell", FULL_ROW, Direction.LEFT, FULL_ROW, 0),
            Arguments.of("LEFT compacts cells from right", RIGHT_ROW_PAIR, Direction.LEFT, COMPACTED_LEFT_ROW, 0),
            Arguments.of("LEFT merges pairs at row boundary", DOUBLE_PAIR_ROW, Direction.LEFT, MERGED_LEFT_ROW, 12)
        );
    }
    
    @ParameterizedTest(name = "{0}")
    @MethodSource("strategyTestCases")
    public void testMoveStrategy(String name, String initialStr, Direction direction, String expectedStr, int expectedScore) {
        Board actual = BoardParser.parse(initialStr);
        Board expected = BoardParser.parse(expectedStr);

        Game game = new Game(actual);
        game.move(direction);

        assertEquals(expected, actual);
        assertEquals(expectedScore, game.getScore());
    }

   
}
