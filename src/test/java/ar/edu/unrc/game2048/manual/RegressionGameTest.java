package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.unrc.game2048.model.Board;
import ar.edu.unrc.game2048.model.Direction;
import ar.edu.unrc.game2048.model.Game;
import ar.edu.unrc.game2048.model.RandomTileSpawner;
import ar.edu.unrc.game2048.manual.utils.BoardParser;
import org.junit.jupiter.api.Test;

public class RegressionGameTest {

    private static final String BOARD_WITH_MERGEABLE_COLUMN =
        "16 8 0 0\n"
            + "4 2 0 0\n"
            + "8 2 0 0\n"
            + "0 2 0 0";

    @Test
    void moveDownMergesColumn() {
        Board board = BoardParser.parse(BOARD_WITH_MERGEABLE_COLUMN);
        String expectedBoardText =
            "0 0 0 0\n"
                + "16 8 0 0\n"
                + "4 2 0 0\n"
                + "8 4 0 0";
        Board expectedBoard = BoardParser.parse(expectedBoardText);
        Game game = new Game(board);

        game.move(Direction.DOWN);

        assertEquals(expectedBoard, board);
    }

    @Test
    void moveDownUpdatesScore() {
        Board board = BoardParser.parse(BOARD_WITH_MERGEABLE_COLUMN);
        int expectedScore = 4;
        Game game = new Game(board);

        game.move(Direction.DOWN);

        assertEquals(expectedScore, game.getScore());
    }

    @Test
    void fullBoardWithSinglePossibleMergeIsNotLosing() {
        Board board =
            BoardParser.parse(
                "2 8 4 2\n"
                    + "4 2 8 4\n"
                    + "8 4 2 4\n"
                    + "4 2 4 2");

        assertFalse(new Game(board).isLosing());
    }

    @Test
    void fullBoardWithMergeInLastRowIsNotLosing() {
        Board board =
            BoardParser.parse(
                "2 8 4 2\n"
                    + "4 2 8 4\n"
                    + "8 4 2 4\n"
                    + "4 2 4 4");

        assertFalse(new Game(board).isLosing());
    }

    @Test
    void fullBoardWithMergeInLastColumnIsNotLosing() {
        Board board =
            BoardParser.parse(
                "2 8 2 2\n"
                    + "4 2 8 4\n"
                    + "8 4 2 4\n"
                    + "4 2 8 4");

        assertFalse(new Game(board).isLosing());
    }

    @Test
    void moveOnFullBoardLeavesBoardFull() {
        Board board =
            BoardParser.parse(
                "2 2\n"
                    + "8 2");
        Game game = new Game(board, new RandomTileSpawner());

        game.move(Direction.RIGHT);

        assertTrue(game.isFull());
    }
}
