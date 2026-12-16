package ar.edu.unrc.game2048.manual;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import ar.edu.unrc.game2048.Board;
import ar.edu.unrc.game2048.Direction;
import ar.edu.unrc.game2048.Game;
import ar.edu.unrc.game2048.RandomTileSpawner;
import ar.edu.unrc.game2048.manual.utils.BoardParser;
import org.junit.Test;

public class RegressionGameTest {

    @Test
    public void regressionTestInMoveDownWithBoardNotTrivial() {
        String initialBoardToParse =
                "16 8 0 0\n" +
                "4 2 0 0\n" +
                "8 2 0 0\n" +
                "0 2 0 0";
        Board initialBoard = BoardParser.parse(initialBoardToParse);

        String expectedBoardToParse =
                "0 0 0 0\n" +
                "16 8 0 0\n" +
                "4 2 0 0\n" +
                "8 4 0 0";
        Board expectedBoard = BoardParser.parse(expectedBoardToParse);

        Game game = new Game(initialBoard);
        game.move(Direction.DOWN);

        assertEquals(expectedBoard, initialBoard);
        assertEquals(4, game.getScore());
    }

    @Test
    public void edgeCaseWithOneMerge() {
        String initialBoardToParse =
                "2 8 4 2\n" +
                "4 2 8 4\n" +
                "8 4 2 4\n" +
                "4 2 4 2";
        Board initialBoard = BoardParser.parse(initialBoardToParse);
        assertFalse(new Game(initialBoard).isLosing());
    }

    @Test
    public void edgeCaseWithOneMergeInLimitCasesRow() {
        String initialBoardToParse =
                "2 8 4 2\n" +
                "4 2 8 4\n" +
                "8 4 2 4\n" +
                "4 2 4 4";
        Board initialBoard = BoardParser.parse(initialBoardToParse);
        assertFalse(new Game(initialBoard).isLosing());
    }

    @Test
    public void edgeCaseWithOneMergeInLimitCasesCol() {
        String initialBoardToParse =
                "2 8 2 2\n" +
                "4 2 8 4\n" +
                "8 4 2 4\n" +
                "4 2 8 4";
        Board initialBoard = BoardParser.parse(initialBoardToParse);
        assertFalse(new Game(initialBoard).isLosing());
    }

    @Test
    public void testTryAddTwoRandomTileAndOnlySetOne() {
        String initialBoardToParse =
                "2 2\n" +
                "8 2";
        Board board = BoardParser.parse(initialBoardToParse);
        Game game = new Game(board, new RandomTileSpawner());
        game.move(Direction.RIGHT);
        assertTrue(game.isFull());
    }
}
