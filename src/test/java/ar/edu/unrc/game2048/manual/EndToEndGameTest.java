package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.unrc.game2048.model.Board;
import ar.edu.unrc.game2048.model.Cell;
import ar.edu.unrc.game2048.model.Game;
import ar.edu.unrc.game2048.MainCLI;
import ar.edu.unrc.game2048.model.RandomTileSpawner;
import ar.edu.unrc.game2048.ScannerInputReader;
import ar.edu.unrc.game2048.view.ConsoleGameView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

public class EndToEndGameTest {

    @Test
    void moveCommandShowsTileMovedMessage() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        Game game = new Game(board, new RandomTileSpawner(new Random(42L)));

        String output = runGameWithInput(game, "d\nq\n");

        assertTrue(output.contains(ConsoleGameView.TILE_MOVED_MESSAGE));
    }

    @Test
    void invalidCommandShowsInvalidInputMessage() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        Game game = new Game(board);

        String output = runGameWithInput(game, "x\nq\n");

        assertTrue(output.contains(ConsoleGameView.INVALID_INPUT_MESSAGE));
    }

    @Test
    void moveWithNoEffectShowsNoTilesMovedMessage() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        Game game = new Game(board);

        String output = runGameWithInput(game, "w\nq\n");

        assertTrue(output.contains(ConsoleGameView.NO_TILES_MOVED_MESSAGE));
    }

    @Test
    void winningBoardShowsWinningMessage() {
        Game game = new Game(winningLostBoard());

        String output = runGameWithInput(game, "");

        assertTrue(output.contains(ConsoleGameView.WIN_MESSAGE));
    }

    @Test
    void losingBoardShowsGameOverMessage() {
        Game game = new Game(winningLostBoard());

        String output = runGameWithInput(game, "");

        assertTrue(output.contains(ConsoleGameView.GAME_OVER_MESSAGE));
    }

    @Test
    void playShowsWelcomeBannerAndPrompt() {
        Game game = new Game(new Board(2));

        String output = runGameWithInput(game, "q\n");

        assertTrue(output.contains(ConsoleGameView.WELCOME_TITLE));
        assertTrue(output.contains(ConsoleGameView.CONTROLS_INFO));
        assertTrue(output.contains(ConsoleGameView.MOVE_PROMPT));
    }

    @Test
    void playDisplaysBoardAndScore() {
        Board board = new Board(2);
        board.setCell(0, 0, new Cell(2));
        Game game = new Game(board);

        String output = runGameWithInput(game, "q\n");

        assertTrue(output.contains(board.toString()));
        assertTrue(output.contains(ConsoleGameView.SCORE_PREFIX + "0"));
    }

    @Test
    void quitCommandShowsQuitMessage() {
        Game game = new Game(new Board(2));

        String output = runGameWithInput(game, "q\n");

        assertTrue(output.contains(ConsoleGameView.QUIT_MESSAGE_PREFIX + "0"));
    }

    private static Board winningLostBoard() {
        Board board = new Board(2);
        board.setCell(0, 0, new Cell(2));
        board.setCell(0, 1, new Cell(4));
        board.setCell(1, 0, new Cell(4));
        board.setCell(1, 1, new Cell(Game.WINNING_VALUE));
        return board;
    }

    private String runGameWithInput(Game game, String input) {
        ByteArrayInputStream inputStream =
            new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        ConsoleGameView view =
            new ConsoleGameView(
                new PrintStream(outputStream),
                new ScannerInputReader(new Scanner(inputStream)));

        new MainCLI(game, view).play();

        return outputStream.toString();
    }
}
