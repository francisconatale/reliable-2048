package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import ar.edu.unrc.game2048.model.Board;
import ar.edu.unrc.game2048.model.Cell;
import ar.edu.unrc.game2048.model.Game;
import ar.edu.unrc.game2048.controller.GameController;
import ar.edu.unrc.game2048.view.GameView;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;

public class GameControllerTest {

    @Test
    void rejectsNullGame() {
        GameView view = Mockito.mock(GameView.class);

        assertThrows(NullPointerException.class, () -> new GameController(null, view));
    }

    @Test
    void rejectsNullView() {
        Game game = new Game(new Board(4));

        assertThrows(NullPointerException.class, () -> new GameController(game, null));
    }

    @ParameterizedTest(name = "command \"{0}\" moves tile from ({1},{2}) to ({3},{4})")
    @CsvSource({
        "' w ', 1, 0, 0, 0",
        "s, 0, 0, 3, 0",
        "a, 0, 3, 0, 0",
        "d, 0, 0, 0, 3"
    })
    void directionCommandMovesTile(
            String command, int startRow, int startCol, int expectedRow, int expectedCol) {
        Board board = new Board(4);
        board.setCell(startRow, startCol, new Cell(2));
        Game game = new Game(board);
        GameView view = Mockito.mock(GameView.class);
        Mockito.when(view.readCommand()).thenReturn(command, "q");

        new GameController(game, view).play();

        assertEquals(2, board.getCell(expectedRow, expectedCol).getValue());
    }

    @Test
    void invalidCommandShowsInvalidInputMessage() {
        Game game = new Game(new Board(4));
        GameView view = Mockito.mock(GameView.class);
        Mockito.when(view.readCommand()).thenReturn("x", "q");

        new GameController(game, view).play();

        Mockito.verify(view).showInvalidInput();
    }

    @Test
    void alreadyLostGameDoesNotReadCommands() {
        Board board = new Board(2);
        board.setCell(0, 0, new Cell(2));
        board.setCell(0, 1, new Cell(4));
        board.setCell(1, 0, new Cell(4));
        board.setCell(1, 1, new Cell(Game.WINNING_VALUE));
        Game game = new Game(board);
        GameView view = Mockito.mock(GameView.class);

        new GameController(game, view).play();

        Mockito.verify(view, Mockito.never()).readCommand();
    }

    @Test
    void continuesPlayingAfterWinningTileIsReached() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(Game.WINNING_VALUE));
        board.setCell(0, 1, new Cell(2));
        Game game = new Game(board);
        GameView view = Mockito.mock(GameView.class);
        Mockito.when(view.readCommand()).thenReturn("d", "q");

        new GameController(game, view).play();

        assertEquals(2, board.getCell(0, 3).getValue());
    }

    @Test
    void playShowsWelcomeAndBoardOnStart() {
        Game game = new Game(new Board(4));
        GameView view = Mockito.mock(GameView.class);
        Mockito.when(view.readCommand()).thenReturn("q");

        new GameController(game, view).play();

        Mockito.verify(view).showWelcome();
        Mockito.verify(view).showBoard(game);
        Mockito.verify(view).showMovePrompt();
    }

    @Test
    void quitCommandShowsQuitMessageAndClosesView() {
        Game game = new Game(new Board(4));
        GameView view = Mockito.mock(GameView.class);
        Mockito.when(view.readCommand()).thenReturn("q");

        new GameController(game, view).play();

        Mockito.verify(view).showQuitMessage(0);
        Mockito.verify(view).close();
    }
}
