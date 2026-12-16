package ar.edu.unrc.game2048.manual;

import static org.junit.Assert.assertThrows;

import ar.edu.unrc.game2048.Direction;
import ar.edu.unrc.game2048.Game;
import ar.edu.unrc.game2048.controller.GameController;
import ar.edu.unrc.game2048.view.GameView;
import org.junit.Test;
import org.mockito.InOrder;
import org.mockito.Mockito;

public class GameControllerTest {

    @Test
    public void testRejectsNullDependencies() {
        Game game = Mockito.mock(Game.class);
        GameView view = Mockito.mock(GameView.class);

        assertThrows(NullPointerException.class, () -> new GameController(null, view));
        assertThrows(NullPointerException.class, () -> new GameController(game, null));
    }

    @Test
    public void testPlayCoordinatesViewAndModelOnMoveAndQuit() {
        Game game = Mockito.mock(Game.class);
        GameView view = Mockito.mock(GameView.class);

        Mockito.when(game.isLosing()).thenReturn(false);
        Mockito.when(game.isWinning()).thenReturn(false);
        Mockito.when(game.move(Direction.UP)).thenReturn(true);
        Mockito.when(game.getScore()).thenReturn(16);
        Mockito.when(view.readCommand()).thenReturn(" w ", "x", "q");

        new GameController(game, view).play();

        InOrder order = Mockito.inOrder(game, view);
        order.verify(view).showWelcome();
        order.verify(view).showBoard(game);
        order.verify(view).showMovePrompt();
        order.verify(view).readCommand();
        order.verify(game).move(Direction.UP);
        order.verify(view).showMoveResult(true);
        order.verify(view).showBoard(game);
        order.verify(view).showMovePrompt();
        order.verify(view).readCommand();
        order.verify(view).showInvalidInput();
        order.verify(view).showBoard(game);
        order.verify(view).showMovePrompt();
        order.verify(view).readCommand();
        order.verify(view).showQuitMessage(16);
        order.verify(view).close();
    }

    @Test
    public void testPlayShowsGameOverWithoutReadingCommandWhenGameIsLosing() {
        Game game = Mockito.mock(Game.class);
        GameView view = Mockito.mock(GameView.class);

        Mockito.when(game.isLosing()).thenReturn(true);
        Mockito.when(game.isWinning()).thenReturn(true);
        Mockito.when(game.getScore()).thenReturn(2048);

        new GameController(game, view).play();

        Mockito.verify(view).showWelcome();
        Mockito.verify(view).showBoard(game);
        Mockito.verify(view).showWinMessage();
        Mockito.verify(view).showGameOver(2048);
        Mockito.verify(view, Mockito.never()).readCommand();
        Mockito.verify(view).close();
    }
}
