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

        ByteArrayInputStream in = new ByteArrayInputStream("w\nq\n".getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ConsoleGameView view = new ConsoleGameView(new PrintStream(out), new ScannerInputReader(new Scanner(in)));

        new MainCLI(game, view).play();

        assertFalse(game.isLosing());
        assertEquals(4, board.getCell(0, 0).getValue());
        assertEquals(4, game.getScore());
        String output = out.toString();
        assertTrue(output.contains("Tile moved!"));
        assertTrue(output.contains("Thanks for playing! Final score: 4"));
    }
}
