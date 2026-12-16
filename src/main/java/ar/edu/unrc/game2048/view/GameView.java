package ar.edu.unrc.game2048.view;

import ar.edu.unrc.game2048.model.Game;

/**
 * View contract for rendering 2048 game state and handling user I/O.
 */
public interface GameView {

    void showWelcome();

    void showBoard(Game game);

    void showWinMessage();

    void showMovePrompt();

    String readCommand();

    void showInvalidInput();

    void showMoveResult(boolean moved);

    void showQuitMessage(int finalScore);

    void showGameOver(int finalScore);

    void close();
}
