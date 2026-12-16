package ar.edu.unrc.game2048.randoop.generated;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest0 {

    public static boolean debug = false;

    public void assertBooleanArrayEquals(boolean[] expectedArray, boolean[] actualArray) {
        if (expectedArray.length != actualArray.length) {
            throw new AssertionError("Array lengths differ: " + expectedArray.length + " != " + actualArray.length);
        }
        for (int i = 0; i < expectedArray.length; i++) {
            if (expectedArray[i] != actualArray[i]) {
                throw new AssertionError("Arrays differ at index " + i + ": " + expectedArray[i] + " != " + actualArray[i]);
            }
        }
    }

    @Test
    public void test0001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0001");
        ar.edu.unrc.game2048.model.Board board0 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: board must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0002");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0003");
        ar.edu.unrc.game2048.model.Game game0 = null;
        ar.edu.unrc.game2048.view.GameView gameView1 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController2 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: game must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0004");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner1 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board0, tileSpawner1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0005");
        int int0 = ar.edu.unrc.game2048.model.Board.DEFAULT_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 4 + "'", int0 == 4);
    }

    @Test
    public void test0006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0006");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Score score1 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board0, score1, tileSpawner2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0007");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0008");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0009");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        java.lang.Class<?> wildcardClass1 = game0.getClass();
        org.junit.Assert.assertNotNull(wildcardClass1);
    }

    @Test
    public void test0010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0010");
        ar.edu.unrc.game2048.model.Board board0 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner1 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board0, tileSpawner1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: board must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0011");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Direction direction1 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean2 = game0.move(direction1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0012");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell((int) (byte) 10, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0013");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        java.lang.Class<?> wildcardClass2 = game0.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test0014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0014");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Score score2 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board0, score2, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0015");
        int int0 = ar.edu.unrc.game2048.model.Game.WINNING_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 2048 + "'", int0 == 2048);
    }

    @Test
    public void test0016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0016");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.view.GameView gameView1 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController2 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView1);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0017");
        int int0 = ar.edu.unrc.game2048.model.Board.MAX_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 300 + "'", int0 == 300);
    }

    @Test
    public void test0018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0018");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        ar.edu.unrc.game2048.model.Score score2 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1, score2, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
    }

    @Test
    public void test0019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0019");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0020");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.view.GameView gameView2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController3 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test0021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0021");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController3 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
    }

    @Test
    public void test0022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0022");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        boolean boolean3 = board1.equals((java.lang.Object) 100L);
        ar.edu.unrc.game2048.model.Score score4 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board1, score4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0023");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0024");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score3 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0, score3, tileSpawner4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test0025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0025");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = game0.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
    }

    @Test
    public void test0026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0026");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board1.toString();
        int int3 = board1.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) (byte) -1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 35) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test0027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0027");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        boolean boolean12 = cell6.canMergeWith(cell10);
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell((int) (short) 10, (int) (byte) 100, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0028");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Direction direction2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult3 = board1.move(direction2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0029");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Direction direction1 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult2 = board0.move(direction1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0030");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        boolean boolean8 = cell6.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = cell0.mergeWith(cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0031");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game3.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
    }

    @Test
    public void test0032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0032");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult5 = board3.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(board3);
    }

    @Test
    public void test0033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0033");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Direction direction2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult3 = board1.move(direction2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0034");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell1.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell3 = cell0.mergeWith(cell1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test0035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0035");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        java.lang.Class<?> wildcardClass4 = board1.getClass();
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0036");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult6 = board0.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0037");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0038");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0039");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell7.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = cell4.mergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0040");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0041");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        boolean boolean4 = board0.equals((java.lang.Object) 10.0d);
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board0, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0042");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0043");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0044");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        java.lang.Class<?> wildcardClass4 = game0.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0045");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController5 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
    }

    @Test
    public void test0046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0046");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        ar.edu.unrc.game2048.model.Score score2 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1, score2, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0047");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        boolean boolean16 = cell10.canMergeWith(cell14);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        boolean boolean20 = cell18.isEmpty();
        boolean boolean21 = cell18.isEmpty();
        boolean boolean23 = cell18.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        boolean boolean26 = cell18.canMergeWith(cell24);
        boolean boolean27 = cell14.canMergeWith(cell18);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell28 = cell1.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test0048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0048");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3, tileSpawner4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(board3);
    }

    @Test
    public void test0049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0049");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        boolean boolean12 = cell10.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell(100, (int) (byte) -1, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0050");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.view.GameView gameView3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController4 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test0051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0051");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score4 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board0, score4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
    }

    @Test
    public void test0052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0052");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        boolean boolean9 = cell7.isEmpty();
        int int10 = cell7.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board0.setCell((int) (byte) 10, 100, cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test0053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0053");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell4);
        java.lang.Class<?> wildcardClass7 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0054");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 100);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0055");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean3 = cell0.equals((java.lang.Object) board1);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0056");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean3 = cell0.equals((java.lang.Object) board1);
        ar.edu.unrc.game2048.model.Score score4 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board1, score4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0057");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.view.GameView gameView4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController5 = new ar.edu.unrc.game2048.controller.GameController(game3, gameView4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0058");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        java.lang.Class<?> wildcardClass3 = game0.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0059");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Score score2 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1, score2, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0060");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isWinning();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game0.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0061");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0062");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController4 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
    }

    @Test
    public void test0063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0063");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(300);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 300");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0064");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell((int) (byte) -1, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, -1) is outside the 100x100 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0065");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test0066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0066");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Score score10 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board8, score10, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0067");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.view.GameView gameView6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController7 = new ar.edu.unrc.game2048.controller.GameController(game5, gameView6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0068");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Cell cell6 = null;
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(10, (int) (short) 10, cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell cannot be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
    }

    @Test
    public void test0069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0069");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        boolean boolean9 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        boolean boolean16 = cell10.canMergeWith(cell14);
        boolean boolean17 = cell7.canMergeWith(cell14);
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell((int) (byte) 0, (int) '4', cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0070");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board2.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0071");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board0.toString();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board0, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0072");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        int int5 = game0.getScore();
        ar.edu.unrc.game2048.view.GameView gameView6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController7 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0073");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board5);
        boolean boolean7 = cell4.equals((java.lang.Object) board5);
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) '#', (int) (short) 100, cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (35, 100) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0074");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0075");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(2048);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be less than or equal to 300: 2048");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0076");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Score score4 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board1, score4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0077");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        boolean boolean8 = cell5.isEmpty();
        boolean boolean9 = cell5.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) (byte) -1, 100, cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 100) is outside the 35x35 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test0078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0078");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        boolean boolean10 = cell8.isEmpty();
        boolean boolean11 = cell8.isEmpty();
        boolean boolean13 = cell8.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        boolean boolean16 = cell8.canMergeWith(cell14);
        boolean boolean17 = cell4.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean20 = cell18.canMergeWith(cell19);
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean23 = cell21.canMergeWith(cell22);
        boolean boolean24 = cell18.canMergeWith(cell22);
        int int25 = cell22.getValue();
        int int26 = cell22.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell27 = cell4.mergeWith(cell22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
    }

    @Test
    public void test0079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0079");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0080");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board3, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test0081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0081");
        ar.edu.unrc.game2048.model.Board board0 = null;
        ar.edu.unrc.game2048.model.Score score1 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board0, score1, tileSpawner2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: board must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0082");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell7.isEmpty();
        java.lang.String str9 = cell7.toString();
        boolean boolean10 = cell7.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell11 = cell4.mergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test0083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0083");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0084");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0085");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game0.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0086");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult4 = board1.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0087");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        boolean boolean11 = cell9.isEmpty();
        boolean boolean12 = cell9.isEmpty();
        boolean boolean13 = cell9.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board0.setCell((-1), 300, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 300) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test0088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0088");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        boolean boolean3 = board1.equals((java.lang.Object) 100L);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult6 = board4.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0089");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isFull();
        boolean boolean7 = game0.isLosing();
        java.lang.Class<?> wildcardClass8 = game0.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0090");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = cell0.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0091");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell(0, (int) ' ');
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board1.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test0092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0092");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        boolean boolean3 = board1.equals((java.lang.Object) 100L);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0093");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult6 = board4.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0094");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        int int10 = cell1.getValue();
        java.lang.Class<?> wildcardClass11 = cell1.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0095");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        int int11 = cell8.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell(0, (int) (short) 10, cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
    }

    @Test
    public void test0096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0096");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean12 = cell9.equals((java.lang.Object) (-1.0f));
        // The following exception was thrown during execution in test generation
        try {
            board0.setCell(10, (int) '4', cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0097");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell11.isEmpty();
        boolean boolean14 = cell11.isEmpty();
        boolean boolean16 = cell11.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        boolean boolean19 = cell11.canMergeWith(cell17);
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = cell17.canMergeWith(cell20);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell23 = cell7.mergeWith(cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test0098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0098");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board4.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0099");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        java.lang.String str6 = board4.toString();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        boolean boolean12 = cell10.isEmpty();
        boolean boolean13 = cell10.isEmpty();
        boolean boolean15 = cell10.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        boolean boolean18 = cell10.canMergeWith(cell16);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean20 = cell19.isEmpty();
        boolean boolean21 = cell16.canMergeWith(cell19);
        boolean boolean22 = cell16.isEmpty();
        boolean boolean23 = cell16.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell(300, 0, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (300, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
// flaky "1) test0099(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test0100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0100");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board0, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0101");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult6 = board4.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0102");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Cell cell6 = board2.getCell((int) 'a', 0);
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board2, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test0103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0103");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        boolean boolean8 = cell5.isEmpty();
        boolean boolean10 = cell5.equals((java.lang.Object) (byte) 0);
        boolean boolean11 = board3.equals((java.lang.Object) cell5);
        ar.edu.unrc.game2048.model.Score score12 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner13 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board3, score12, tileSpawner13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0104");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult5 = board1.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0105");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell10.isEmpty();
        boolean boolean12 = cell7.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        boolean boolean16 = cell14.isEmpty();
        int int17 = cell14.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell18 = cell10.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test0106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0106");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board1.toString();
        int int3 = board1.getSize();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult5 = board1.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test0107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0107");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        java.lang.Class<?> wildcardClass5 = board3.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0108");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game0.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0109");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test0110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0110");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game();
        int int3 = game2.getScore();
        boolean boolean4 = game2.hasEmptyCells();
        boolean boolean5 = game2.isWinning();
        boolean boolean6 = board1.equals((java.lang.Object) game2);
        java.lang.Class<?> wildcardClass7 = game2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0111");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController8 = new ar.edu.unrc.game2048.controller.GameController(game3, gameView7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test0112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0112");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        boolean boolean9 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        boolean boolean16 = cell10.canMergeWith(cell14);
        boolean boolean17 = cell7.canMergeWith(cell14);
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell(52, 0, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 0) is outside the 35x35 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0113");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        boolean boolean9 = cell6.equals((java.lang.Object) (-1.0f));
        boolean boolean10 = cell6.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell6.canMergeWith(cell11);
        int int13 = cell6.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell((int) (byte) -1, (int) (byte) 10, cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test0114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0114");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board4, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0115");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean12 = board10.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet13 = board10.getEmptyPositions();
        int int14 = board10.getSize();
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game(board10);
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board10);
        boolean boolean17 = board8.equals((java.lang.Object) board10);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell20 = board10.getCell(300, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (300, 1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test0116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0116");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0117");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        boolean boolean9 = cell7.isEmpty();
        boolean boolean10 = cell7.isEmpty();
        boolean boolean12 = cell7.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        boolean boolean15 = cell7.canMergeWith(cell13);
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell(10, 35, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 35) is outside the 35x35 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0118");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board0, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0119");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(35);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0120");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        boolean boolean9 = cell7.isEmpty();
        boolean boolean10 = cell7.isEmpty();
        boolean boolean12 = cell7.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        boolean boolean15 = cell7.canMergeWith(cell13);
        java.lang.String str16 = cell7.toString();
        // The following exception was thrown during execution in test generation
        try {
            board0.setCell((int) (short) 100, (int) 'a', cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 97) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
    }

    @Test
    public void test0121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0121");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean3 = cell0.equals((java.lang.Object) board1);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) (short) 1, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0122");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell12 = board8.getCell((int) '#', (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (35, 97) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0123");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        boolean boolean8 = cell5.isEmpty();
        boolean boolean10 = cell5.equals((java.lang.Object) (byte) 0);
        boolean boolean11 = board3.equals((java.lang.Object) cell5);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell14 = board3.getCell(10, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 97) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0124");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game();
        int int8 = game7.getScore();
        boolean boolean9 = game7.hasEmptyCells();
        boolean boolean10 = game7.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game7.getBoard();
        boolean boolean12 = board4.equals((java.lang.Object) board11);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell15 = board4.getCell((int) (short) 1, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 32) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0125");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0126");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0127");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        int int4 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board2.getCell(0, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0128");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board1, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0129");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board1.toString();
        int int3 = board1.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) (short) -1, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test0130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0130");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0131");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult4 = board1.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0132");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isWinning();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game0.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0133");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test0134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0134");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        java.lang.String str10 = cell1.toString();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell12.isEmpty();
        java.lang.String str15 = cell12.toString();
        boolean boolean16 = cell1.canMergeWith(cell12);
        java.lang.String str17 = cell1.toString();
        java.lang.String str18 = cell1.toString();
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell19.canMergeWith(cell20);
        boolean boolean22 = cell20.isEmpty();
        boolean boolean23 = cell20.isEmpty();
        boolean boolean25 = cell20.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str27 = cell26.toString();
        boolean boolean28 = cell20.canMergeWith(cell26);
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean30 = cell29.isEmpty();
        boolean boolean31 = cell26.canMergeWith(cell29);
        int int32 = cell29.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell33 = cell1.mergeWith(cell29);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
    }

    @Test
    public void test0135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0135");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board0, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0136");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game0.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0137");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        boolean boolean8 = cell5.isEmpty();
        boolean boolean10 = cell5.equals((java.lang.Object) (byte) 0);
        boolean boolean11 = board3.equals((java.lang.Object) cell5);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet12 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner13 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board3, tileSpawner13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(positionSet12);
    }

    @Test
    public void test0138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0138");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test0139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0139");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isWinning();
        ar.edu.unrc.game2048.view.GameView gameView6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController7 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0140");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell10.isEmpty();
        boolean boolean12 = cell7.canMergeWith(cell10);
        boolean boolean13 = cell7.isEmpty();
        boolean boolean14 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        boolean boolean18 = cell15.equals((java.lang.Object) (-1.0f));
        boolean boolean19 = cell15.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell15.canMergeWith(cell20);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell22 = cell7.mergeWith(cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test0141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0141");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isLosing();
        java.lang.Class<?> wildcardClass5 = game0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0142");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board9);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell13 = board9.getCell(1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 35) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test0143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0143");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test0144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0144");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean8 = game7.isLosing();
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = game7.move(direction9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0145");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isFull();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game3.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0146");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        boolean boolean13 = cell10.equals((java.lang.Object) (-1.0f));
        java.lang.String str14 = cell10.toString();
        board2.setCell((int) (byte) 0, 1, cell10);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner16 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
    }

    @Test
    public void test0147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0147");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Score score3 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1, score3, tileSpawner4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0148");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Cell cell5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = cell0.canMergeWith(cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0149");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean15 = board9.equals((java.lang.Object) board11);
        ar.edu.unrc.game2048.model.Score score16 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner17 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game18 = new ar.edu.unrc.game2048.model.Game(board11, score16, tileSpawner17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0150");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = game7.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0151");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean12 = board10.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet13 = board10.getEmptyPositions();
        int int14 = board10.getSize();
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game(board10);
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board10);
        boolean boolean17 = board8.equals((java.lang.Object) board10);
        ar.edu.unrc.game2048.model.Score score18 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner19 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game(board8, score18, tileSpawner19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test0152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0152");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0153");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test0154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0154");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board5 = game4.getBoard();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        boolean boolean9 = cell7.isEmpty();
        boolean boolean10 = cell7.isEmpty();
        boolean boolean12 = cell7.equals((java.lang.Object) (byte) 0);
        boolean boolean13 = board5.equals((java.lang.Object) cell7);
        int int14 = cell7.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell15 = cell0.mergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test0155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0155");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0156");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Score score8 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board4, score8, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test0157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0157");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0158");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        int int7 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell8.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean17 = cell15.canMergeWith(cell16);
        boolean boolean18 = cell16.isEmpty();
        java.lang.String str19 = cell16.toString();
        int int20 = cell16.getValue();
        boolean boolean21 = cell12.canMergeWith(cell16);
        boolean boolean22 = cell0.canMergeWith(cell16);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board24 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board25 = new ar.edu.unrc.game2048.model.Board(board24);
        boolean boolean26 = cell23.equals((java.lang.Object) board24);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell27 = cell0.mergeWith(cell23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test0159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0159");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.String str7 = cell1.toString();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        boolean boolean11 = cell8.equals((java.lang.Object) (-1.0f));
        boolean boolean12 = cell8.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean14 = cell8.canMergeWith(cell13);
        int int15 = cell8.getValue();
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell19.canMergeWith(cell20);
        boolean boolean22 = cell16.canMergeWith(cell20);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        boolean boolean26 = cell24.isEmpty();
        java.lang.String str27 = cell24.toString();
        int int28 = cell24.getValue();
        boolean boolean29 = cell20.canMergeWith(cell24);
        boolean boolean30 = cell8.canMergeWith(cell24);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell31 = cell1.mergeWith(cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test0160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0160");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        boolean boolean4 = game0.isFull();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game0.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0161");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        boolean boolean13 = cell10.equals((java.lang.Object) (-1.0f));
        java.lang.String str14 = cell10.toString();
        board2.setCell((int) (byte) 0, 1, cell10);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell18 = board2.getCell((int) (byte) 10, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
    }

    @Test
    public void test0162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0162");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isWinning();
        int int6 = game0.getScore();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game0.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0163");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        boolean boolean10 = cell8.isEmpty();
        boolean boolean11 = cell8.isEmpty();
        boolean boolean13 = cell8.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        boolean boolean16 = cell8.canMergeWith(cell14);
        boolean boolean17 = cell4.canMergeWith(cell8);
        boolean boolean18 = cell4.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell19.canMergeWith(cell20);
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean24 = cell22.canMergeWith(cell23);
        boolean boolean25 = cell19.canMergeWith(cell23);
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean28 = cell26.canMergeWith(cell27);
        boolean boolean29 = cell27.isEmpty();
        boolean boolean30 = cell27.isEmpty();
        boolean boolean32 = cell27.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell33 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str34 = cell33.toString();
        boolean boolean35 = cell27.canMergeWith(cell33);
        boolean boolean36 = cell23.canMergeWith(cell27);
        int int37 = cell23.getValue();
        java.lang.String str38 = cell23.toString();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell39 = cell4.mergeWith(cell23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
    }

    @Test
    public void test0164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0164");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board9);
        ar.edu.unrc.game2048.model.Direction direction11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = game10.move(direction11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test0165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0165");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.hasEmptyCells();
        ar.edu.unrc.game2048.view.GameView gameView4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController5 = new ar.edu.unrc.game2048.controller.GameController(game2, gameView4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test0166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0166");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        boolean boolean12 = cell6.canMergeWith(cell10);
        int int13 = cell10.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell(10, (int) (byte) 10, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test0167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0167");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0168");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0169");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game0.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0170");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.isLosing();
        ar.edu.unrc.game2048.view.GameView gameView8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController9 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0171");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell10.isEmpty();
        boolean boolean12 = cell7.canMergeWith(cell10);
        boolean boolean13 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell14.canMergeWith(cell15);
        boolean boolean17 = cell15.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean20 = cell18.canMergeWith(cell19);
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean23 = cell21.canMergeWith(cell22);
        boolean boolean24 = cell18.canMergeWith(cell22);
        boolean boolean25 = cell15.canMergeWith(cell22);
        boolean boolean26 = cell7.canMergeWith(cell22);
        boolean boolean27 = cell22.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean30 = cell28.canMergeWith(cell29);
        boolean boolean31 = cell29.isEmpty();
        boolean boolean32 = cell29.isEmpty();
        boolean boolean34 = cell29.equals((java.lang.Object) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell35 = cell22.mergeWith(cell29);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test0172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0172");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board1.toString();
        int int3 = board1.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) ' ', (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (32, 1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test0173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0173");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isLosing();
        boolean boolean8 = game5.isFull();
        boolean boolean9 = game5.isLosing();
        boolean boolean10 = game5.isLosing();
        ar.edu.unrc.game2048.view.GameView gameView11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController12 = new ar.edu.unrc.game2048.controller.GameController(game5, gameView11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0174");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult5 = board3.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test0175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0175");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0176");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        java.lang.String str6 = board4.toString();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        boolean boolean12 = cell10.isEmpty();
        boolean boolean13 = cell10.isEmpty();
        boolean boolean14 = cell10.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell(100, (int) (byte) -1, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
// flaky "2) test0176(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test0177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0177");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isWinning();
        java.lang.Class<?> wildcardClass7 = game0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0178");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board4.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0179");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean13 = cell10.equals((java.lang.Object) board11);
        java.lang.String str14 = cell10.toString();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) (byte) 100, (int) (short) 0, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
    }

    @Test
    public void test0180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0180");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        boolean boolean3 = board1.equals((java.lang.Object) 100L);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell(1, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 32) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0181");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean5 = game4.hasEmptyCells();
        boolean boolean6 = game4.isWinning();
        ar.edu.unrc.game2048.view.GameView gameView7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController8 = new ar.edu.unrc.game2048.controller.GameController(game4, gameView7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0182");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        ar.edu.unrc.game2048.model.Score score10 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board9, score10, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
    }

    @Test
    public void test0183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0183");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = board4.getCell((int) (short) -1, (int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 97) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0184");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        boolean boolean11 = cell7.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board13);
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board(board13);
        boolean boolean17 = board15.equals((java.lang.Object) (-1));
        boolean boolean18 = cell7.equals((java.lang.Object) boolean17);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell(10, (int) (byte) 10, cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test0185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0185");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell(2048, (int) ' ');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (2048, 32) is outside the 10x10 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0186");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        boolean boolean5 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board6.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test0187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0187");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        java.lang.String str10 = cell1.toString();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell12.isEmpty();
        java.lang.String str15 = cell12.toString();
        boolean boolean16 = cell1.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board18 = game17.getBoard();
        boolean boolean19 = cell1.equals((java.lang.Object) game17);
        boolean boolean20 = game17.isFull();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(board18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test0188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0188");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board3, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test0189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0189");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean15 = board9.equals((java.lang.Object) board11);
        ar.edu.unrc.game2048.model.Board board18 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board19 = new ar.edu.unrc.game2048.model.Board(board18);
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean24 = cell22.canMergeWith(cell23);
        boolean boolean25 = cell23.isEmpty();
        boolean boolean26 = cell23.isEmpty();
        boolean boolean28 = cell23.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str30 = cell29.toString();
        boolean boolean31 = cell23.canMergeWith(cell29);
        board19.setCell((int) (byte) 1, 0, cell29);
        // The following exception was thrown during execution in test generation
        try {
            board11.setCell(0, (int) (short) -1, cell29);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, -1) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test0190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0190");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell5.isEmpty();
        int int7 = cell5.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell(100, 52, cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 52) is outside the 10x10 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test0191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0191");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game0.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0192");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 10);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell((int) (byte) -1, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 0) is outside the 10x10 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0193");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell5 = board1.getCell((int) (byte) -1, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test0194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0194");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score9 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board4, score9, tileSpawner10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test0195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0195");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game3.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0196");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        int int2 = board1.getSize();
        java.lang.Class<?> wildcardClass3 = board1.getClass();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 35 + "'", int2 == 35);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0197");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean15 = board9.equals((java.lang.Object) board11);
        ar.edu.unrc.game2048.model.Direction direction16 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult17 = board9.move(direction16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0198");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Cell cell14 = new ar.edu.unrc.game2048.model.Cell(2048);
        boolean boolean15 = cell14.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board10.setCell((int) (byte) 100, (-1), cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0199");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board0, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test0200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0200");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        boolean boolean7 = game5.isLosing();
        ar.edu.unrc.game2048.view.GameView gameView8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController9 = new ar.edu.unrc.game2048.controller.GameController(game5, gameView8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0201");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        java.lang.String str7 = cell5.toString();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board9);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        boolean boolean16 = cell14.isEmpty();
        boolean boolean17 = cell14.isEmpty();
        boolean boolean19 = cell14.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        boolean boolean22 = cell14.canMergeWith(cell20);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean24 = cell23.isEmpty();
        boolean boolean25 = cell20.canMergeWith(cell23);
        board10.setCell((int) ' ', (int) 'a', cell23);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell27 = cell5.mergeWith(cell23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
    }

    @Test
    public void test0202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0202");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board3, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
    }

    @Test
    public void test0203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0203");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.isWinning();
        boolean boolean3 = game0.isLosing();
        boolean boolean4 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game0.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test0204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0204");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        boolean boolean8 = cell5.isEmpty();
        boolean boolean10 = cell5.equals((java.lang.Object) (byte) 0);
        boolean boolean11 = board3.equals((java.lang.Object) cell5);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board3, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0205");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell(0, (int) ' ');
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean12 = cell9.equals((java.lang.Object) (-1.0f));
        boolean boolean13 = cell9.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell9.canMergeWith(cell14);
        int int16 = cell9.getValue();
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        boolean boolean23 = cell17.canMergeWith(cell21);
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean26 = cell24.canMergeWith(cell25);
        boolean boolean27 = cell25.isEmpty();
        java.lang.String str28 = cell25.toString();
        int int29 = cell25.getValue();
        boolean boolean30 = cell21.canMergeWith(cell25);
        boolean boolean31 = cell9.canMergeWith(cell25);
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell33 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean34 = cell32.canMergeWith(cell33);
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell36 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean37 = cell35.canMergeWith(cell36);
        boolean boolean38 = cell32.canMergeWith(cell36);
        java.lang.String str39 = cell36.toString();
        boolean boolean40 = cell25.canMergeWith(cell36);
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) (byte) 1, 52, cell36);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 52) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test0206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0206");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board9);
        java.lang.Class<?> wildcardClass11 = game10.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0207");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        boolean boolean4 = board0.equals((java.lang.Object) 10.0d);
        java.lang.Object obj5 = null;
        boolean boolean6 = board0.equals(obj5);
        java.lang.String str7 = board0.toString();
        ar.edu.unrc.game2048.model.Score score8 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board0, score8, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str7, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0208");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Direction direction2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean3 = game0.move(direction2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
    }

    @Test
    public void test0209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0209");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        java.lang.String str10 = cell1.toString();
        int int11 = cell1.getValue();
        int int12 = cell1.getValue();
        int int13 = cell1.getValue();
        java.lang.Class<?> wildcardClass14 = cell1.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(wildcardClass14);
    }

    @Test
    public void test0210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0210");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        int int4 = cell0.getValue();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game();
        int int6 = game5.getScore();
        boolean boolean7 = game5.isLosing();
        boolean boolean8 = cell0.equals((java.lang.Object) boolean7);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean12 = cell9.equals((java.lang.Object) (-1.0f));
        boolean boolean13 = cell9.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell9.canMergeWith(cell14);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell16 = cell0.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0211");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        boolean boolean4 = board0.equals((java.lang.Object) 10.0d);
        java.lang.Object obj5 = null;
        boolean boolean6 = board0.equals(obj5);
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board0.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0212");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        boolean boolean8 = cell5.isEmpty();
        boolean boolean10 = cell5.equals((java.lang.Object) (byte) 0);
        boolean boolean11 = board3.equals((java.lang.Object) cell5);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean14 = cell12.canMergeWith(cell13);
        boolean boolean16 = cell12.equals((java.lang.Object) ".");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell17 = cell5.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test0213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0213");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        int int2 = game0.getScore();
        ar.edu.unrc.game2048.view.GameView gameView3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController4 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
    }

    @Test
    public void test0214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0214");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.isWinning();
        ar.edu.unrc.game2048.view.GameView gameView4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController5 = new ar.edu.unrc.game2048.controller.GameController(game2, gameView4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0215");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isLosing();
        ar.edu.unrc.game2048.view.GameView gameView7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController8 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0216");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        int int7 = board4.getSize();
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board4.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test0217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0217");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        int int5 = game0.getScore();
        boolean boolean6 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board7 = game0.getBoard();
        boolean boolean8 = game0.isWinning();
        java.lang.Class<?> wildcardClass9 = game0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0218");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isFull();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game0.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0219");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        boolean boolean8 = cell6.isEmpty();
        boolean boolean9 = cell6.isEmpty();
        boolean boolean11 = cell6.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        boolean boolean14 = cell6.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell15.isEmpty();
        boolean boolean17 = cell12.canMergeWith(cell15);
        boolean boolean18 = cell12.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell19.canMergeWith(cell20);
        boolean boolean22 = cell20.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean28 = cell26.canMergeWith(cell27);
        boolean boolean29 = cell23.canMergeWith(cell27);
        boolean boolean30 = cell20.canMergeWith(cell27);
        boolean boolean31 = cell12.canMergeWith(cell27);
        int int32 = cell12.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((-1), (-1), cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, -1) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
    }

    @Test
    public void test0220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0220");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board8, tileSpawner10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0221");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isFull();
        java.lang.Class<?> wildcardClass7 = game3.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0222");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = board4.getSize();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board4.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
    }

    @Test
    public void test0223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0223");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0224");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game3.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0225");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean5 = game4.isWinning();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0226");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell7.canMergeWith(cell11);
        int int14 = cell11.getValue();
        int int15 = cell11.getValue();
        int int16 = cell11.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell17 = cell1.mergeWith(cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test0227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0227");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board9);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell13 = board9.getCell((int) 'a', 35);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (97, 35) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test0228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0228");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell11.isEmpty();
        boolean boolean14 = cell11.isEmpty();
        boolean boolean16 = cell11.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        boolean boolean19 = cell11.canMergeWith(cell17);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) (byte) 1, 52, cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test0229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0229");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = board4.getCell(1, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 35) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test0230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0230");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = board4.getSize();
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Cell cell9 = board4.getCell((int) (byte) 1, 0);
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult11 = board4.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(cell9);
    }

    @Test
    public void test0231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0231");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0232");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0233");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.Class<?> wildcardClass7 = cell1.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0234");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board9);
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board10);
        ar.edu.unrc.game2048.model.Board board12 = game11.getBoard();
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        boolean boolean16 = cell14.isEmpty();
        boolean boolean17 = cell14.isEmpty();
        boolean boolean19 = cell14.equals((java.lang.Object) (byte) 0);
        boolean boolean20 = board12.equals((java.lang.Object) cell14);
        int int21 = cell14.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board6.setCell(52, (int) (byte) -1, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(board12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test0235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0235");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game();
        int int5 = game4.getScore();
        ar.edu.unrc.game2048.model.Board board6 = game4.getBoard();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        int int8 = board6.getSize();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean12 = cell9.equals((java.lang.Object) (-1.0f));
        boolean boolean13 = cell9.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell9.canMergeWith(cell14);
        int int16 = cell9.getValue();
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        boolean boolean23 = cell17.canMergeWith(cell21);
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean26 = cell24.canMergeWith(cell25);
        boolean boolean27 = cell25.isEmpty();
        java.lang.String str28 = cell25.toString();
        int int29 = cell25.getValue();
        boolean boolean30 = cell21.canMergeWith(cell25);
        boolean boolean31 = cell9.canMergeWith(cell25);
        boolean boolean32 = board6.equals((java.lang.Object) cell25);
        boolean boolean33 = cell2.canMergeWith(cell25);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell34 = cell0.mergeWith(cell25);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test0236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0236");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        java.lang.String str3 = board1.toString();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        boolean boolean9 = cell6.equals((java.lang.Object) (-1.0f));
        boolean boolean10 = cell6.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell6.canMergeWith(cell11);
        java.lang.String str13 = cell11.toString();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) (byte) 100, (int) (byte) -1, cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
    }

    @Test
    public void test0237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0237");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        java.lang.Class<?> wildcardClass5 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0238");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        boolean boolean5 = game3.isLosing();
        boolean boolean6 = game3.isLosing();
        boolean boolean7 = game3.isLosing();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0239");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isLosing();
        int int7 = game3.getScore();
        boolean boolean8 = game3.isLosing();
        java.lang.Class<?> wildcardClass9 = game3.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0240");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.view.GameView gameView7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController8 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0241");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean8 = game7.isFull();
        ar.edu.unrc.game2048.view.GameView gameView9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController10 = new ar.edu.unrc.game2048.controller.GameController(game7, gameView9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0242");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = board4.getCell((int) (byte) 10, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 35) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0243");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game0.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0244");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board7 = game6.getBoard();
        ar.edu.unrc.game2048.model.Cell cell10 = board7.getCell(1, 1);
        int int11 = cell10.getValue();
        java.lang.String str12 = cell10.toString();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 1, (int) (short) 100, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
    }

    @Test
    public void test0245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0245");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        java.lang.Class<?> wildcardClass8 = positionSet6.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test0246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0246");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean12 = board10.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet13 = board10.getEmptyPositions();
        int int14 = board10.getSize();
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game(board10);
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board10);
        boolean boolean17 = board8.equals((java.lang.Object) board10);
        java.lang.Class<?> wildcardClass18 = board10.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test0247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0247");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        int int7 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean9 = game8.isLosing();
        boolean boolean10 = game8.isFull();
        boolean boolean11 = game8.isFull();
        boolean boolean12 = game8.isWinning();
        boolean boolean13 = board1.equals((java.lang.Object) game8);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell19.canMergeWith(cell20);
        boolean boolean22 = cell16.canMergeWith(cell20);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        boolean boolean26 = cell24.isEmpty();
        boolean boolean27 = cell24.isEmpty();
        boolean boolean29 = cell24.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell30 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        boolean boolean32 = cell24.canMergeWith(cell30);
        boolean boolean33 = cell20.canMergeWith(cell24);
        int int34 = cell20.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell(52, (int) (short) 1, cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 1) is outside the 10x10 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
    }

    @Test
    public void test0248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0248");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = board2.getCell(4, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (4, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0249");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult4 = board2.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0250");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.isWinning();
        ar.edu.unrc.game2048.view.GameView gameView7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController8 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0251");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        boolean boolean10 = cell8.isEmpty();
        boolean boolean11 = cell8.isEmpty();
        boolean boolean13 = cell8.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        boolean boolean16 = cell8.canMergeWith(cell14);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell17.isEmpty();
        boolean boolean19 = cell14.canMergeWith(cell17);
        int int20 = cell17.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) '4', (int) (byte) 0, cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test0252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0252");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        boolean boolean4 = game2.isFull();
        ar.edu.unrc.game2048.view.GameView gameView5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController6 = new ar.edu.unrc.game2048.controller.GameController(game2, gameView5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0253");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isLosing();
        boolean boolean8 = game5.isFull();
        boolean boolean9 = game5.isLosing();
        ar.edu.unrc.game2048.model.Board board10 = game5.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController12 = new ar.edu.unrc.game2048.controller.GameController(game5, gameView11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(board10);
    }

    @Test
    public void test0254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0254");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell11.isEmpty();
        java.lang.String str14 = cell11.toString();
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board15);
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board16);
        ar.edu.unrc.game2048.model.Board board18 = game17.getBoard();
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell19.canMergeWith(cell20);
        boolean boolean22 = cell20.isEmpty();
        boolean boolean23 = cell20.isEmpty();
        boolean boolean25 = cell20.equals((java.lang.Object) (byte) 0);
        boolean boolean26 = board18.equals((java.lang.Object) cell20);
        boolean boolean27 = cell11.canMergeWith(cell20);
        // The following exception was thrown during execution in test generation
        try {
            board0.setCell((int) (short) 1, (int) (byte) 10, cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(board18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
    }

    @Test
    public void test0255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0255");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        int int7 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean9 = game8.isLosing();
        boolean boolean10 = game8.isFull();
        boolean boolean11 = game8.isFull();
        boolean boolean12 = game8.isWinning();
        boolean boolean13 = board1.equals((java.lang.Object) game8);
        int int14 = board1.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell17 = board1.getCell((-1), (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 100) is outside the 10x10 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
    }

    @Test
    public void test0256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0256");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test0257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0257");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0258");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        java.lang.String str4 = cell1.toString();
        int int5 = cell1.getValue();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board7);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell11.isEmpty();
        boolean boolean14 = cell11.isEmpty();
        boolean boolean16 = cell11.equals((java.lang.Object) (byte) 0);
        boolean boolean17 = board9.equals((java.lang.Object) cell11);
        boolean boolean18 = cell1.canMergeWith(cell11);
        int int19 = cell11.getValue();
        boolean boolean20 = cell11.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test0259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0259");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        int int6 = board3.getSize();
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board3, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test0260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0260");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board8);
        int int11 = board8.getSize();
        ar.edu.unrc.game2048.model.Direction direction12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult13 = board8.move(direction12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
    }

    @Test
    public void test0261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0261");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test0262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0262");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game5.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test0263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0263");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        boolean boolean5 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        boolean boolean12 = cell10.isEmpty();
        boolean boolean13 = cell10.isEmpty();
        boolean boolean15 = cell10.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        boolean boolean18 = cell10.canMergeWith(cell16);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell19.canMergeWith(cell20);
        boolean boolean22 = cell20.isEmpty();
        int int23 = cell20.getValue();
        boolean boolean24 = cell10.canMergeWith(cell20);
        // The following exception was thrown during execution in test generation
        try {
            board6.setCell((int) (short) -1, 0, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test0264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0264");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        boolean boolean5 = game3.isLosing();
        boolean boolean6 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board7 = game3.getBoard();
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board7.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
    }

    @Test
    public void test0265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0265");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board6);
        boolean boolean10 = board8.equals((java.lang.Object) (-1));
        boolean boolean11 = cell0.equals((java.lang.Object) boolean10);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean14 = cell12.canMergeWith(cell13);
        boolean boolean15 = cell13.isEmpty();
        boolean boolean16 = cell13.isEmpty();
        boolean boolean18 = cell13.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        boolean boolean21 = cell13.canMergeWith(cell19);
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean23 = cell22.isEmpty();
        boolean boolean24 = cell19.canMergeWith(cell22);
        boolean boolean25 = cell19.isEmpty();
        boolean boolean26 = cell19.isEmpty();
        int int27 = cell19.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell28 = cell0.mergeWith(cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
    }

    @Test
    public void test0266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0266");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell11.isEmpty();
        boolean boolean14 = cell11.isEmpty();
        boolean boolean16 = cell11.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        boolean boolean19 = cell11.canMergeWith(cell17);
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell20.isEmpty();
        boolean boolean22 = cell17.canMergeWith(cell20);
        int int23 = cell20.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell24 = cell0.mergeWith(cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
    }

    @Test
    public void test0267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0267");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0268");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        java.lang.String str10 = board8.toString();
        java.lang.String str11 = board8.toString();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell14.canMergeWith(cell15);
        boolean boolean17 = cell15.isEmpty();
        boolean boolean18 = cell15.isEmpty();
        boolean boolean20 = cell15.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str22 = cell21.toString();
        boolean boolean23 = cell15.canMergeWith(cell21);
        java.lang.String str24 = cell15.toString();
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean27 = cell25.canMergeWith(cell26);
        boolean boolean28 = cell26.isEmpty();
        java.lang.String str29 = cell26.toString();
        boolean boolean30 = cell15.canMergeWith(cell26);
        // The following exception was thrown during execution in test generation
        try {
            board8.setCell((int) (short) -1, (int) (byte) 1, cell26);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str10, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
    }

    @Test
    public void test0269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0269");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.isFull();
        int int3 = game0.getScore();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game0.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0270");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean5 = board3.equals((java.lang.Object) (-1));
        ar.edu.unrc.game2048.model.Cell cell8 = board3.getCell((int) ' ', (int) ' ');
        ar.edu.unrc.game2048.model.Cell cell11 = null;
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell((int) '4', (-1), cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell cannot be null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell8);
    }

    @Test
    public void test0271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0271");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        java.lang.String str4 = cell1.toString();
        int int5 = cell1.getValue();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board7);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell11.isEmpty();
        boolean boolean14 = cell11.isEmpty();
        boolean boolean16 = cell11.equals((java.lang.Object) (byte) 0);
        boolean boolean17 = board9.equals((java.lang.Object) cell11);
        boolean boolean18 = cell1.canMergeWith(cell11);
        int int19 = cell11.getValue();
        ar.edu.unrc.game2048.model.Cell cell21 = new ar.edu.unrc.game2048.model.Cell(2048);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell22 = cell11.mergeWith(cell21);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and 2048");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test0272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0272");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board1.toString();
        int int3 = board1.getSize();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        boolean boolean12 = cell6.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        boolean boolean16 = cell14.isEmpty();
        java.lang.String str17 = cell14.toString();
        int int18 = cell14.getValue();
        boolean boolean19 = cell10.canMergeWith(cell14);
        java.lang.String str20 = cell10.toString();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) (short) 1, 52, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test0273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0273");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        int int4 = board2.getSize();
        java.lang.String str5 = board2.toString();
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
// flaky "3) test0273(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str5 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    4|\n+-----+-----+-----+-----+\n" + "'", str5, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    4|\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0274");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        boolean boolean8 = cell6.isEmpty();
        boolean boolean9 = cell6.isEmpty();
        boolean boolean11 = cell6.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        boolean boolean14 = cell6.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell15.isEmpty();
        boolean boolean17 = cell12.canMergeWith(cell15);
        board2.setCell((int) ' ', (int) 'a', cell15);
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean23 = cell21.canMergeWith(cell22);
        boolean boolean24 = cell22.isEmpty();
        boolean boolean25 = cell22.isEmpty();
        boolean boolean27 = cell22.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str29 = cell28.toString();
        boolean boolean30 = cell22.canMergeWith(cell28);
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean32 = cell31.isEmpty();
        boolean boolean33 = cell28.canMergeWith(cell31);
        boolean boolean34 = cell28.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell36 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean37 = cell35.canMergeWith(cell36);
        boolean boolean38 = cell36.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell39 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean41 = cell39.canMergeWith(cell40);
        ar.edu.unrc.game2048.model.Cell cell42 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell43 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean44 = cell42.canMergeWith(cell43);
        boolean boolean45 = cell39.canMergeWith(cell43);
        boolean boolean46 = cell36.canMergeWith(cell43);
        boolean boolean47 = cell28.canMergeWith(cell43);
        ar.edu.unrc.game2048.model.Cell cell48 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str49 = cell48.toString();
        boolean boolean51 = cell48.equals((java.lang.Object) (-1.0f));
        boolean boolean52 = cell48.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell53 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean54 = cell48.canMergeWith(cell53);
        java.lang.String str55 = cell53.toString();
        boolean boolean56 = cell28.canMergeWith(cell53);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) (short) 100, 35, cell53);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 35) is outside the 100x100 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
    }

    @Test
    public void test0275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0275");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        int int7 = game0.getScore();
        boolean boolean8 = game0.isFull();
        ar.edu.unrc.game2048.view.GameView gameView9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController10 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0276");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board0.toString();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str7 = cell6.toString();
        boolean boolean9 = cell6.equals((java.lang.Object) (-1.0f));
        boolean boolean10 = cell6.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell6.canMergeWith(cell11);
        int int13 = cell6.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board0.setCell(2048, (int) ' ', cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (2048, 32) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test0277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0277");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board5.getSize();
        int int7 = board5.getSize();
        ar.edu.unrc.game2048.model.Score score8 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board5, score8, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test0278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0278");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        int int7 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell8.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean17 = cell15.canMergeWith(cell16);
        boolean boolean18 = cell16.isEmpty();
        java.lang.String str19 = cell16.toString();
        int int20 = cell16.getValue();
        boolean boolean21 = cell12.canMergeWith(cell16);
        boolean boolean22 = cell0.canMergeWith(cell16);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean28 = cell26.canMergeWith(cell27);
        boolean boolean29 = cell23.canMergeWith(cell27);
        java.lang.String str30 = cell27.toString();
        boolean boolean31 = cell16.canMergeWith(cell27);
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        boolean boolean35 = cell32.equals((java.lang.Object) (-1.0f));
        boolean boolean36 = cell32.isEmpty();
        boolean boolean37 = cell32.isEmpty();
        boolean boolean38 = cell16.canMergeWith(cell32);
        ar.edu.unrc.game2048.model.Cell cell39 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean40 = cell16.canMergeWith(cell39);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test0279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0279");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board8 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board9 = game0.getBoard();
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board13);
        boolean boolean15 = cell12.equals((java.lang.Object) board13);
        boolean boolean16 = cell12.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell(35, (int) '4', cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (35, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test0280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0280");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = board0.getCell((int) (byte) 100, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0281");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board5.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0282");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        boolean boolean8 = cell6.isEmpty();
        boolean boolean9 = cell6.isEmpty();
        boolean boolean11 = cell6.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        boolean boolean14 = cell6.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell15.isEmpty();
        boolean boolean17 = cell12.canMergeWith(cell15);
        board2.setCell((int) ' ', (int) 'a', cell15);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell19.canMergeWith(cell20);
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean24 = cell22.canMergeWith(cell23);
        boolean boolean25 = cell19.canMergeWith(cell23);
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean28 = cell26.canMergeWith(cell27);
        boolean boolean29 = cell27.isEmpty();
        java.lang.String str30 = cell27.toString();
        int int31 = cell27.getValue();
        boolean boolean32 = cell23.canMergeWith(cell27);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell33 = cell15.mergeWith(cell23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test0283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0283");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        java.lang.String str10 = cell1.toString();
        int int11 = cell1.getValue();
        int int12 = cell1.getValue();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board14 = game13.getBoard();
        int int15 = game13.getScore();
        int int16 = game13.getScore();
        boolean boolean17 = cell1.equals((java.lang.Object) int16);
        java.lang.Class<?> wildcardClass18 = cell1.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(board14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test0284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0284");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        java.lang.String str7 = board4.toString();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = board4.getCell((int) (byte) -1, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
// flaky "4) test0284(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str7 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n" + "'", str7, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0285");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        boolean boolean4 = game2.isFull();
        java.lang.Class<?> wildcardClass5 = game2.getClass();
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test0286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0286");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isWinning();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.isWinning();
        boolean boolean8 = game0.isLosing();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0287");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell10.isEmpty();
        boolean boolean12 = cell7.canMergeWith(cell10);
        boolean boolean13 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell14.canMergeWith(cell15);
        boolean boolean17 = cell15.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean20 = cell18.canMergeWith(cell19);
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean23 = cell21.canMergeWith(cell22);
        boolean boolean24 = cell18.canMergeWith(cell22);
        boolean boolean25 = cell15.canMergeWith(cell22);
        boolean boolean26 = cell7.canMergeWith(cell22);
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        boolean boolean30 = cell27.equals((java.lang.Object) (-1.0f));
        boolean boolean31 = cell27.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean33 = cell27.canMergeWith(cell32);
        java.lang.String str34 = cell32.toString();
        boolean boolean35 = cell7.canMergeWith(cell32);
        ar.edu.unrc.game2048.model.Board board36 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board37 = new ar.edu.unrc.game2048.model.Board(board36);
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell41 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean42 = cell40.canMergeWith(cell41);
        boolean boolean43 = cell41.isEmpty();
        boolean boolean44 = cell41.isEmpty();
        boolean boolean46 = cell41.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell47 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str48 = cell47.toString();
        boolean boolean49 = cell41.canMergeWith(cell47);
        board37.setCell((int) (byte) 1, 0, cell47);
        ar.edu.unrc.game2048.model.Game game51 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board52 = game51.getBoard();
        boolean boolean53 = game51.isLosing();
        boolean boolean54 = game51.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board55 = game51.getBoard();
        boolean boolean56 = game51.isWinning();
        boolean boolean57 = cell47.equals((java.lang.Object) boolean56);
        int int58 = cell47.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell59 = cell32.mergeWith(cell47);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(board52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertNotNull(board55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 0 + "'", int58 == 0);
    }

    @Test
    public void test0288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0288");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        boolean boolean4 = board0.equals((java.lang.Object) 10.0d);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean10 = cell7.equals((java.lang.Object) (-1.0f));
        boolean boolean11 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell7.canMergeWith(cell12);
        int int14 = cell7.getValue();
        int int15 = cell7.getValue();
        java.lang.String str16 = cell7.toString();
        // The following exception was thrown during execution in test generation
        try {
            board0.setCell((int) (short) 100, 300, cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 300) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
    }

    @Test
    public void test0289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0289");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean15 = board9.equals((java.lang.Object) board11);
        int int16 = board9.getSize();
        ar.edu.unrc.game2048.model.Score score17 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner18 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game19 = new ar.edu.unrc.game2048.model.Game(board9, score17, tileSpawner18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
    }

    @Test
    public void test0290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0290");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0291");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean15 = board9.equals((java.lang.Object) board11);
        ar.edu.unrc.game2048.model.Score score16 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner17 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game18 = new ar.edu.unrc.game2048.model.Game(board9, score16, tileSpawner17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0292");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        boolean boolean8 = cell6.isEmpty();
        boolean boolean9 = cell6.isEmpty();
        boolean boolean11 = cell6.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        boolean boolean14 = cell6.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell15.isEmpty();
        boolean boolean17 = cell12.canMergeWith(cell15);
        board2.setCell((int) ' ', (int) 'a', cell15);
        ar.edu.unrc.game2048.model.Score score19 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner20 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game21 = new ar.edu.unrc.game2048.model.Game(board2, score19, tileSpawner20);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test0293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0293");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean7 = board5.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board5.getEmptyPositions();
        int int9 = board5.getSize();
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean13 = board1.equals((java.lang.Object) game12);
        ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board15 = game14.getBoard();
        boolean boolean16 = game14.isLosing();
        boolean boolean17 = game14.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board18 = game14.getBoard();
        ar.edu.unrc.game2048.model.Board board19 = new ar.edu.unrc.game2048.model.Board(board18);
        int int20 = board18.getSize();
        ar.edu.unrc.game2048.model.Board board21 = new ar.edu.unrc.game2048.model.Board(board18);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet22 = board18.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board23 = new ar.edu.unrc.game2048.model.Board(board18);
        boolean boolean24 = board1.equals((java.lang.Object) board18);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(board18);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 4 + "'", int20 == 4);
        org.junit.Assert.assertNotNull(positionSet22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test0294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0294");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        int int3 = cell0.getValue();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board7 = game6.getBoard();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        boolean boolean11 = cell9.isEmpty();
        boolean boolean12 = cell9.isEmpty();
        boolean boolean14 = cell9.equals((java.lang.Object) (byte) 0);
        boolean boolean15 = board7.equals((java.lang.Object) cell9);
        int int16 = cell9.getValue();
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        boolean boolean23 = cell17.canMergeWith(cell21);
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean26 = cell24.canMergeWith(cell25);
        boolean boolean27 = cell25.isEmpty();
        boolean boolean28 = cell25.isEmpty();
        boolean boolean30 = cell25.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str32 = cell31.toString();
        boolean boolean33 = cell25.canMergeWith(cell31);
        boolean boolean34 = cell21.canMergeWith(cell25);
        boolean boolean35 = cell21.isEmpty();
        boolean boolean36 = cell9.canMergeWith(cell21);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell37 = cell0.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
    }

    @Test
    public void test0295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0295");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        int int3 = board2.getSize();
        java.lang.Class<?> wildcardClass4 = board2.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test0296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0296");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isLosing();
        boolean boolean8 = game5.isFull();
        boolean boolean9 = game5.isLosing();
        boolean boolean10 = game5.isLosing();
        ar.edu.unrc.game2048.model.Board board11 = game5.getBoard();
        java.lang.Class<?> wildcardClass12 = game5.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test0297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0297");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isLosing();
        int int7 = game3.getScore();
        boolean boolean8 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board9 = game3.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController11 = new ar.edu.unrc.game2048.controller.GameController(game3, gameView10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
    }

    @Test
    public void test0298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0298");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0299");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        int int6 = board3.getSize();
        java.lang.Class<?> wildcardClass7 = board3.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0300");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean15 = board9.equals((java.lang.Object) board11);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board9.getEmptyPositions();
        java.lang.Class<?> wildcardClass17 = board9.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertNotNull(wildcardClass17);
    }

    @Test
    public void test0301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0301");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game();
        int int6 = game5.getScore();
        ar.edu.unrc.game2048.model.Board board7 = game5.getBoard();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board7);
        boolean boolean9 = game8.isLosing();
        boolean boolean10 = board0.equals((java.lang.Object) boolean9);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board0, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0302");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board1.toString();
        int int3 = board1.getSize();
        int int4 = board1.getSize();
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board1, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0303");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board8 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board8);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell12 = board8.getCell((int) (short) 10, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
    }

    @Test
    public void test0304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0304");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        int int7 = board4.getSize();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        boolean boolean13 = cell10.equals((java.lang.Object) (-1.0f));
        boolean boolean14 = cell10.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell10.canMergeWith(cell15);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        boolean boolean20 = cell17.equals((java.lang.Object) (-1.0f));
        boolean boolean21 = cell17.isEmpty();
        boolean boolean22 = cell17.isEmpty();
        boolean boolean23 = cell15.canMergeWith(cell17);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) (byte) 100, (int) '4', cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test0305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0305");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean15 = board9.equals((java.lang.Object) board11);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board9.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner17 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game18 = new ar.edu.unrc.game2048.model.Game(board9, tileSpawner17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(positionSet16);
    }

    @Test
    public void test0306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0306");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet10 = board9.getEmptyPositions();
        java.lang.String str11 = board9.toString();
        ar.edu.unrc.game2048.model.Score score12 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner13 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board9, score12, tileSpawner13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(positionSet10);
// flaky "5) test0306(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str11 + "' != '" + "+-----+-----+-----+-----+\n|    4|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str11, "+-----+-----+-----+-----+\n|    4|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0307");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        boolean boolean4 = cell1.equals((java.lang.Object) board2);
        boolean boolean5 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board8);
        ar.edu.unrc.game2048.model.Cell cell12 = board8.getCell((int) 'a', 0);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell13 = cell1.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell12);
    }

    @Test
    public void test0308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0308");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = game0.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
    }

    @Test
    public void test0309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0309");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet9 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score10 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board4, score10, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertNotNull(positionSet9);
    }

    @Test
    public void test0310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0310");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board0.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test0311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0311");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Score score11 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board10, score11, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0312");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean9 = game8.isLosing();
        ar.edu.unrc.game2048.model.Board board10 = game8.getBoard();
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        boolean boolean19 = cell13.canMergeWith(cell17);
        int int20 = cell17.getValue();
        int int21 = cell17.getValue();
        int int22 = cell17.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board10.setCell(100, (int) 'a', cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 97) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
    }

    @Test
    public void test0313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0313");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet10 = board9.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board9, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(positionSet10);
    }

    @Test
    public void test0314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0314");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isLosing();
        java.lang.Class<?> wildcardClass7 = game0.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0315");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        int int3 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test0316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0316");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Score score2 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1, score2, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0317");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        boolean boolean5 = game3.isLosing();
        boolean boolean6 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board7 = game3.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board7.getEmptyPositions();
        java.lang.Class<?> wildcardClass9 = positionSet8.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test0318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0318");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        int int3 = board2.getSize();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 100 + "'", int3 == 100);
    }

    @Test
    public void test0319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0319");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult4 = board0.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test0320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0320");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet10 = board9.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score11 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board9, score11, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(positionSet10);
    }

    @Test
    public void test0321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0321");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game();
        int int8 = game7.getScore();
        boolean boolean9 = game7.hasEmptyCells();
        boolean boolean10 = game7.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game7.getBoard();
        boolean boolean12 = board4.equals((java.lang.Object) board11);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game();
        int int18 = game17.getScore();
        ar.edu.unrc.game2048.model.Board board19 = game17.getBoard();
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game(board19);
        int int21 = board19.getSize();
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        boolean boolean25 = cell22.equals((java.lang.Object) (-1.0f));
        boolean boolean26 = cell22.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean28 = cell22.canMergeWith(cell27);
        int int29 = cell22.getValue();
        ar.edu.unrc.game2048.model.Cell cell30 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean32 = cell30.canMergeWith(cell31);
        ar.edu.unrc.game2048.model.Cell cell33 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean35 = cell33.canMergeWith(cell34);
        boolean boolean36 = cell30.canMergeWith(cell34);
        ar.edu.unrc.game2048.model.Cell cell37 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell38 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean39 = cell37.canMergeWith(cell38);
        boolean boolean40 = cell38.isEmpty();
        java.lang.String str41 = cell38.toString();
        int int42 = cell38.getValue();
        boolean boolean43 = cell34.canMergeWith(cell38);
        boolean boolean44 = cell22.canMergeWith(cell38);
        boolean boolean45 = board19.equals((java.lang.Object) cell38);
        boolean boolean46 = cell15.canMergeWith(cell38);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell(1, (int) (short) 10, cell38);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(board19);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 4 + "'", int21 == 4);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
    }

    @Test
    public void test0322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0322");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell6.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        boolean boolean12 = cell6.canMergeWith(cell10);
        boolean boolean13 = cell6.isEmpty();
        boolean boolean14 = board4.equals((java.lang.Object) boolean13);
        java.lang.String str15 = board4.toString();
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean20 = cell18.canMergeWith(cell19);
        boolean boolean22 = cell18.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        boolean boolean26 = cell24.isEmpty();
        boolean boolean27 = cell24.isEmpty();
        boolean boolean29 = cell24.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell30 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        boolean boolean32 = cell24.canMergeWith(cell30);
        java.lang.String str33 = cell24.toString();
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean36 = cell34.canMergeWith(cell35);
        boolean boolean37 = cell35.isEmpty();
        java.lang.String str38 = cell35.toString();
        boolean boolean39 = cell24.canMergeWith(cell35);
        boolean boolean40 = cell18.canMergeWith(cell24);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) '4', 10, cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
// flaky "6) test0322(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str15 + "' != '" + "+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n" + "'", str15, "+-----+-----+-----+-----+\n|     |    4|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
    }

    @Test
    public void test0323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0323");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        int int7 = board4.getSize();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        boolean boolean13 = cell10.equals((java.lang.Object) (-1.0f));
        boolean boolean14 = cell10.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell10.canMergeWith(cell15);
        int int17 = cell10.getValue();
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean20 = cell18.canMergeWith(cell19);
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean23 = cell21.canMergeWith(cell22);
        boolean boolean24 = cell18.canMergeWith(cell22);
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean27 = cell25.canMergeWith(cell26);
        boolean boolean28 = cell26.isEmpty();
        java.lang.String str29 = cell26.toString();
        int int30 = cell26.getValue();
        boolean boolean31 = cell22.canMergeWith(cell26);
        boolean boolean32 = cell10.canMergeWith(cell26);
        boolean boolean33 = cell10.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) ' ', (int) ' ', cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (32, 32) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
    }

    @Test
    public void test0324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0324");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.isWinning();
        ar.edu.unrc.game2048.view.GameView gameView3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController4 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test0325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0325");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        int int5 = game0.getScore();
        boolean boolean6 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board7 = game0.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(board7);
    }

    @Test
    public void test0326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0326");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isWinning();
        boolean boolean5 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        ar.edu.unrc.game2048.view.GameView gameView8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController9 = new ar.edu.unrc.game2048.controller.GameController(game7, gameView8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test0327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0327");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game();
        int int4 = game3.getScore();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.isWinning();
        boolean boolean8 = board1.equals((java.lang.Object) boolean7);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean10 = game9.isWinning();
        ar.edu.unrc.game2048.model.Direction direction11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = game9.move(direction11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test0328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0328");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        java.lang.String str4 = cell1.toString();
        java.lang.String str5 = cell1.toString();
        java.lang.Class<?> wildcardClass6 = cell1.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0329");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        boolean boolean13 = cell10.equals((java.lang.Object) (-1.0f));
        java.lang.String str14 = cell10.toString();
        board2.setCell((int) (byte) 0, 1, cell10);
        java.lang.Class<?> wildcardClass16 = cell10.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test0330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0330");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.isFull();
        boolean boolean8 = game0.isWinning();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0331");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        boolean boolean10 = cell4.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell12.isEmpty();
        boolean boolean15 = cell12.isEmpty();
        boolean boolean17 = cell12.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        boolean boolean20 = cell12.canMergeWith(cell18);
        boolean boolean21 = cell8.canMergeWith(cell12);
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell(52, (int) (short) 1, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 1) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test0332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0332");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.isWinning();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game0.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0333");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isLosing();
        boolean boolean8 = game5.isFull();
        boolean boolean9 = game5.isLosing();
        ar.edu.unrc.game2048.model.Board board10 = game5.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell13 = board10.getCell(0, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 4) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(board10);
    }

    @Test
    public void test0334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0334");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board1, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0335");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        boolean boolean8 = cell6.isEmpty();
        boolean boolean9 = cell6.isEmpty();
        boolean boolean11 = cell6.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        boolean boolean14 = cell6.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell15.isEmpty();
        boolean boolean17 = cell12.canMergeWith(cell15);
        board2.setCell((int) ' ', (int) 'a', cell15);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell19.canMergeWith(cell20);
        boolean boolean22 = cell20.isEmpty();
        boolean boolean23 = cell20.isEmpty();
        boolean boolean25 = cell20.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str27 = cell26.toString();
        boolean boolean28 = cell20.canMergeWith(cell26);
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean30 = cell29.isEmpty();
        boolean boolean31 = cell26.canMergeWith(cell29);
        boolean boolean32 = cell26.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell33 = cell15.mergeWith(cell26);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test0336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0336");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        boolean boolean4 = cell1.equals((java.lang.Object) board2);
        boolean boolean5 = cell0.canMergeWith(cell1);
        int int6 = cell1.getValue();
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell7.canMergeWith(cell11);
        int int14 = cell11.getValue();
        int int15 = cell11.getValue();
        int int16 = cell11.getValue();
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        boolean boolean20 = cell18.isEmpty();
        boolean boolean21 = cell18.isEmpty();
        boolean boolean22 = cell18.isEmpty();
        ar.edu.unrc.game2048.model.Board board24 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board25 = new ar.edu.unrc.game2048.model.Board(board24);
        ar.edu.unrc.game2048.model.Board board26 = new ar.edu.unrc.game2048.model.Board(board24);
        ar.edu.unrc.game2048.model.Cell cell29 = board24.getCell(0, (int) ' ');
        boolean boolean30 = cell18.canMergeWith(cell29);
        int int31 = cell18.getValue();
        boolean boolean32 = cell11.canMergeWith(cell18);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell33 = cell1.mergeWith(cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
    }

    @Test
    public void test0337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0337");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        int int5 = game0.getScore();
        boolean boolean6 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.view.GameView gameView7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController8 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0338");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board8 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board9 = game0.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board9, tileSpawner10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
        org.junit.Assert.assertNotNull(board9);
    }

    @Test
    public void test0339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0339");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell(1, 1);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board1.getCell(10, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertNotNull(cell4);
    }

    @Test
    public void test0340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0340");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isWinning();
        boolean boolean5 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board6.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test0341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0341");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isLosing();
        boolean boolean7 = game3.isWinning();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0342");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        int int7 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean9 = game8.isLosing();
        boolean boolean10 = game8.isFull();
        boolean boolean11 = game8.isFull();
        boolean boolean12 = game8.isWinning();
        boolean boolean13 = board1.equals((java.lang.Object) game8);
        ar.edu.unrc.game2048.model.Score score14 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner15 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game16 = new ar.edu.unrc.game2048.model.Game(board1, score14, tileSpawner15);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0343");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = game2.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0344");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game0.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0345");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        boolean boolean3 = board1.equals((java.lang.Object) 100L);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board4.getEmptyPositions();
        boolean boolean7 = board1.equals((java.lang.Object) board4);
        java.lang.String str8 = board4.toString();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell11 = board4.getCell((int) (byte) -1, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str8, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0346");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        boolean boolean8 = cell5.isEmpty();
        boolean boolean10 = cell5.equals((java.lang.Object) (byte) 0);
        boolean boolean11 = board3.equals((java.lang.Object) cell5);
        int int12 = cell5.getValue();
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        boolean boolean19 = cell13.canMergeWith(cell17);
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        boolean boolean23 = cell21.isEmpty();
        boolean boolean24 = cell21.isEmpty();
        boolean boolean26 = cell21.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        boolean boolean29 = cell21.canMergeWith(cell27);
        boolean boolean30 = cell17.canMergeWith(cell21);
        boolean boolean31 = cell17.isEmpty();
        boolean boolean32 = cell5.canMergeWith(cell17);
        ar.edu.unrc.game2048.model.Board board34 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet35 = board34.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board36 = new ar.edu.unrc.game2048.model.Board(board34);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet37 = board36.getEmptyPositions();
        java.lang.Object obj38 = null;
        boolean boolean39 = board36.equals(obj38);
        ar.edu.unrc.game2048.model.Board board40 = new ar.edu.unrc.game2048.model.Board(board36);
        boolean boolean41 = cell17.equals((java.lang.Object) board36);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner42 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game43 = new ar.edu.unrc.game2048.model.Game(board36, tileSpawner42);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(positionSet35);
        org.junit.Assert.assertNotNull(positionSet37);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
    }

    @Test
    public void test0347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0347");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        boolean boolean5 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test0348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0348");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean4 = cell2.canMergeWith(cell3);
        boolean boolean5 = cell3.isEmpty();
        boolean boolean6 = cell3.isEmpty();
        boolean boolean8 = cell3.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell12.isEmpty();
        boolean boolean14 = cell9.canMergeWith(cell12);
        boolean boolean15 = cell9.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        boolean boolean19 = cell17.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        boolean boolean26 = cell20.canMergeWith(cell24);
        boolean boolean27 = cell17.canMergeWith(cell24);
        boolean boolean28 = cell9.canMergeWith(cell24);
        boolean boolean29 = board1.equals((java.lang.Object) cell24);
        ar.edu.unrc.game2048.model.Game game30 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Cell cell33 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean35 = cell33.canMergeWith(cell34);
        boolean boolean36 = cell34.isEmpty();
        int int37 = cell34.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell(0, 10, cell34);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 10) is outside the 10x10 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
    }

    @Test
    public void test0349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0349");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        boolean boolean5 = game3.isWinning();
        boolean boolean6 = game3.isFull();
        java.lang.Class<?> wildcardClass7 = game3.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0350");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.isFull();
        java.lang.Class<?> wildcardClass7 = game0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0351");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0352");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult6 = board3.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test0353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0353");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        java.lang.String str6 = board3.toString();
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board3, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
// flaky "7) test0353(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    4|\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    4|\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0354");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        boolean boolean5 = game0.isWinning();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game0.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0355");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController6 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0356");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult4 = board1.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test0357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0357");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        java.lang.String str7 = board4.toString();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Score score9 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board4, score9, tileSpawner10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
// flaky "8) test0357(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str7 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    4|    2|     |     |\n+-----+-----+-----+-----+\n" + "'", str7, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    4|    2|     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0358");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        java.lang.String str10 = cell1.toString();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell12.isEmpty();
        java.lang.String str15 = cell12.toString();
        boolean boolean16 = cell1.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Board board18 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board19 = new ar.edu.unrc.game2048.model.Board(board18);
        ar.edu.unrc.game2048.model.Board board20 = new ar.edu.unrc.game2048.model.Board(board18);
        ar.edu.unrc.game2048.model.Game game21 = new ar.edu.unrc.game2048.model.Game(board18);
        ar.edu.unrc.game2048.model.Board board22 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean24 = board22.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet25 = board22.getEmptyPositions();
        int int26 = board22.getSize();
        ar.edu.unrc.game2048.model.Game game27 = new ar.edu.unrc.game2048.model.Game(board22);
        ar.edu.unrc.game2048.model.Board board28 = new ar.edu.unrc.game2048.model.Board(board22);
        ar.edu.unrc.game2048.model.Game game29 = new ar.edu.unrc.game2048.model.Game(board22);
        boolean boolean30 = board18.equals((java.lang.Object) game29);
        boolean boolean31 = cell12.equals((java.lang.Object) board18);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner32 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game33 = new ar.edu.unrc.game2048.model.Game(board18, tileSpawner32);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(positionSet25);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 4 + "'", int26 == 4);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test0359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0359");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isWinning();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board8 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult10 = board8.move(direction9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
    }

    @Test
    public void test0360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0360");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        java.lang.Class<?> wildcardClass6 = positionSet5.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0361");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board0.getEmptyPositions();
        java.lang.Class<?> wildcardClass6 = board0.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0362");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean4 = board2.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board2.getEmptyPositions();
        int int6 = board2.getSize();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean10 = game9.isFull();
        boolean boolean11 = board1.equals((java.lang.Object) boolean10);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        boolean boolean17 = cell14.equals((java.lang.Object) (-1.0f));
        boolean boolean18 = cell14.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean20 = cell14.canMergeWith(cell19);
        int int21 = cell19.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) (byte) -1, (int) (byte) 10, cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 10) is outside the 1x1 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test0363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0363");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board2.getEmptyPositions();
        int int5 = board2.getSize();
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 100 + "'", int5 == 100);
    }

    @Test
    public void test0364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0364");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board5.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test0365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0365");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        int int5 = game3.getScore();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean14 = cell12.canMergeWith(cell13);
        boolean boolean15 = cell9.canMergeWith(cell13);
        int int16 = cell13.getValue();
        int int17 = cell13.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board6.setCell((int) (short) -1, (int) '#', cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 35) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test0366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0366");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        boolean boolean5 = cell2.equals((java.lang.Object) (-1.0f));
        boolean boolean6 = cell2.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean8 = cell2.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean12 = cell9.equals((java.lang.Object) (-1.0f));
        boolean boolean13 = cell9.isEmpty();
        boolean boolean14 = cell9.isEmpty();
        boolean boolean15 = cell7.canMergeWith(cell9);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell16 = cell0.mergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0367");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isWinning();
        boolean boolean5 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = game7.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test0368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0368");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game3.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test0369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0369");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board8 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = game0.move(direction9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
    }

    @Test
    public void test0370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0370");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board6.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board6);
        int int9 = board6.getSize();
        ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board13 = game12.getBoard();
        boolean boolean14 = game12.isLosing();
        ar.edu.unrc.game2048.model.Board board15 = game12.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board15.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet17 = board15.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean20 = cell18.canMergeWith(cell19);
        boolean boolean21 = cell19.isEmpty();
        boolean boolean22 = cell19.isEmpty();
        boolean boolean24 = cell19.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str26 = cell25.toString();
        boolean boolean27 = cell19.canMergeWith(cell25);
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean29 = cell28.isEmpty();
        boolean boolean30 = cell25.canMergeWith(cell28);
        boolean boolean31 = cell25.isEmpty();
        int int32 = cell25.getValue();
        boolean boolean33 = board15.equals((java.lang.Object) cell25);
        // The following exception was thrown during execution in test generation
        try {
            board6.setCell((int) (short) 100, (int) (byte) -1, cell25);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertNotNull(board13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertNotNull(positionSet17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test0371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0371");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        int int4 = board1.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board1.getCell(35, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (35, 52) is outside the 35x35 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
    }

    @Test
    public void test0372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0372");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        boolean boolean4 = game2.isFull();
        boolean boolean5 = game2.isLosing();
        ar.edu.unrc.game2048.view.GameView gameView6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController7 = new ar.edu.unrc.game2048.controller.GameController(game2, gameView6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0373");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board4.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test0374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0374");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isFull();
        boolean boolean8 = game5.isFull();
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = game5.move(direction9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0375");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Cell cell13 = board8.getCell(0, (int) ' ');
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell14.canMergeWith(cell15);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        boolean boolean20 = cell14.canMergeWith(cell18);
        int int21 = cell18.getValue();
        boolean boolean22 = cell13.canMergeWith(cell18);
        java.lang.String str23 = cell13.toString();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell(1, (-1), cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
    }

    @Test
    public void test0376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0376");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        boolean boolean5 = game3.isLosing();
        boolean boolean6 = game3.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board7 = game3.getBoard();
        boolean boolean9 = board7.equals((java.lang.Object) (byte) -1);
        int int10 = board7.getSize();
        boolean boolean11 = board2.equals((java.lang.Object) board7);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test0377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0377");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = board4.getSize();
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Cell cell9 = board4.getCell((int) (byte) 1, 0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet10 = board4.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(positionSet10);
    }

    @Test
    public void test0378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0378");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.view.GameView gameView6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController7 = new ar.edu.unrc.game2048.controller.GameController(game5, gameView6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0379");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board6.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board6);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet9 = board8.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score10 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board8, score10, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertNotNull(positionSet9);
    }

    @Test
    public void test0380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0380");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board1.getEmptyPositions();
        int int5 = board1.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell8 = board1.getCell(52, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 100) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test0381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0381");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        boolean boolean8 = cell5.isEmpty();
        boolean boolean10 = cell5.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        boolean boolean13 = cell5.canMergeWith(cell11);
        board1.setCell((int) (byte) 1, 0, cell11);
        ar.edu.unrc.game2048.model.Direction direction15 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult16 = board1.move(direction15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0382");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board7 = game0.getBoard();
        ar.edu.unrc.game2048.model.Score score8 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board7, score8, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
    }

    @Test
    public void test0383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0383");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean5 = game4.isFull();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0384");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isWinning();
        boolean boolean7 = game0.isLosing();
        int int8 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board9 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = game0.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(board9);
    }

    @Test
    public void test0385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0385");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        java.lang.Class<?> wildcardClass7 = game5.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0386");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean14 = cell12.canMergeWith(cell13);
        boolean boolean15 = cell9.canMergeWith(cell13);
        int int16 = cell13.getValue();
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        boolean boolean23 = cell17.canMergeWith(cell21);
        int int24 = cell21.getValue();
        ar.edu.unrc.game2048.model.Board board25 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board26 = new ar.edu.unrc.game2048.model.Board(board25);
        boolean boolean28 = board26.equals((java.lang.Object) 100L);
        ar.edu.unrc.game2048.model.Board board29 = new ar.edu.unrc.game2048.model.Board(board26);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet30 = board26.getEmptyPositions();
        boolean boolean31 = cell21.equals((java.lang.Object) board26);
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean33 = cell32.isEmpty();
        java.lang.String str34 = cell32.toString();
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell36 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean37 = cell35.canMergeWith(cell36);
        boolean boolean38 = cell36.isEmpty();
        boolean boolean39 = cell36.isEmpty();
        boolean boolean41 = cell36.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell42 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str43 = cell42.toString();
        boolean boolean44 = cell36.canMergeWith(cell42);
        ar.edu.unrc.game2048.model.Cell cell45 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean46 = cell45.isEmpty();
        boolean boolean47 = cell42.canMergeWith(cell45);
        java.lang.String str48 = cell42.toString();
        boolean boolean49 = cell32.canMergeWith(cell42);
        boolean boolean50 = cell21.canMergeWith(cell32);
        boolean boolean51 = cell13.canMergeWith(cell32);
        // The following exception was thrown during execution in test generation
        try {
            board6.setCell((int) (short) 0, (int) (short) -1, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(positionSet30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertEquals("'" + str34 + "' != '" + "." + "'", str34, ".");
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + false + "'", boolean50 == false);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
    }

    @Test
    public void test0387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0387");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean5 = board3.equals((java.lang.Object) (-1));
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board3, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0388");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.isFull();
        ar.edu.unrc.game2048.view.GameView gameView7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController8 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0389");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        int int7 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell8.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean17 = cell15.canMergeWith(cell16);
        boolean boolean18 = cell16.isEmpty();
        java.lang.String str19 = cell16.toString();
        int int20 = cell16.getValue();
        boolean boolean21 = cell12.canMergeWith(cell16);
        boolean boolean22 = cell0.canMergeWith(cell16);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean28 = cell26.canMergeWith(cell27);
        boolean boolean29 = cell23.canMergeWith(cell27);
        java.lang.String str30 = cell27.toString();
        boolean boolean31 = cell16.canMergeWith(cell27);
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        boolean boolean35 = cell32.equals((java.lang.Object) (-1.0f));
        boolean boolean36 = cell32.isEmpty();
        boolean boolean37 = cell32.isEmpty();
        boolean boolean38 = cell16.canMergeWith(cell32);
        java.lang.Class<?> wildcardClass39 = cell16.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(wildcardClass39);
    }

    @Test
    public void test0390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0390");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.hasEmptyCells();
        int int4 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game2.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test0391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0391");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isFull();
        ar.edu.unrc.game2048.model.Board board7 = game3.getBoard();
        boolean boolean8 = game3.isLosing();
        boolean boolean9 = game3.isWinning();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0392");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet10 = board9.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        boolean boolean19 = cell13.canMergeWith(cell17);
        java.lang.String str20 = cell17.toString();
        // The following exception was thrown during execution in test generation
        try {
            board9.setCell(100, (int) (byte) 100, cell17);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test0393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0393");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(2048, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (2048, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0394");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isWinning();
        boolean boolean6 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board7 = game0.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController9 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(board7);
    }

    @Test
    public void test0395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0395");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        int int7 = game5.getScore();
        boolean boolean8 = cell0.equals((java.lang.Object) game5);
        boolean boolean9 = game5.isFull();
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = game5.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0396");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        int int5 = game0.getScore();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game0.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test0397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0397");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board3);
        int int5 = board3.getSize();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
    }

    @Test
    public void test0398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0398");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean14 = cell12.canMergeWith(cell13);
        boolean boolean15 = cell13.isEmpty();
        boolean boolean16 = cell13.isEmpty();
        boolean boolean18 = cell13.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        boolean boolean21 = cell13.canMergeWith(cell19);
        board9.setCell((int) (byte) 1, 0, cell19);
        ar.edu.unrc.game2048.model.Game game23 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board24 = game23.getBoard();
        boolean boolean25 = game23.isLosing();
        boolean boolean26 = game23.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board27 = game23.getBoard();
        boolean boolean28 = game23.isWinning();
        boolean boolean29 = cell19.equals((java.lang.Object) boolean28);
        int int30 = cell19.getValue();
        ar.edu.unrc.game2048.model.Board board31 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board32 = new ar.edu.unrc.game2048.model.Board(board31);
        ar.edu.unrc.game2048.model.Game game33 = new ar.edu.unrc.game2048.model.Game(board32);
        ar.edu.unrc.game2048.model.Board board34 = game33.getBoard();
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell36 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean37 = cell35.canMergeWith(cell36);
        boolean boolean38 = cell36.isEmpty();
        boolean boolean39 = cell36.isEmpty();
        boolean boolean41 = cell36.equals((java.lang.Object) (byte) 0);
        boolean boolean42 = board34.equals((java.lang.Object) cell36);
        int int43 = cell36.getValue();
        boolean boolean44 = cell19.equals((java.lang.Object) int43);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) (byte) 1, (int) (short) -1, cell19);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(board24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(board27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertNotNull(board34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
    }

    @Test
    public void test0399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0399");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean7 = board5.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board5.getEmptyPositions();
        int int9 = board5.getSize();
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean11 = game10.isLosing();
        boolean boolean12 = board4.equals((java.lang.Object) boolean11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell16 = board4.getCell(4, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (4, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 4 + "'", int9 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0400");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(35);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        boolean boolean4 = game2.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = board1.equals((java.lang.Object) board5);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = board5.getCell((int) (short) -1, 300);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 300) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0401");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board5 = game4.getBoard();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game4.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test0402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0402");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
    }

    @Test
    public void test0403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0403");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean6 = cell1.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        boolean boolean9 = cell1.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        boolean boolean16 = cell10.canMergeWith(cell14);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        boolean boolean20 = cell18.isEmpty();
        java.lang.String str21 = cell18.toString();
        int int22 = cell18.getValue();
        boolean boolean23 = cell14.canMergeWith(cell18);
        boolean boolean24 = cell18.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell25 = cell7.mergeWith(cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test0404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0404");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult4 = board1.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0405");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game0.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0406");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        int int4 = board2.getSize();
        int int5 = board2.getSize();
        java.lang.Class<?> wildcardClass6 = board2.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0407");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        int int7 = game5.getScore();
        boolean boolean8 = cell0.equals((java.lang.Object) game5);
        java.lang.String str9 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
    }

    @Test
    public void test0408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0408");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        java.lang.String str7 = cell5.toString();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell8.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean17 = cell15.canMergeWith(cell16);
        boolean boolean18 = cell16.isEmpty();
        boolean boolean19 = cell16.isEmpty();
        boolean boolean21 = cell16.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        boolean boolean24 = cell16.canMergeWith(cell22);
        boolean boolean25 = cell12.canMergeWith(cell16);
        boolean boolean26 = cell12.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean29 = cell27.canMergeWith(cell28);
        boolean boolean30 = cell28.isEmpty();
        boolean boolean31 = cell12.canMergeWith(cell28);
        boolean boolean32 = cell12.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell33 = cell5.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test0409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0409");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game();
        int int8 = game7.getScore();
        boolean boolean9 = game7.hasEmptyCells();
        boolean boolean10 = game7.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game7.getBoard();
        boolean boolean12 = board4.equals((java.lang.Object) board11);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner13 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
// flaky "9) test0409(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test0410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0410");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean8 = game7.isFull();
        boolean boolean9 = game7.isLosing();
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = game7.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0411");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean12 = board10.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet13 = board10.getEmptyPositions();
        int int14 = board10.getSize();
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game(board10);
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board10);
        boolean boolean17 = board8.equals((java.lang.Object) board10);
        ar.edu.unrc.game2048.model.Board board20 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board21 = new ar.edu.unrc.game2048.model.Board(board20);
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean26 = cell24.canMergeWith(cell25);
        boolean boolean27 = cell25.isEmpty();
        boolean boolean28 = cell25.isEmpty();
        boolean boolean30 = cell25.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str32 = cell31.toString();
        boolean boolean33 = cell25.canMergeWith(cell31);
        board21.setCell((int) (byte) 1, 0, cell31);
        // The following exception was thrown during execution in test generation
        try {
            board10.setCell((int) 'a', 52, cell31);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (97, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
    }

    @Test
    public void test0412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0412");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell11.isEmpty();
        java.lang.String str14 = cell11.toString();
        int int15 = cell11.getValue();
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board16);
        java.lang.String str18 = board16.toString();
        boolean boolean19 = cell11.equals((java.lang.Object) str18);
        boolean boolean20 = board4.equals((java.lang.Object) boolean19);
        java.lang.String str21 = board4.toString();
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board26 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board27 = new ar.edu.unrc.game2048.model.Board(board26);
        boolean boolean28 = cell25.equals((java.lang.Object) board26);
        boolean boolean29 = cell24.canMergeWith(cell25);
        java.lang.String str30 = cell25.toString();
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean33 = cell31.canMergeWith(cell32);
        boolean boolean34 = cell32.isEmpty();
        boolean boolean35 = cell32.isEmpty();
        boolean boolean37 = cell32.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell38 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str39 = cell38.toString();
        boolean boolean40 = cell32.canMergeWith(cell38);
        int int41 = cell32.getValue();
        boolean boolean42 = cell25.canMergeWith(cell32);
        ar.edu.unrc.game2048.model.Cell cell43 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell44 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean45 = cell43.canMergeWith(cell44);
        boolean boolean46 = cell44.isEmpty();
        boolean boolean47 = cell44.isEmpty();
        boolean boolean49 = cell44.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell50 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str51 = cell50.toString();
        boolean boolean52 = cell44.canMergeWith(cell50);
        ar.edu.unrc.game2048.model.Cell cell53 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell54 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean55 = cell53.canMergeWith(cell54);
        boolean boolean56 = cell54.isEmpty();
        int int57 = cell54.getValue();
        boolean boolean58 = cell44.canMergeWith(cell54);
        boolean boolean59 = cell32.canMergeWith(cell44);
        ar.edu.unrc.game2048.model.Cell cell60 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board61 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board62 = new ar.edu.unrc.game2048.model.Board(board61);
        boolean boolean63 = cell60.equals((java.lang.Object) board61);
        boolean boolean64 = cell44.canMergeWith(cell60);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell(0, (int) (short) 10, cell60);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str18, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
// flaky "10) test0412(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str21 + "' != '" + "+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n" + "'", str21, "+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 0 + "'", int41 == 0);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertNotNull(cell44);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + true + "'", boolean47 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 0 + "'", int57 == 0);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
    }

    @Test
    public void test0413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0413");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isLosing();
        boolean boolean5 = game0.isWinning();
        ar.edu.unrc.game2048.view.GameView gameView6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController7 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0414");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isLosing();
        int int7 = game3.getScore();
        ar.edu.unrc.game2048.model.Board board8 = game3.getBoard();
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = game3.move(direction9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(board8);
    }

    @Test
    public void test0415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0415");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean7 = game6.hasEmptyCells();
        boolean boolean8 = game6.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0416");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean3 = cell0.equals((java.lang.Object) board1);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell6.equals((java.lang.Object) board7);
        boolean boolean10 = cell5.canMergeWith(cell6);
        java.lang.String str11 = cell6.toString();
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean14 = cell12.canMergeWith(cell13);
        boolean boolean15 = cell13.isEmpty();
        boolean boolean16 = cell13.isEmpty();
        boolean boolean18 = cell13.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        boolean boolean21 = cell13.canMergeWith(cell19);
        int int22 = cell13.getValue();
        boolean boolean23 = cell6.canMergeWith(cell13);
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean26 = cell24.canMergeWith(cell25);
        boolean boolean27 = cell25.isEmpty();
        boolean boolean28 = cell25.isEmpty();
        boolean boolean30 = cell25.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str32 = cell31.toString();
        boolean boolean33 = cell25.canMergeWith(cell31);
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean36 = cell34.canMergeWith(cell35);
        boolean boolean37 = cell35.isEmpty();
        int int38 = cell35.getValue();
        boolean boolean39 = cell25.canMergeWith(cell35);
        boolean boolean40 = cell13.canMergeWith(cell25);
        ar.edu.unrc.game2048.model.Cell cell41 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board42 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board43 = new ar.edu.unrc.game2048.model.Board(board42);
        boolean boolean44 = cell41.equals((java.lang.Object) board42);
        boolean boolean45 = cell25.canMergeWith(cell41);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell46 = cell0.mergeWith(cell25);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
    }

    @Test
    public void test0417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0417");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game0.getBoard();
        int int6 = board5.getSize();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        boolean boolean12 = cell10.isEmpty();
        boolean boolean13 = cell10.isEmpty();
        boolean boolean15 = cell10.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        boolean boolean18 = cell10.canMergeWith(cell16);
        java.lang.String str19 = cell10.toString();
        int int20 = cell10.getValue();
        int int21 = cell10.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board5.setCell(10, (int) 'a', cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 97) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test0418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0418");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        boolean boolean8 = cell5.isEmpty();
        boolean boolean10 = cell5.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        boolean boolean13 = cell5.canMergeWith(cell11);
        board1.setCell((int) (byte) 1, 0, cell11);
        java.lang.Object obj15 = null;
        boolean boolean16 = cell11.equals(obj15);
        boolean boolean17 = cell11.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        boolean boolean21 = cell18.equals((java.lang.Object) (-1.0f));
        boolean boolean22 = cell18.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean24 = cell18.canMergeWith(cell23);
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean27 = cell25.canMergeWith(cell26);
        boolean boolean28 = cell26.isEmpty();
        boolean boolean29 = cell26.isEmpty();
        boolean boolean31 = cell26.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        boolean boolean34 = cell26.canMergeWith(cell32);
        boolean boolean35 = cell18.canMergeWith(cell32);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell36 = cell11.mergeWith(cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
    }

    @Test
    public void test0419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0419");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = board0.getCell((int) (short) 10, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0420");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        boolean boolean3 = board1.equals((java.lang.Object) 100L);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board4.getEmptyPositions();
        boolean boolean7 = board1.equals((java.lang.Object) board4);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test0421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0421");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isFull();
        ar.edu.unrc.game2048.model.Board board7 = game3.getBoard();
        boolean boolean8 = game3.isFull();
        boolean boolean9 = game3.isLosing();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0422");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test0423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0423");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.hasEmptyCells();
        int int4 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        java.lang.Class<?> wildcardClass6 = board5.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0424");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test0425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0425");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean15 = board9.equals((java.lang.Object) board11);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board9.getEmptyPositions();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell19 = board9.getCell(300, 300);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (300, 300) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(positionSet16);
    }

    @Test
    public void test0426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0426");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board6.getEmptyPositions();
        java.lang.String str8 = board6.toString();
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult10 = board6.move(direction9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(positionSet7);
// flaky "11) test0426(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str8 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|    2|     |     |\n+-----+-----+-----+-----+\n" + "'", str8, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|    2|     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0427");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test0428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0428");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Score score4 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board1, score4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test0429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0429");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isLosing();
        boolean boolean8 = game5.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0430");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        java.lang.String str7 = board4.toString();
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board4.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
// flaky "12) test0430(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str7 + "' != '" + "+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n" + "'", str7, "+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0431");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        boolean boolean10 = cell8.isEmpty();
        boolean boolean11 = cell8.isEmpty();
        boolean boolean13 = cell8.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        boolean boolean16 = cell8.canMergeWith(cell14);
        boolean boolean17 = cell0.canMergeWith(cell14);
        java.lang.Class<?> wildcardClass18 = cell14.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(wildcardClass18);
    }

    @Test
    public void test0432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0432");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean4 = board2.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board2.getEmptyPositions();
        int int6 = board2.getSize();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean10 = game9.isFull();
        boolean boolean11 = board1.equals((java.lang.Object) boolean10);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell14.isEmpty();
        java.lang.String str16 = cell14.toString();
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        boolean boolean20 = cell18.isEmpty();
        boolean boolean21 = cell18.isEmpty();
        boolean boolean23 = cell18.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        boolean boolean26 = cell18.canMergeWith(cell24);
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean28 = cell27.isEmpty();
        boolean boolean29 = cell24.canMergeWith(cell27);
        java.lang.String str30 = cell24.toString();
        boolean boolean31 = cell14.canMergeWith(cell24);
        boolean boolean32 = cell24.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) (short) 1, 52, cell24);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 52) is outside the 1x1 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test0433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0433");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board0.getEmptyPositions();
        int int8 = board0.getSize();
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult10 = board0.move(direction9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test0434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0434");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isFull();
        ar.edu.unrc.game2048.model.Board board8 = game5.getBoard();
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = game5.move(direction9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
    }

    @Test
    public void test0435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0435");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isWinning();
        boolean boolean7 = game0.isLosing();
        int int8 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board9 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = game0.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell13 = board10.getCell(0, 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 2048) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(board10);
    }

    @Test
    public void test0436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0436");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board8);
        int int11 = board8.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet12 = board8.getEmptyPositions();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertNotNull(positionSet12);
    }

    @Test
    public void test0437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0437");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        int int7 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean9 = game8.isLosing();
        boolean boolean10 = game8.isFull();
        boolean boolean11 = game8.isFull();
        boolean boolean12 = game8.isWinning();
        boolean boolean13 = board1.equals((java.lang.Object) game8);
        ar.edu.unrc.game2048.view.GameView gameView14 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController15 = new ar.edu.unrc.game2048.controller.GameController(game8, gameView14);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test0438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0438");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0439");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        boolean boolean5 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        java.lang.Class<?> wildcardClass7 = game3.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0440");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isFull();
        boolean boolean7 = game0.isFull();
        boolean boolean8 = game0.isLosing();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0441");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        boolean boolean4 = game2.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell8 = board5.getCell(10, (int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test0442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0442");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean15 = board9.equals((java.lang.Object) board11);
        ar.edu.unrc.game2048.model.Game game16 = new ar.edu.unrc.game2048.model.Game(board11);
        ar.edu.unrc.game2048.model.Score score17 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner18 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game19 = new ar.edu.unrc.game2048.model.Game(board11, score17, tileSpawner18);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0443");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board3, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test0444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0444");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        java.lang.Class<?> wildcardClass3 = board1.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test0445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0445");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board6.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(positionSet7);
    }

    @Test
    public void test0446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0446");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board8 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board8);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board8, tileSpawner10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
    }

    @Test
    public void test0447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0447");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        int int7 = game0.getScore();
        boolean boolean8 = game0.isFull();
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = game0.move(direction9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0448");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isFull();
        int int6 = game0.getScore();
        boolean boolean7 = game0.isWinning();
        boolean boolean8 = game0.isLosing();
        boolean boolean9 = game0.isWinning();
        ar.edu.unrc.game2048.view.GameView gameView10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController11 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0449");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Direction direction11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult12 = board10.move(direction11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0450");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        java.lang.String str6 = board4.toString();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
// flaky "13) test0450(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    4|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    4|\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test0451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0451");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        java.lang.String str4 = cell1.toString();
        java.lang.String str5 = cell1.toString();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board8);
        ar.edu.unrc.game2048.model.Cell cell12 = board8.getCell((int) 'a', 0);
        int int13 = cell12.getValue();
        boolean boolean14 = cell1.canMergeWith(cell12);
        java.lang.Class<?> wildcardClass15 = cell1.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test0452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0452");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell4);
        java.lang.String str7 = cell4.toString();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board(board10);
        boolean boolean12 = cell9.equals((java.lang.Object) board10);
        boolean boolean13 = cell8.canMergeWith(cell9);
        java.lang.String str14 = cell9.toString();
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean17 = cell15.canMergeWith(cell16);
        boolean boolean18 = cell16.isEmpty();
        boolean boolean19 = cell16.isEmpty();
        boolean boolean21 = cell16.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        boolean boolean24 = cell16.canMergeWith(cell22);
        int int25 = cell16.getValue();
        boolean boolean26 = cell9.canMergeWith(cell16);
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean29 = cell27.canMergeWith(cell28);
        int int30 = cell27.getValue();
        boolean boolean31 = cell16.canMergeWith(cell27);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell32 = cell4.mergeWith(cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
    }

    @Test
    public void test0453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0453");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board5.getSize();
        int int7 = board5.getSize();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Score score10 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board5, score10, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test0454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0454");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(300);
    }

    @Test
    public void test0455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0455");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isWinning();
        boolean boolean5 = game3.isLosing();
        boolean boolean6 = game3.isLosing();
        java.lang.Class<?> wildcardClass7 = game3.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test0456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0456");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet9 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertNotNull(positionSet9);
    }

    @Test
    public void test0457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0457");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean5 = game4.hasEmptyCells();
        boolean boolean6 = game4.isWinning();
        boolean boolean7 = game4.hasEmptyCells();
        boolean boolean8 = game4.hasEmptyCells();
        ar.edu.unrc.game2048.view.GameView gameView9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController10 = new ar.edu.unrc.game2048.controller.GameController(game4, gameView9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test0458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0458");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController11 = new ar.edu.unrc.game2048.controller.GameController(game8, gameView10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
    }

    @Test
    public void test0459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0459");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        boolean boolean13 = cell10.equals((java.lang.Object) (-1.0f));
        boolean boolean14 = cell10.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell10.canMergeWith(cell15);
        int int17 = cell10.getValue();
        int int18 = cell10.getValue();
        boolean boolean19 = cell10.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) (short) 0, (int) (short) 10, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test0460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0460");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board7 = game0.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController9 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
    }

    @Test
    public void test0461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0461");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board5.getSize();
        int int7 = board5.getSize();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test0462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0462");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        java.lang.String str2 = cell0.toString();
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell4.isEmpty();
        boolean boolean7 = cell4.isEmpty();
        boolean boolean9 = cell4.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        boolean boolean12 = cell4.canMergeWith(cell10);
        java.lang.String str13 = cell4.toString();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell14.canMergeWith(cell15);
        boolean boolean17 = cell15.isEmpty();
        java.lang.String str18 = cell15.toString();
        boolean boolean19 = cell4.canMergeWith(cell15);
        java.lang.String str20 = cell4.toString();
        java.lang.String str21 = cell4.toString();
        boolean boolean22 = cell0.canMergeWith(cell4);
        int int23 = cell4.getValue();
        ar.edu.unrc.game2048.model.Board board24 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board25 = new ar.edu.unrc.game2048.model.Board(board24);
        ar.edu.unrc.game2048.model.Game game26 = new ar.edu.unrc.game2048.model.Game(board25);
        ar.edu.unrc.game2048.model.Board board27 = game26.getBoard();
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean30 = cell28.canMergeWith(cell29);
        boolean boolean31 = cell29.isEmpty();
        boolean boolean32 = cell29.isEmpty();
        boolean boolean34 = cell29.equals((java.lang.Object) (byte) 0);
        boolean boolean35 = board27.equals((java.lang.Object) cell29);
        int int36 = cell29.getValue();
        ar.edu.unrc.game2048.model.Board board38 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board39 = new ar.edu.unrc.game2048.model.Board(board38);
        ar.edu.unrc.game2048.model.Board board40 = new ar.edu.unrc.game2048.model.Board(board38);
        boolean boolean42 = board40.equals((java.lang.Object) (-1));
        ar.edu.unrc.game2048.model.Cell cell45 = board40.getCell((int) ' ', (int) ' ');
        java.lang.String str46 = cell45.toString();
        int int47 = cell45.getValue();
        boolean boolean48 = cell29.equals((java.lang.Object) cell45);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell49 = cell4.mergeWith(cell29);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertNotNull(board27);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
    }

    @Test
    public void test0463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0463");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1);
        java.lang.Class<?> wildcardClass6 = game5.getClass();
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test0464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0464");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = board4.getCell(4, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (4, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test0465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0465");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell(0, (int) ' ');
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell7.canMergeWith(cell11);
        int int14 = cell11.getValue();
        boolean boolean15 = cell6.canMergeWith(cell11);
        java.lang.String str16 = cell6.toString();
        ar.edu.unrc.game2048.model.Board board18 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board19 = new ar.edu.unrc.game2048.model.Board(board18);
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game(board19);
        boolean boolean21 = cell6.equals((java.lang.Object) board19);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner22 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game23 = new ar.edu.unrc.game2048.model.Game(board19, tileSpawner22);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test0466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0466");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board1.toString();
        int int3 = board1.getSize();
        int int4 = board1.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board1.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board1.getEmptyPositions();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = board1.getCell((int) (byte) 1, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(positionSet6);
    }

    @Test
    public void test0467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0467");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board4, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0468");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        boolean boolean9 = cell0.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board8);
        java.lang.Class<?> wildcardClass11 = board10.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test0469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0469");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isLosing();
        boolean boolean8 = game5.isFull();
        boolean boolean9 = game5.isLosing();
        ar.edu.unrc.game2048.model.Board board10 = game5.getBoard();
        boolean boolean11 = game5.hasEmptyCells();
        boolean boolean12 = game5.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test0470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0470");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isLosing();
        int int7 = game3.getScore();
        boolean boolean8 = game3.isLosing();
        ar.edu.unrc.game2048.view.GameView gameView9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController10 = new ar.edu.unrc.game2048.controller.GameController(game3, gameView9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test0471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0471");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isLosing();
        int int7 = game3.getScore();
        boolean boolean8 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board9 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = game3.getBoard();
        ar.edu.unrc.game2048.model.Score score11 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board10, score11, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(board10);
    }

    @Test
    public void test0472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0472");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        int int7 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell8.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean17 = cell15.canMergeWith(cell16);
        boolean boolean18 = cell16.isEmpty();
        java.lang.String str19 = cell16.toString();
        int int20 = cell16.getValue();
        boolean boolean21 = cell12.canMergeWith(cell16);
        boolean boolean22 = cell0.canMergeWith(cell16);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean28 = cell26.canMergeWith(cell27);
        boolean boolean29 = cell23.canMergeWith(cell27);
        java.lang.String str30 = cell27.toString();
        boolean boolean31 = cell16.canMergeWith(cell27);
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str33 = cell32.toString();
        boolean boolean35 = cell32.equals((java.lang.Object) (-1.0f));
        boolean boolean36 = cell32.isEmpty();
        boolean boolean37 = cell32.isEmpty();
        boolean boolean38 = cell16.canMergeWith(cell32);
        ar.edu.unrc.game2048.model.Cell cell39 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean41 = cell39.canMergeWith(cell40);
        boolean boolean42 = cell40.isEmpty();
        boolean boolean43 = cell40.isEmpty();
        boolean boolean45 = cell40.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell46 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str47 = cell46.toString();
        boolean boolean48 = cell40.canMergeWith(cell46);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell49 = cell16.mergeWith(cell40);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertEquals("'" + str30 + "' != '" + "." + "'", str30, ".");
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertEquals("'" + str33 + "' != '" + "." + "'", str33, ".");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
    }

    @Test
    public void test0473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0473");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board6);
        boolean boolean10 = board8.equals((java.lang.Object) (-1));
        boolean boolean11 = cell0.equals((java.lang.Object) boolean10);
        int int12 = cell0.getValue();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game();
        int int14 = game13.getScore();
        ar.edu.unrc.game2048.model.Board board15 = game13.getBoard();
        ar.edu.unrc.game2048.model.Game game16 = new ar.edu.unrc.game2048.model.Game(board15);
        int int17 = board15.getSize();
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        boolean boolean21 = cell18.equals((java.lang.Object) (-1.0f));
        boolean boolean22 = cell18.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean24 = cell18.canMergeWith(cell23);
        int int25 = cell18.getValue();
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean28 = cell26.canMergeWith(cell27);
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell30 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean31 = cell29.canMergeWith(cell30);
        boolean boolean32 = cell26.canMergeWith(cell30);
        ar.edu.unrc.game2048.model.Cell cell33 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean35 = cell33.canMergeWith(cell34);
        boolean boolean36 = cell34.isEmpty();
        java.lang.String str37 = cell34.toString();
        int int38 = cell34.getValue();
        boolean boolean39 = cell30.canMergeWith(cell34);
        boolean boolean40 = cell18.canMergeWith(cell34);
        boolean boolean41 = board15.equals((java.lang.Object) cell34);
        boolean boolean42 = cell34.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell43 = cell0.mergeWith(cell34);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 4 + "'", int17 == 4);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
    }

    @Test
    public void test0474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0474");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0475");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean5 = cell1.isEmpty();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board7);
        ar.edu.unrc.game2048.model.Cell cell12 = board7.getCell(0, (int) ' ');
        boolean boolean13 = cell1.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board15.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board15);
        boolean boolean18 = cell12.equals((java.lang.Object) board15);
        int int19 = board15.getSize();
        ar.edu.unrc.game2048.model.Direction direction20 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult21 = board15.move(direction20);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 35 + "'", int19 == 35);
    }

    @Test
    public void test0476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0476");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game0.getBoard();
        int int6 = game0.getScore();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test0477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0477");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(35);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        boolean boolean4 = game2.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = board1.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board1.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test0478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0478");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean4 = cell2.canMergeWith(cell3);
        boolean boolean5 = cell3.isEmpty();
        boolean boolean6 = cell3.isEmpty();
        boolean boolean8 = cell3.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell12.isEmpty();
        boolean boolean14 = cell9.canMergeWith(cell12);
        boolean boolean15 = cell9.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        boolean boolean19 = cell17.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        boolean boolean26 = cell20.canMergeWith(cell24);
        boolean boolean27 = cell17.canMergeWith(cell24);
        boolean boolean28 = cell9.canMergeWith(cell24);
        boolean boolean29 = board1.equals((java.lang.Object) cell24);
        ar.edu.unrc.game2048.model.Game game30 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.view.GameView gameView31 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController32 = new ar.edu.unrc.game2048.controller.GameController(game30, gameView31);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
    }

    @Test
    public void test0479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0479");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell4);
        java.lang.String str7 = cell4.toString();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game();
        int int9 = game8.getScore();
        ar.edu.unrc.game2048.model.Board board10 = game8.getBoard();
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board10);
        int int12 = board10.getSize();
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        boolean boolean16 = cell13.equals((java.lang.Object) (-1.0f));
        boolean boolean17 = cell13.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell13.canMergeWith(cell18);
        int int20 = cell13.getValue();
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean23 = cell21.canMergeWith(cell22);
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean26 = cell24.canMergeWith(cell25);
        boolean boolean27 = cell21.canMergeWith(cell25);
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean30 = cell28.canMergeWith(cell29);
        boolean boolean31 = cell29.isEmpty();
        java.lang.String str32 = cell29.toString();
        int int33 = cell29.getValue();
        boolean boolean34 = cell25.canMergeWith(cell29);
        boolean boolean35 = cell13.canMergeWith(cell29);
        boolean boolean36 = board10.equals((java.lang.Object) cell29);
        boolean boolean37 = cell29.isEmpty();
        boolean boolean38 = cell4.canMergeWith(cell29);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 4 + "'", int12 == 4);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertEquals("'" + str32 + "' != '" + "." + "'", str32, ".");
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test0480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0480");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        int int4 = board3.getSize();
        int int5 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board3);
        int int7 = board3.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = board3.getCell((int) (byte) 100, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 35) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test0481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0481");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        int int7 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean10 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell8.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean17 = cell15.canMergeWith(cell16);
        boolean boolean18 = cell16.isEmpty();
        java.lang.String str19 = cell16.toString();
        int int20 = cell16.getValue();
        boolean boolean21 = cell12.canMergeWith(cell16);
        boolean boolean22 = cell0.canMergeWith(cell16);
        ar.edu.unrc.game2048.model.Cell cell23 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean24 = cell0.canMergeWith(cell23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test0482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0482");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game0.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test0483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0483");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.isLosing();
        ar.edu.unrc.game2048.view.GameView gameView4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController5 = new ar.edu.unrc.game2048.controller.GameController(game2, gameView4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0484");
        ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) ' ');
    }

    @Test
    public void test0485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0485");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board6 = game0.getBoard();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean12 = cell9.equals((java.lang.Object) (-1.0f));
        boolean boolean13 = cell9.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell9.canMergeWith(cell14);
        int int16 = cell9.getValue();
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        boolean boolean23 = cell17.canMergeWith(cell21);
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean26 = cell24.canMergeWith(cell25);
        boolean boolean27 = cell25.isEmpty();
        java.lang.String str28 = cell25.toString();
        int int29 = cell25.getValue();
        boolean boolean30 = cell21.canMergeWith(cell25);
        boolean boolean31 = cell9.canMergeWith(cell25);
        boolean boolean32 = cell25.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board6.setCell((int) '4', (int) (short) -1, cell25);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 0 + "'", int29 == 0);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
    }

    @Test
    public void test0486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0486");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        int int6 = game3.getScore();
        boolean boolean7 = game3.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = game3.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test0487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0487");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 100);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board((int) (byte) 10);
        boolean boolean4 = board1.equals((java.lang.Object) board3);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.view.GameView gameView7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController8 = new ar.edu.unrc.game2048.controller.GameController(game6, gameView7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test0488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0488");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean4 = cell2.canMergeWith(cell3);
        boolean boolean5 = cell3.isEmpty();
        boolean boolean6 = cell3.isEmpty();
        boolean boolean8 = cell3.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean11 = cell3.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell12.isEmpty();
        boolean boolean14 = cell9.canMergeWith(cell12);
        boolean boolean15 = cell9.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        boolean boolean19 = cell17.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        boolean boolean26 = cell20.canMergeWith(cell24);
        boolean boolean27 = cell17.canMergeWith(cell24);
        boolean boolean28 = cell9.canMergeWith(cell24);
        boolean boolean29 = board1.equals((java.lang.Object) cell24);
        ar.edu.unrc.game2048.model.Board board31 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board32 = new ar.edu.unrc.game2048.model.Board(board31);
        ar.edu.unrc.game2048.model.Game game33 = new ar.edu.unrc.game2048.model.Game(board32);
        ar.edu.unrc.game2048.model.Cell cell36 = board32.getCell((int) 'a', 0);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell37 = cell24.mergeWith(cell36);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(cell36);
    }

    @Test
    public void test0489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0489");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        java.lang.Object obj5 = null;
        boolean boolean6 = board3.equals(obj5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board3.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test0490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0490");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        boolean boolean4 = game0.isFull();
        boolean boolean5 = game0.isWinning();
        ar.edu.unrc.game2048.view.GameView gameView6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController7 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test0491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0491");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean3 = cell0.equals((java.lang.Object) board1);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = cell0.canMergeWith(cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test0492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0492");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        int int7 = board4.getSize();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board12);
        boolean boolean14 = cell11.equals((java.lang.Object) board12);
        boolean boolean15 = cell10.canMergeWith(cell11);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell(100, 100, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test0493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0493");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board6 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        int int8 = board6.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board6, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test0494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0494");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        boolean boolean3 = board1.equals((java.lang.Object) 100L);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) (short) 0, 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 2048) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test0495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0495");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isLosing();
        int int7 = game3.getScore();
        boolean boolean8 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board9 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = game3.getBoard();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean15 = cell11.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        boolean boolean19 = cell17.isEmpty();
        boolean boolean20 = cell17.isEmpty();
        boolean boolean22 = cell17.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        boolean boolean25 = cell17.canMergeWith(cell23);
        java.lang.String str26 = cell17.toString();
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean29 = cell27.canMergeWith(cell28);
        boolean boolean30 = cell28.isEmpty();
        java.lang.String str31 = cell28.toString();
        boolean boolean32 = cell17.canMergeWith(cell28);
        boolean boolean33 = cell11.canMergeWith(cell17);
        boolean boolean34 = board10.equals((java.lang.Object) cell11);
        int int35 = board10.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell38 = board10.getCell(100, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 35) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 4 + "'", int35 == 4);
    }

    @Test
    public void test0496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0496");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        int int5 = game0.getScore();
        boolean boolean6 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board7 = game0.getBoard();
        boolean boolean8 = game0.isWinning();
        boolean boolean9 = game0.isFull();
        ar.edu.unrc.game2048.view.GameView gameView10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController11 = new ar.edu.unrc.game2048.controller.GameController(game0, gameView10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test0497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0497");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Cell cell6 = board2.getCell((int) 'a', 0);
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board2.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test0498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0498");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test0499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0499");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell(0, (int) ' ');
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell7.canMergeWith(cell11);
        int int14 = cell11.getValue();
        boolean boolean15 = cell6.canMergeWith(cell11);
        java.lang.String str16 = cell6.toString();
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell17.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean21 = cell19.canMergeWith(cell20);
        boolean boolean22 = cell20.isEmpty();
        boolean boolean23 = cell20.isEmpty();
        boolean boolean24 = cell20.isEmpty();
        boolean boolean25 = cell17.canMergeWith(cell20);
        boolean boolean26 = cell6.canMergeWith(cell20);
        ar.edu.unrc.game2048.model.Board board27 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board28 = new ar.edu.unrc.game2048.model.Board(board27);
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean33 = cell31.canMergeWith(cell32);
        boolean boolean34 = cell32.isEmpty();
        boolean boolean35 = cell32.isEmpty();
        boolean boolean37 = cell32.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell38 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str39 = cell38.toString();
        boolean boolean40 = cell32.canMergeWith(cell38);
        board28.setCell((int) (byte) 1, 0, cell38);
        ar.edu.unrc.game2048.model.Game game42 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board43 = game42.getBoard();
        boolean boolean44 = game42.isLosing();
        boolean boolean45 = game42.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board46 = game42.getBoard();
        boolean boolean47 = game42.isWinning();
        boolean boolean48 = cell38.equals((java.lang.Object) boolean47);
        ar.edu.unrc.game2048.model.Cell cell49 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell50 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean51 = cell49.canMergeWith(cell50);
        boolean boolean52 = cell50.isEmpty();
        boolean boolean53 = cell50.isEmpty();
        boolean boolean55 = cell50.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell56 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str57 = cell56.toString();
        boolean boolean58 = cell50.canMergeWith(cell56);
        java.lang.String str59 = cell50.toString();
        ar.edu.unrc.game2048.model.Cell cell60 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell61 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean62 = cell60.canMergeWith(cell61);
        boolean boolean63 = cell61.isEmpty();
        java.lang.String str64 = cell61.toString();
        boolean boolean65 = cell50.canMergeWith(cell61);
        ar.edu.unrc.game2048.model.Game game66 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board67 = game66.getBoard();
        boolean boolean68 = cell50.equals((java.lang.Object) game66);
        int int69 = cell50.getValue();
        boolean boolean70 = cell38.canMergeWith(cell50);
        boolean boolean71 = cell20.canMergeWith(cell38);
        ar.edu.unrc.game2048.model.Cell cell72 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str73 = cell72.toString();
        boolean boolean75 = cell72.equals((java.lang.Object) (-1.0f));
        boolean boolean76 = cell72.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell77 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean78 = cell72.canMergeWith(cell77);
        int int79 = cell72.getValue();
        ar.edu.unrc.game2048.model.Cell cell80 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell81 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean82 = cell80.canMergeWith(cell81);
        ar.edu.unrc.game2048.model.Cell cell83 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell84 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean85 = cell83.canMergeWith(cell84);
        boolean boolean86 = cell80.canMergeWith(cell84);
        ar.edu.unrc.game2048.model.Cell cell87 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell88 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean89 = cell87.canMergeWith(cell88);
        boolean boolean90 = cell88.isEmpty();
        java.lang.String str91 = cell88.toString();
        int int92 = cell88.getValue();
        boolean boolean93 = cell84.canMergeWith(cell88);
        boolean boolean94 = cell72.canMergeWith(cell88);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell95 = cell20.mergeWith(cell72);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertEquals("'" + str39 + "' != '" + "." + "'", str39, ".");
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(board43);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertNotNull(board46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(cell56);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertEquals("'" + str64 + "' != '" + "." + "'", str64, ".");
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertNotNull(board67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + int69 + "' != '" + 0 + "'", int69 == 0);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertNotNull(cell72);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "." + "'", str73, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertNotNull(cell77);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + int79 + "' != '" + 0 + "'", int79 == 0);
        org.junit.Assert.assertNotNull(cell80);
        org.junit.Assert.assertNotNull(cell81);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertNotNull(cell83);
        org.junit.Assert.assertNotNull(cell84);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
        org.junit.Assert.assertNotNull(cell87);
        org.junit.Assert.assertNotNull(cell88);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + false + "'", boolean89 == false);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + true + "'", boolean90 == true);
        org.junit.Assert.assertEquals("'" + str91 + "' != '" + "." + "'", str91, ".");
        org.junit.Assert.assertTrue("'" + int92 + "' != '" + 0 + "'", int92 == 0);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + false + "'", boolean93 == false);
        org.junit.Assert.assertTrue("'" + boolean94 + "' != '" + false + "'", boolean94 == false);
    }

    @Test
    public void test0500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test0500");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board4);
        java.lang.String str10 = board4.toString();
        ar.edu.unrc.game2048.model.Score score11 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board4, score11, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
// flaky "14) test0500(ar.edu.unrc.game2048.randoop.generated.RegressionTest0)":         org.junit.Assert.assertEquals("'" + str10 + "' != '" + "+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str10, "+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }
}
