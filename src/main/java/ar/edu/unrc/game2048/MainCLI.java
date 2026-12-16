package ar.edu.unrc.game2048;

import ar.edu.unrc.game2048.controller.GameController;
import ar.edu.unrc.game2048.model.Board;
import ar.edu.unrc.game2048.model.Game;
import ar.edu.unrc.game2048.view.ConsoleGameView;
import ar.edu.unrc.game2048.view.GameView;
import ar.utils.BoardParser;

/**
 * Command-line entry point for the 2048 game.
 *
 * Wires the Model ({@link Game}), View ({@link ConsoleGameView}), and
 * Controller ({@link GameController}).
 */
public class MainCLI {
    private final GameController controller;

    public MainCLI() {
        this(new Game(), new ConsoleGameView());
    }

    public MainCLI(Board board) {
        this(new Game(board), new ConsoleGameView());
    }

    public MainCLI(Game game, GameView view) {
        this.controller = new GameController(game, view);
    }

    /**
     * Starts the game loop via the controller.
     */
    public void play() {
        controller.play();
    }

    public static void main(String[] args) {
        MainCLI cli;
        if (args.length == 1) {
            String[] boardValues = args[0].replace("[", "").replace("]", "").split(",");
            cli = new MainCLI(BoardParser.parse(boardValues));
        } else {
            cli = new MainCLI();
        }
        cli.play();
    }
}
