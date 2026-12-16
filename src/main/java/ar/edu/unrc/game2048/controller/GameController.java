package ar.edu.unrc.game2048.controller;

import ar.edu.unrc.game2048.model.Direction;
import ar.edu.unrc.game2048.model.Game;
import ar.edu.unrc.game2048.view.GameView;
import java.util.Objects;

/**
 * Controller that coordinates the {@link Game} model and the {@link GameView}.
 */
public class GameController {

    private static final String QUIT_COMMAND = "Q";

    private final Game game;
    private final GameView view;

    public GameController(Game game, GameView view) {
        this.game = Objects.requireNonNull(game, "game must not be null");
        this.view = Objects.requireNonNull(view, "view must not be null");
    }

    /**
     * Runs the main game loop until the player quits or no more moves are available.
     */
    public void play() {
        view.showWelcome();

        try {
            while (!game.isLosing()) {
                renderTurnState();
                view.showMovePrompt();

                String input = view.readCommand().trim().toUpperCase();
                if (QUIT_COMMAND.equals(input)) {
                    view.showQuitMessage(game.getScore());
                    return;
                }

                Direction direction = parseDirection(input);
                if (direction == null) {
                    view.showInvalidInput();
                    continue;
                }

                boolean moved = game.move(direction);
                view.showMoveResult(moved);
            }

            renderTurnState();
            view.showGameOver(game.getScore());
        } finally {
            view.close();
        }
    }

    private Direction parseDirection(String input) {
        switch (input) {
            case "W": return Direction.UP;
            case "S": return Direction.DOWN;
            case "A": return Direction.LEFT;
            case "D": return Direction.RIGHT;
            default: return null;
        }
    }

    private void renderTurnState() {
        view.showBoard(game);
        if (game.isWinning()) {
            view.showWinMessage();
        }
    }
}
