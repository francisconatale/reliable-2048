package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.unrc.game2048.Board;
import ar.edu.unrc.game2048.Direction;
import ar.edu.unrc.game2048.Game;
import ar.edu.unrc.game2048.RandomTileSpawner;
import ar.edu.unrc.game2048.manual.utils.BoardParser;
import org.junit.jupiter.api.Test;

public class RegressionGameTest {

    @Test
    void moveDownMergesColumnAndUpdatesScore() {
        String initialBoardText =
            "16 8 0 0\n"
                + "4 2 0 0\n"
                + "8 2 0 0\n"
                + "0 2 0 0";
        String expectedBoardText =
            "0 0 0 0\n"
                + "16 8 0 0\n"
                + "4 2 0 0\n"
                + "8 4 0 0";
        Board board = BoardParser.parse(initialBoardText);
        Board expectedBoard = BoardParser.parse(expectedBoardText);
        Game game = new Game(board);

        game.move(Direction.DOWN);

        assertEquals(expectedBoard, board);
        assertEquals(4, game.getScore());
    }

    @Test
    void boardWithOnePossibleMergeIsNotLosing() {
        Board board =
            BoardParser.parse(
                "2 8 4 2\n"
                    + "4 2 8 4\n"
                    + "8 4 2 4\n"
                    + "4 2 4 2");

        assertFalse(new Game(board).isLosing());
    }

    @Test
    void boardWithMergeOnlyOnLastRowIsNotLosing() {
        Board board =
            BoardParser.parse(
                "2 8 4 2\n"
                    + "4 2 8 4\n"
                    + "8 4 2 4\n"
                    + "4 2 4 4");

        assertFalse(new Game(board).isLosing());
    }

    @Test
    void boardWithMergeOnlyOnLastColumnIsNotLosing() {
        Board board =
            BoardParser.parse(
                "2 8 2 2\n"
                    + "4 2 8 4\n"
                    + "8 4 2 4\n"
                    + "4 2 8 4");

        assertFalse(new Game(board).isLosing());
    }

    @Test
    void moveOnAlmostFullBoardDoesNotAddExtraTile() {
        Board board =
            BoardParser.parse(
                "2 2\n"
                    + "8 2");
        Game game = new Game(board, new RandomTileSpawner());

        game.move(Direction.RIGHT);

        assertTrue(game.isFull());
    }
}
