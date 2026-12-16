package ar.edu.unrc.game2048.manual;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import ar.edu.unrc.game2048.Board;
import ar.edu.unrc.game2048.Cell;
import ar.edu.unrc.game2048.Game;
import ar.edu.unrc.game2048.controller.GameController;
import ar.edu.unrc.game2048.view.GameView;
import org.junit.Test;
import org.mockito.Mockito;

public class GameControllerTest {

    @Test
    public void testRejectsNullDependencies() {
        Game game = new Game(new Board(4));
        GameView view = Mockito.mock(GameView.class);

        assertThrows(NullPointerException.class, () -> new GameController(null, view));
        assertThrows(NullPointerException.class, () -> new GameController(game, null));
    }

    @Test
    public void testPlayExecutesMoveUpdatesScoreAndQuits() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        board.setCell(1, 0, new Cell(2));
        Game game = new Game(board);
        GameView view = Mockito.mock(GameView.class);
        Mockito.when(view.readCommand()).thenReturn(" w ", "x", "q");

        new GameController(game, view).play();

        assertEquals(4, board.getCell(0, 0).getValue());
        assertEquals(4, game.getScore());
    }

    @Test
    public void testPlayTerminatesWhenGameIsLosing() {
        Board board = new Board(2);
        board.setCell(0, 0, new Cell(2));
        board.setCell(0, 1, new Cell(4));
        board.setCell(1, 0, new Cell(4));
        board.setCell(1, 1, new Cell(2048));
        Game game = new Game(board);
        GameView view = Mockito.mock(GameView.class);

        new GameController(game, view).play();

        assertEquals(0, game.getScore());
    }

    @Test
    public void testPlayHandlesDownLeftRightCommands() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        board.setCell(0, 1, new Cell(2));
        Game game = new Game(board);
        GameView view = Mockito.mock(GameView.class);
        Mockito.when(view.readCommand()).thenReturn("d", "s", "a", "q");

        new GameController(game, view).play();

        assertEquals(4, board.getCell(3, 0).getValue());
        assertEquals(4, game.getScore());
    }

    @Test
    public void testPlayAllowsContinuingAfterReaching2048() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2048));
        board.setCell(0, 1, new Cell(2));
        Game game = new Game(board);
        GameView view = Mockito.mock(GameView.class);
        Mockito.when(view.readCommand()).thenReturn("d", "q");

        new GameController(game, view).play();

        assertEquals(2048, board.getCell(0, 2).getValue());
        assertEquals(2, board.getCell(0, 3).getValue());
    }
}
