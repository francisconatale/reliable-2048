package ar.edu.unrc.game2048.view;

import ar.edu.unrc.game2048.Game;
import ar.edu.unrc.game2048.InputReader;
import ar.edu.unrc.game2048.ScannerInputReader;
import java.io.PrintStream;
import java.util.Objects;
import java.util.Scanner;

/**
 * Console-based implementation of {@link GameView} handling both output and input.
 */
public class ConsoleGameView implements GameView {

    private final PrintStream out;
    private final InputReader inputReader;

    public ConsoleGameView() {
        this(System.out, new ScannerInputReader(new Scanner(System.in)));
    }

    public ConsoleGameView(InputReader inputReader) {
        this(System.out, inputReader);
    }

    public ConsoleGameView(PrintStream out) {
        this(out, new ScannerInputReader(new Scanner(System.in)));
    }

    public ConsoleGameView(PrintStream out, InputReader inputReader) {
        this.out = Objects.requireNonNull(out, "out must not be null");
        this.inputReader = Objects.requireNonNull(inputReader, "inputReader must not be null");
    }

    @Override
    public void showWelcome() {
        out.println("=== 2048 Game ===");
        out.println("Controls: W(up), S(down), A(left), D(right), Q(quit)");
        out.println();
    }

    @Override
    public void showBoard(Game game) {
        out.println("Score: " + game.getScore());
        out.println(game.getBoard());
    }

    @Override
    public void showWinMessage() {
        out.println("🎉 Congratulations! You reached 2048! 🎉");
        out.println("You can continue playing or quit.");
    }

    @Override
    public void showMovePrompt() {
        out.print("Enter move: ");
    }

    @Override
    public String readCommand() {
        return inputReader.nextLine();
    }

    @Override
    public void showInvalidInput() {
        out.println("Invalid input! Use W, A, S, D, or Q.");
    }

    @Override
    public void showMoveResult(boolean moved) {
        out.println(moved ? "Tile moved!" : "No tiles moved. Try a different direction.");
        out.println();
    }

    @Override
    public void showQuitMessage(int finalScore) {
        out.println("Thanks for playing! Final score: " + finalScore);
    }

    @Override
    public void showGameOver(int finalScore) {
        out.println("💀 Game Over! No more moves available. 💀");
        out.println("Final score: " + finalScore);
    }

    @Override
    public void close() {
        inputReader.close();
    }
}
