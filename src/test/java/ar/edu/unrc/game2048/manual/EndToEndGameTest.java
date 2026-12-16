package ar.edu.unrc.game2048.manual;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import ar.edu.unrc.game2048.Board;
import ar.edu.unrc.game2048.Cell;
import ar.edu.unrc.game2048.Game;
import ar.edu.unrc.game2048.MainCLI;
import ar.edu.unrc.game2048.RandomTileSpawner;
import ar.edu.unrc.game2048.ScannerInputReader;
import ar.edu.unrc.game2048.view.ConsoleGameView;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;
import org.junit.Test;

public class EndToEndGameTest {

    @Test
    public void testEndToEndMoveWithRealViewAndGameDoesNotLose() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        board.setCell(1, 0, new Cell(2));
        Game game = new Game(board, new RandomTileSpawner(new Random(42L)));

        String output = playWithInput(game, "w\nq\n");

        assertFalse(game.isLosing());
        assertEquals(4, board.getCell(0, 0).getValue());
        assertEquals(4, game.getScore());
        assertTrue(output.contains("=== 2048 Game ==="));
        assertTrue(output.contains("Controls: W(up), S(down), A(left), D(right), Q(quit)"));
        assertTrue(output.contains("Score: 0"));
        assertTrue(output.contains("+-----+-----+-----+-----+"));
        assertTrue(output.contains("|    4|"));
        assertTrue(output.contains("Enter move: "));
        assertTrue(output.contains("Tile moved!"));
        assertTrue(output.contains("Thanks for playing! Final score: 4"));
    }

    @Test
    public void testEndToEndInvalidInputAndNoMovement() {
        Board board = new Board(4);
        board.setCell(0, 0, new Cell(2));
        Game game = new Game(board);

        String output = playWithInput(game, "x\nw\nq\n");

        assertFalse(game.isLosing());
        assertEquals(2, board.getCell(0, 0).getValue());
        assertTrue(output.contains("Invalid input! Use W, A, S, D, or Q."));
        assertTrue(output.contains("No tiles moved. Try a different direction."));
    }

    @Test
    public void testEndToEndWinningBoardGameOver() {
        Board board = new Board(2);
        board.setCell(0, 0, new Cell(2));
        board.setCell(0, 1, new Cell(4));
        board.setCell(1, 0, new Cell(4));
        board.setCell(1, 1, new Cell(2048));
        Game game = new Game(board);

        String output = playWithInput(game, "");

        assertTrue(game.isWinning());
        assertTrue(game.isLosing());
        assertTrue(output.contains("Congratulations! You reached 2048!"));
        assertTrue(output.contains("You can continue playing or quit."));
        assertTrue(output.contains("Game Over! No more moves available."));
        assertTrue(output.contains("Final score: 0"));
    }

    private String playWithInput(Game game, String input) {
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ConsoleGameView view = new ConsoleGameView(new PrintStream(out), new ScannerInputReader(new Scanner(in)));
        new MainCLI(game, view).play();
        return out.toString();
    }
}
