package ar.edu.unrc.game2048.view;

import ar.edu.unrc.game2048.model.Game;
import ar.edu.unrc.game2048.InputReader;
import ar.edu.unrc.game2048.ScannerInputReader;
import java.io.PrintStream;
import java.util.Objects;
import java.util.Scanner;

/**
 * Console-based implementation of {@link GameView} handling both output and input.
 */
public class ConsoleGameView implements GameView {

    public static final String WELCOME_TITLE = "=== 2048 Game ===";
    public static final String CONTROLS_INFO = "Controls: W(up), S(down), A(left), D(right), Q(quit)";
    public static final String SCORE_PREFIX = "Score: ";
    public static final String WIN_MESSAGE = "Congratulations! You reached 2048!";
    public static final String CONTINUE_OR_QUIT_MESSAGE = "You can continue playing or quit.";
    public static final String MOVE_PROMPT = "Enter move: ";
    public static final String INVALID_INPUT_MESSAGE = "Invalid input! Use W, A, S, D, or Q.";
    public static final String TILE_MOVED_MESSAGE = "Tile moved!";
    public static final String NO_TILES_MOVED_MESSAGE = "No tiles moved. Try a different direction.";
    public static final String QUIT_MESSAGE_PREFIX = "Thanks for playing! Final score: ";
    public static final String GAME_OVER_MESSAGE = "Game Over! No more moves available.";
    public static final String FINAL_SCORE_PREFIX = "Final score: ";

    private final PrintStream out;
    private final InputReader inputReader;

    public ConsoleGameView() {
        this(System.out, new ScannerInputReader(new Scanner(System.in)));
    }

    public ConsoleGameView(PrintStream out, InputReader inputReader) {
        this.out = Objects.requireNonNull(out, "out must not be null");
        this.inputReader = Objects.requireNonNull(inputReader, "inputReader must not be null");
    }

    @Override
    public void showWelcome() {
        out.println(WELCOME_TITLE);
        out.println(CONTROLS_INFO);
        out.println();
    }

    @Override
    public void showBoard(Game game) {
        out.println(SCORE_PREFIX + game.getScore());
        out.println(game.getBoard());
    }

    @Override
    public void showWinMessage() {
        out.println(WIN_MESSAGE);
        out.println(CONTINUE_OR_QUIT_MESSAGE);
    }

    @Override
    public void showMovePrompt() {
        out.print(MOVE_PROMPT);
    }

    @Override
    public String readCommand() {
        return inputReader.nextLine();
    }

    @Override
    public void showInvalidInput() {
        out.println(INVALID_INPUT_MESSAGE);
    }

    @Override
    public void showMoveResult(boolean moved) {
        out.println(moved ? TILE_MOVED_MESSAGE : NO_TILES_MOVED_MESSAGE);
        out.println();
    }

    @Override
    public void showQuitMessage(int finalScore) {
        out.println(QUIT_MESSAGE_PREFIX + finalScore);
    }

    @Override
    public void showGameOver(int finalScore) {
        out.println(GAME_OVER_MESSAGE);
        out.println(FINAL_SCORE_PREFIX + finalScore);
    }

    @Override
    public void close() {
        inputReader.close();
    }
}
