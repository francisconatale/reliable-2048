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
    public void test001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test001");
        int int0 = ar.edu.unrc.game2048.model.Board.DEFAULT_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 4 + "'", int0 == 4);
    }

    @Test
    public void test002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test002");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.lang.Class<?> wildcardClass2 = board1.getClass();
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test003");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test004");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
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
    public void test005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test005");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int6 = cell5.getValue();
        boolean boolean7 = cell4.canMergeWith(cell5);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell8 = cell0.mergeWith(cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test006");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test007");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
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
    public void test008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test008");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult5 = board1.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test009");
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
    public void test010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test010");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) '#', 10);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int9 = cell8.getValue();
        boolean boolean10 = cell7.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int12 = cell11.getValue();
        boolean boolean13 = cell7.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell11.canMergeWith(cell14);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell17 = cell6.mergeWith(cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test011");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult6 = board1.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test012");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) '#', 10);
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board1, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test013");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test014");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean10 = board8.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell13 = board8.getCell((int) '#', 10);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) (byte) 1, (-1), cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell13);
    }

    @Test
    public void test015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test015");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        java.lang.Class<?> wildcardClass10 = cell7.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test016");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.lang.Class<?> wildcardClass5 = game1.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test017");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell((int) (short) 10, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, -1) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test018");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test019");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell((int) 'a', (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (97, 52) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test020");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.Class<?> wildcardClass3 = board2.getClass();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test021");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board4, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test022");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet14 = board13.getEmptyPositions();
        boolean boolean15 = cell8.equals((java.lang.Object) board13);
        boolean boolean16 = cell8.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell17 = cell0.mergeWith(cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(positionSet14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test023");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell2 = cell0.mergeWith(cell1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
    }

    @Test
    public void test024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test024");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Direction direction2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean3 = game1.move(direction2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test025");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game1.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test026");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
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
    public void test027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test027");
        int int0 = ar.edu.unrc.game2048.model.Board.MAX_SIZE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 300 + "'", int0 == 300);
    }

    @Test
    public void test028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test028");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test029");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) '#', 10);
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board1.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
    }

    @Test
    public void test030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test030");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board4.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test031");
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
    public void test032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test032");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((-1));
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test033");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test034");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        java.lang.Class<?> wildcardClass8 = cell7.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test035");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Score score10 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board5, score10, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test036");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board5.getEmptyPositions();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test037");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) '#', 10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board1.getEmptyPositions();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = board1.getCell((int) (short) 100, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 1) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(positionSet7);
    }

    @Test
    public void test038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test038");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        java.lang.Class<?> wildcardClass7 = game6.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test039");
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
    public void test040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test040");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult11 = board5.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test041");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell9.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet15 = board14.getEmptyPositions();
        boolean boolean16 = cell9.equals((java.lang.Object) board14);
        boolean boolean17 = cell9.isEmpty();
        boolean boolean18 = cell0.canMergeWith(cell9);
        int int19 = cell9.getValue();
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int22 = cell21.getValue();
        boolean boolean23 = cell20.canMergeWith(cell21);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell24 = cell9.mergeWith(cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test042");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean7 = board5.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Cell cell11 = board8.getCell(1, 1);
        // The following exception was thrown during execution in test generation
        try {
            board0.setCell(4, (int) (short) 100, cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (4, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell11);
    }

    @Test
    public void test043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test043");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean13 = board11.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Cell cell17 = board14.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int20 = cell19.getValue();
        boolean boolean21 = cell18.canMergeWith(cell19);
        boolean boolean22 = cell17.canMergeWith(cell18);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell23 = cell7.mergeWith(cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test044");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Score score4 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board3, score4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test045");
        int int0 = ar.edu.unrc.game2048.model.Game.WINNING_VALUE;
        org.junit.Assert.assertTrue("'" + int0 + "' != '" + 2048 + "'", int0 == 2048);
    }

    @Test
    public void test046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test046");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.lang.Class<?> wildcardClass6 = board5.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test047");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test048");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) '#', 10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        java.lang.String str12 = cell10.toString();
        int int13 = cell10.getValue();
        boolean boolean15 = cell10.equals((java.lang.Object) (-1.0d));
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell(0, 52, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 52) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test049");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board1.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test050");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        java.lang.String str8 = cell6.toString();
        int int9 = cell6.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell(100, 100, cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 100) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test051");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean10 = game9.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = game9.move(direction11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test052");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.lang.String str6 = board5.toString();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test053");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board5.setCell((int) (byte) 100, 2048, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 2048) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test054");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board2.getCell(100, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 35) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test055");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        boolean boolean4 = game1.isLosing();
        java.lang.Class<?> wildcardClass5 = game1.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test056");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        board5.setCell((int) (short) 0, (int) (short) 1, cell12);
        ar.edu.unrc.game2048.model.Score score15 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner16 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board5, score15, tileSpawner16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
    }

    @Test
    public void test057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test057");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board1.getEmptyPositions();
        java.lang.Class<?> wildcardClass6 = positionSet5.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test058");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game1.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test059");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        java.lang.Class<?> wildcardClass7 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test060");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board2.getSize();
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int9 = cell8.getValue();
        boolean boolean10 = cell7.canMergeWith(cell8);
        int int11 = cell8.getValue();
        boolean boolean12 = cell8.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) 'a', 0, cell8);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (97, 0) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test061");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test062");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        int int9 = cell6.getValue();
        boolean boolean10 = cell6.isEmpty();
        int int11 = cell6.getValue();
        boolean boolean12 = cell6.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) (short) -1, (int) '#', cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 35) is outside the 1x1 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test063");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean14 = board12.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board(board12);
        ar.edu.unrc.game2048.model.Cell cell18 = board15.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int21 = cell20.getValue();
        boolean boolean22 = cell19.canMergeWith(cell20);
        boolean boolean23 = cell18.canMergeWith(cell19);
        boolean boolean24 = cell7.canMergeWith(cell19);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test064");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) 'a');
        java.lang.Class<?> wildcardClass2 = board1.getClass();
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test065");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int4 = cell3.getValue();
        boolean boolean5 = cell2.canMergeWith(cell3);
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell2.canMergeWith(cell6);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell6.canMergeWith(cell9);
        boolean boolean12 = cell9.isEmpty();
        int int13 = cell9.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell14 = cell0.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test066");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test067");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board5.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test068");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test069");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board9, tileSpawner10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test070");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = game1.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
    }

    @Test
    public void test071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test071");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) 'a');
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
    public void test072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test072");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        ar.edu.unrc.game2048.model.Cell cell3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = cell0.mergeWith(cell3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
    }

    @Test
    public void test073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test073");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (short) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test074");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell11 = board8.getCell((int) (byte) 100, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 0) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test075");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board4.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test076");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult11 = board5.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test077");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game1.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test078");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        boolean boolean6 = game1.isLosing();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game1.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test079");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean9 = board7.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board7);
        ar.edu.unrc.game2048.model.Cell cell13 = board10.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int16 = cell15.getValue();
        boolean boolean17 = cell14.canMergeWith(cell15);
        boolean boolean18 = cell13.canMergeWith(cell14);
        boolean boolean19 = cell14.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell20 = cell1.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test080");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        ar.edu.unrc.game2048.model.Score score3 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board2, score3, tileSpawner4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
    }

    @Test
    public void test081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test081");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test082");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isLosing();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game1.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test083");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        boolean boolean3 = game1.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test084");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        java.lang.String str11 = cell9.toString();
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean15 = board13.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell18 = board13.getCell((int) '#', 10);
        boolean boolean19 = cell9.equals((java.lang.Object) '#');
        java.lang.String str20 = cell9.toString();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) 'a', 1, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (97, 1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test085");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        java.lang.Class<?> wildcardClass4 = game1.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test086");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        java.lang.String str6 = board4.toString();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test087");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test088");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        int int3 = cell0.getValue();
        boolean boolean5 = cell0.equals((java.lang.Object) (-1.0d));
        boolean boolean6 = cell0.isEmpty();
        java.lang.Class<?> wildcardClass7 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test089");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean10 = game9.isWinning();
        ar.edu.unrc.game2048.model.Direction direction11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = game9.move(direction11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test090");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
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
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test091");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell5.canMergeWith(cell9);
        boolean boolean12 = cell5.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell13 = cell0.mergeWith(cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test092");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test093");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        boolean boolean4 = board1.equals((java.lang.Object) (-1L));
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board1.getCell((-1), (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 10) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test094");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score3 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1, score3, tileSpawner4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test095");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell4.isEmpty();
        java.lang.Class<?> wildcardClass11 = cell4.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(wildcardClass11);
    }

    @Test
    public void test096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test096");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        boolean boolean9 = cell5.isEmpty();
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean13 = board11.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Cell cell17 = board14.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int20 = cell19.getValue();
        boolean boolean21 = cell18.canMergeWith(cell19);
        boolean boolean22 = cell17.canMergeWith(cell18);
        boolean boolean23 = cell5.canMergeWith(cell18);
        boolean boolean24 = cell0.canMergeWith(cell5);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test097");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game1.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test098");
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
    public void test099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test099");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell0.canMergeWith(cell9);
        java.lang.Class<?> wildcardClass12 = cell9.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test100");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.hasEmptyCells();
        boolean boolean4 = game1.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test101");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.lang.Class<?> wildcardClass6 = board5.getClass();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test102");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) (short) 1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 100) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test103");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.hasEmptyCells();
        boolean boolean5 = game1.isWinning();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test104");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean8 = board6.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Cell cell12 = board9.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell13.canMergeWith(cell14);
        boolean boolean17 = cell12.canMergeWith(cell13);
        boolean boolean18 = cell0.canMergeWith(cell13);
        boolean boolean19 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test105");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test106");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        boolean boolean7 = cell0.isEmpty();
        boolean boolean8 = cell0.isEmpty();
        java.lang.Class<?> wildcardClass9 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test107");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test108");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game1.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
    }

    @Test
    public void test109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test109");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.lang.Class<?> wildcardClass5 = board4.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test110");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test111");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell6.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell6.canMergeWith(cell10);
        boolean boolean14 = cell10.equals((java.lang.Object) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell((int) (byte) 0, (int) (short) -1, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, -1) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test112");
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
    public void test113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test113");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game1.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test114");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell0.canMergeWith(cell9);
        java.lang.Class<?> wildcardClass12 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test115");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        boolean boolean6 = game1.isFull();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test116");
        ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(4);
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int4 = cell3.getValue();
        boolean boolean5 = cell2.canMergeWith(cell3);
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell2.canMergeWith(cell6);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = cell1.mergeWith(cell2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: 4 and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test117");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Score score4 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board2, score4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test118");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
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
    public void test119() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test119");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Cell cell13 = new ar.edu.unrc.game2048.model.Cell((int) ' ');
        // The following exception was thrown during execution in test generation
        try {
            board5.setCell(2048, (int) 'a', cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (2048, 97) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test120() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test120");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean4 = board2.equals((java.lang.Object) (-1.0f));
        int int5 = board2.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test121() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test121");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        java.lang.String str12 = cell10.toString();
        int int13 = cell10.getValue();
        boolean boolean14 = cell10.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell15 = cell4.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test122() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test122");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game1.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test123() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test123");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = board2.getSize();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult5 = board2.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test124() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test124");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell12 = board5.getCell((int) (byte) 10, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 100) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test125() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test125");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean4 = board2.equals((java.lang.Object) (-1.0f));
        int int5 = board2.getSize();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell8.canMergeWith(cell9);
        int int12 = cell9.getValue();
        boolean boolean13 = cell9.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell(1, (int) '4', cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 52) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test126() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test126");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner2 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board0, tileSpawner2);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test127() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test127");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean12 = board10.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board10);
        ar.edu.unrc.game2048.model.Cell cell16 = board13.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int19 = cell18.getValue();
        boolean boolean20 = cell17.canMergeWith(cell18);
        boolean boolean21 = cell16.canMergeWith(cell17);
        boolean boolean22 = cell17.isEmpty();
        boolean boolean23 = cell5.equals((java.lang.Object) boolean22);
        boolean boolean24 = cell0.canMergeWith(cell5);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test128() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test128");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell6.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet12 = board11.getEmptyPositions();
        boolean boolean13 = cell6.equals((java.lang.Object) board11);
        boolean boolean14 = cell6.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int17 = cell16.getValue();
        boolean boolean18 = cell15.canMergeWith(cell16);
        boolean boolean19 = cell6.canMergeWith(cell15);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell20 = cell1.mergeWith(cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test129() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test129");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (byte) 1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test130() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test130");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board4.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test131() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test131");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        boolean boolean4 = game1.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test132() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test132");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board4, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test133() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test133");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        int int3 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int6 = cell5.getValue();
        boolean boolean7 = cell4.canMergeWith(cell5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet10 = board9.getEmptyPositions();
        boolean boolean11 = cell4.equals((java.lang.Object) board9);
        boolean boolean12 = cell4.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell13.canMergeWith(cell14);
        ar.edu.unrc.game2048.model.Board board18 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet19 = board18.getEmptyPositions();
        boolean boolean20 = cell13.equals((java.lang.Object) board18);
        boolean boolean21 = cell13.isEmpty();
        boolean boolean22 = cell4.canMergeWith(cell13);
        int int23 = cell13.getValue();
        boolean boolean24 = cell0.canMergeWith(cell13);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test134() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test134");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(0, 4);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int12 = cell11.getValue();
        boolean boolean13 = cell10.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell10.canMergeWith(cell14);
        board4.setCell((int) '#', (int) (byte) 1, cell14);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test135() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test135");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell9.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int14 = cell13.getValue();
        boolean boolean15 = cell9.canMergeWith(cell13);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell(52, (int) (short) 0, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test136() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test136");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        boolean boolean4 = game1.isLosing();
        boolean boolean5 = game1.isFull();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game1.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test137() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test137");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Score score3 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board2, score3, tileSpawner4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test138() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test138");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test139() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test139");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test140() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test140");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board4.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test141() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test141");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean4 = board2.equals((java.lang.Object) (-1.0f));
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test142() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test142");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell9.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet15 = board14.getEmptyPositions();
        boolean boolean16 = cell9.equals((java.lang.Object) board14);
        boolean boolean17 = cell9.isEmpty();
        boolean boolean18 = cell0.canMergeWith(cell9);
        int int19 = cell9.getValue();
        boolean boolean20 = cell9.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test143() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test143");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) 'a');
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        java.lang.String str6 = cell4.toString();
        int int7 = cell4.getValue();
        boolean boolean9 = cell4.equals((java.lang.Object) (-1.0d));
        boolean boolean10 = cell4.isEmpty();
        java.lang.String str11 = cell4.toString();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((-1), (int) (short) 10, cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 10) is outside the 97x97 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
    }

    @Test
    public void test144() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test144");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board5.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test145() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test145");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult5 = board3.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test146() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test146");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 0");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test147() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test147");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) 'a');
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
    public void test148() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test148");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test149() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test149");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        boolean boolean6 = game1.isWinning();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test150() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test150");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell0.canMergeWith(cell9);
        boolean boolean12 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int14 = cell13.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell15 = cell0.mergeWith(cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test151() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test151");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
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
    public void test152() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test152");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean9 = game8.isFull();
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = game8.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test153() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test153");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        java.lang.Class<?> wildcardClass10 = board9.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test154() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test154");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) 'a');
        ar.edu.unrc.game2048.model.Cell cell5 = new ar.edu.unrc.game2048.model.Cell(2048);
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) '#', 2048, cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (35, 2048) is outside the 97x97 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test155() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test155");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        boolean boolean5 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game1.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test156() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test156");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int6 = cell5.getValue();
        boolean boolean7 = cell4.canMergeWith(cell5);
        int int8 = cell5.getValue();
        boolean boolean9 = cell5.isEmpty();
        int int10 = cell5.getValue();
        java.lang.String str11 = cell5.toString();
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean15 = board13.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell18 = board13.getCell((int) '#', 10);
        boolean boolean19 = cell5.canMergeWith(cell18);
        java.lang.String str20 = cell5.toString();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) ' ', (int) (short) 0, cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (32, 0) is outside the 1x1 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test157() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test157");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.isLosing();
        boolean boolean8 = cell0.equals((java.lang.Object) game6);
        boolean boolean9 = game6.isLosing();
        int int10 = game6.getScore();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test158() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test158");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        int int11 = cell7.getValue();
        boolean boolean12 = cell7.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test159() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test159");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(4);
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
    public void test160() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test160");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        java.lang.Class<?> wildcardClass3 = board1.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test161() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test161");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell8 = board5.getCell((int) 'a', (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (97, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test162() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test162");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game3.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
    }

    @Test
    public void test163() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test163");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult6 = board3.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test164() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test164");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int6 = board5.getSize();
        boolean boolean8 = board5.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board9);
        ar.edu.unrc.game2048.model.Cell cell13 = board9.getCell((int) 'a', (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) (short) 100, 10, cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 100 + "'", int6 == 100);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell13);
    }

    @Test
    public void test165() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test165");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell((int) (short) 1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 35) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test166() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test166");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = game8.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
    }

    @Test
    public void test167() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test167");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board2);
        java.lang.String str5 = board4.toString();
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board4, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str5, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test168() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test168");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell3.canMergeWith(cell4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = cell0.mergeWith(cell4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test169() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test169");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell8 = board5.getCell((int) (short) 10, 1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test170() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test170");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        boolean boolean8 = game7.isFull();
        ar.edu.unrc.game2048.model.Board board9 = game7.getBoard();
        boolean boolean10 = game7.isFull();
        boolean boolean11 = board5.equals((java.lang.Object) boolean10);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test171() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test171");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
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
    public void test172() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test172");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        int int4 = game1.getScore();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game1.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test173() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test173");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board4.getSize();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board4.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test174() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test174");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        java.lang.Class<?> wildcardClass6 = board5.getClass();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test175() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test175");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board1.getCell(0, 300);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 300) is outside the 100x100 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test176() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test176");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board1, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test177() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test177");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.hasEmptyCells();
        boolean boolean5 = game3.isFull();
        int int6 = game3.getScore();
        boolean boolean7 = board1.equals((java.lang.Object) int6);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test178() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test178");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test179() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test179");
        ar.edu.unrc.game2048.model.Board board0 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test180() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test180");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game1.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test181() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test181");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        int int7 = board6.getSize();
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean13 = board11.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Cell cell17 = board14.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int20 = cell19.getValue();
        boolean boolean21 = cell18.canMergeWith(cell19);
        boolean boolean22 = cell17.canMergeWith(cell18);
        // The following exception was thrown during execution in test generation
        try {
            board6.setCell((-1), 100, cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 100) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test182() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test182");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        java.lang.Class<?> wildcardClass4 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test183() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test183");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.hasEmptyCells();
        int int7 = game5.getScore();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test184() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test184");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell9.canMergeWith(cell10);
        boolean boolean13 = cell0.canMergeWith(cell9);
        boolean boolean14 = cell9.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test185() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test185");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board10.getEmptyPositions();
        boolean boolean12 = cell5.equals((java.lang.Object) board10);
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board10);
        boolean boolean14 = board4.equals((java.lang.Object) game13);
        ar.edu.unrc.game2048.model.Direction direction15 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult16 = board4.move(direction15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test186() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test186");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 10);
    }

    @Test
    public void test187() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test187");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell0.canMergeWith(cell9);
        int int12 = cell9.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test188() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test188");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        boolean boolean4 = board1.equals((java.lang.Object) (-1L));
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult6 = board1.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test189() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test189");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult6 = board2.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test190() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test190");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) 'a');
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int6 = cell5.getValue();
        boolean boolean7 = cell4.canMergeWith(cell5);
        int int8 = cell5.getValue();
        boolean boolean9 = cell5.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell((int) (short) -1, (int) (short) 0, cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 0) is outside the 97x97 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
    }

    @Test
    public void test191() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test191");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        int int6 = board5.getSize();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell9.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet15 = board14.getEmptyPositions();
        boolean boolean16 = cell9.equals((java.lang.Object) board14);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str18 = cell17.toString();
        java.lang.String str19 = cell17.toString();
        boolean boolean21 = cell17.equals((java.lang.Object) (byte) 0);
        int int22 = cell17.getValue();
        boolean boolean23 = cell9.equals((java.lang.Object) int22);
        // The following exception was thrown during execution in test generation
        try {
            board5.setCell((int) ' ', 52, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (32, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test192() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test192");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        int int1 = board0.getSize();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 4 + "'", int1 == 4);
    }

    @Test
    public void test193() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test193");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test194() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test194");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) '#', 10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board1.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(positionSet7);
    }

    @Test
    public void test195() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test195");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        int int10 = board5.getSize();
        ar.edu.unrc.game2048.model.Score score11 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board5, score11, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
    }

    @Test
    public void test196() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test196");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean10 = game9.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game9.getBoard();
        java.lang.Class<?> wildcardClass12 = board11.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test197() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test197");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        boolean boolean4 = board1.equals((java.lang.Object) (-1L));
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1);
        int int6 = game5.getScore();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test198() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test198");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult5 = board2.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test199() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test199");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isLosing();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game5.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test200() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test200");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        boolean boolean6 = game1.isLosing();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game1.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test201() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test201");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.lang.String str6 = board5.toString();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell9.canMergeWith(cell10);
        int int13 = cell10.getValue();
        boolean boolean14 = cell10.isEmpty();
        int int15 = cell10.getValue();
        int int16 = cell10.getValue();
        int int17 = cell10.getValue();
        java.lang.String str18 = cell10.toString();
        // The following exception was thrown during execution in test generation
        try {
            board5.setCell((-1), (int) (short) 10, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
    }

    @Test
    public void test202() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test202");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean9 = game8.isFull();
        boolean boolean10 = game8.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game8.getBoard();
        ar.edu.unrc.game2048.model.Direction direction12 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = game8.move(direction12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
    }

    @Test
    public void test203() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test203");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell2 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean3 = cell0.canMergeWith(cell2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
    }

    @Test
    public void test204() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test204");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game6.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test205() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test205");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean8 = board6.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Cell cell12 = board9.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell13.canMergeWith(cell14);
        boolean boolean17 = cell12.canMergeWith(cell13);
        boolean boolean18 = cell0.canMergeWith(cell13);
        int int19 = cell0.getValue();
        ar.edu.unrc.game2048.model.Board board21 = new ar.edu.unrc.game2048.model.Board((int) (byte) 1);
        boolean boolean22 = cell0.equals((java.lang.Object) (byte) 1);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test206() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test206");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean9 = game8.isFull();
        boolean boolean10 = game8.isWinning();
        boolean boolean11 = game8.isFull();
        ar.edu.unrc.game2048.model.Direction direction12 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = game8.move(direction12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test207() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test207");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 1);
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
    public void test208() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test208");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        int int3 = game1.getScore();
        int int4 = game1.getScore();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test209() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test209");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.String str7 = cell1.toString();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean11 = board9.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell14 = board9.getCell((int) '#', 10);
        boolean boolean15 = cell1.canMergeWith(cell14);
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board16);
        boolean boolean18 = game17.isFull();
        ar.edu.unrc.game2048.model.Board board19 = game17.getBoard();
        ar.edu.unrc.game2048.model.Board board20 = game17.getBoard();
        ar.edu.unrc.game2048.model.Board board21 = game17.getBoard();
        boolean boolean22 = cell1.equals((java.lang.Object) board21);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(board19);
        org.junit.Assert.assertNotNull(board20);
        org.junit.Assert.assertNotNull(board21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test210() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test210");
        ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(4);
        boolean boolean2 = cell1.isEmpty();
        java.lang.String str3 = cell1.toString();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean7 = board5.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Cell cell11 = board8.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int14 = cell13.getValue();
        boolean boolean15 = cell12.canMergeWith(cell13);
        boolean boolean16 = cell11.canMergeWith(cell12);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell17 = cell1.mergeWith(cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: 4 and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "4" + "'", str3, "4");
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test211() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test211");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet12 = board10.getEmptyPositions();
        boolean boolean13 = board5.equals((java.lang.Object) board10);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test212() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test212");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        java.lang.String str10 = cell8.toString();
        boolean boolean12 = cell8.equals((java.lang.Object) (byte) 0);
        int int13 = cell8.getValue();
        boolean boolean14 = cell0.equals((java.lang.Object) int13);
        boolean boolean15 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test213() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test213");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        java.lang.Class<?> wildcardClass10 = game8.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test214() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test214");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        java.lang.Class<?> wildcardClass2 = board1.getClass();
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test215() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test215");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell((-1), (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test216() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test216");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board5.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test217() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test217");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board2.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board2.getCell((int) (byte) 10, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, -1) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
    }

    @Test
    public void test218() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test218");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult5 = board3.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
    }

    @Test
    public void test219() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test219");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean9 = board7.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board7);
        ar.edu.unrc.game2048.model.Cell cell13 = board10.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int16 = cell15.getValue();
        boolean boolean17 = cell14.canMergeWith(cell15);
        boolean boolean18 = cell13.canMergeWith(cell14);
        boolean boolean19 = cell13.isEmpty();
        board1.setCell((int) '#', (int) (byte) 1, cell13);
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test220() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test220");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board11);
        boolean boolean13 = game12.isFull();
        ar.edu.unrc.game2048.model.Board board14 = game12.getBoard();
        ar.edu.unrc.game2048.model.Board board15 = game12.getBoard();
        ar.edu.unrc.game2048.model.Board board16 = game12.getBoard();
        int int17 = game12.getScore();
        boolean boolean18 = game12.hasEmptyCells();
        boolean boolean19 = cell7.equals((java.lang.Object) game12);
        int int20 = game12.getScore();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(board14);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertNotNull(board16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test221() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test221");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell6.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell6.canMergeWith(cell10);
        boolean boolean13 = cell6.isEmpty();
        boolean boolean14 = cell6.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell((int) 'a', (int) 'a', cell6);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (97, 97) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test222() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test222");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell11 = board5.getCell(2048, (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (2048, -1) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test223() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test223");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(2048);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be less than or equal to 300: 2048");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test224() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test224");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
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
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test225() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test225");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Score score8 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board4, score8, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test226() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test226");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        int int4 = game1.getScore();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test227() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test227");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        int int4 = game1.getScore();
        boolean boolean5 = game1.isWinning();
        boolean boolean6 = game1.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test228() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test228");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        board5.setCell((int) (short) 0, (int) (short) 1, cell12);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell17 = board5.getCell(300, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (300, 100) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
    }

    @Test
    public void test229() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test229");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        int int7 = game5.getScore();
        boolean boolean8 = game5.isFull();
        ar.edu.unrc.game2048.model.Board board9 = game5.getBoard();
        boolean boolean10 = board3.equals((java.lang.Object) game5);
        boolean boolean11 = game5.isLosing();
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test230() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test230");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean6 = board4.equals((java.lang.Object) 300);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = board4.getCell((int) (byte) 0, 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 2048) is outside the 100x100 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test231() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test231");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
    }

    @Test
    public void test232() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test232");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test233() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test233");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board0.getEmptyPositions();
        java.lang.Class<?> wildcardClass3 = board0.getClass();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test234() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test234");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell((int) (byte) 100, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
    }

    @Test
    public void test235() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test235");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        int int4 = game3.getScore();
        boolean boolean5 = game3.isLosing();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test236() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test236");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        int int6 = board5.getSize();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board5);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test237() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test237");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game1.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test238() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test238");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board6 = game1.getBoard();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game1.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test239() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test239");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.String str7 = cell1.toString();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int9 = cell8.getValue();
        java.lang.String str10 = cell8.toString();
        java.lang.String str11 = cell8.toString();
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board12);
        boolean boolean14 = game13.hasEmptyCells();
        int int15 = game13.getScore();
        boolean boolean16 = game13.isFull();
        boolean boolean17 = cell8.equals((java.lang.Object) boolean16);
        boolean boolean18 = cell1.canMergeWith(cell8);
        java.lang.Class<?> wildcardClass19 = cell1.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(wildcardClass19);
    }

    @Test
    public void test240() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test240");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        int int4 = game1.getScore();
        boolean boolean5 = game1.isLosing();
        boolean boolean6 = game1.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test241() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test241");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board10 = game9.getBoard();
        ar.edu.unrc.game2048.model.Board board11 = game9.getBoard();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertNotNull(board11);
    }

    @Test
    public void test242() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test242");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean9 = game8.isFull();
        boolean boolean10 = game8.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game8.getBoard();
        ar.edu.unrc.game2048.model.Board board12 = game8.getBoard();
        ar.edu.unrc.game2048.model.Direction direction13 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult14 = board12.move(direction13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertNotNull(board12);
    }

    @Test
    public void test243() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test243");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell3.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet9 = board8.getEmptyPositions();
        boolean boolean10 = cell3.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board8);
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str16 = cell15.toString();
        board8.setCell((int) (short) 0, (int) (short) 1, cell15);
        boolean boolean18 = cell2.canMergeWith(cell15);
        boolean boolean19 = cell0.equals((java.lang.Object) cell15);
        boolean boolean21 = cell0.equals((java.lang.Object) 100L);
        java.lang.String str22 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(positionSet9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
    }

    @Test
    public void test244() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test244");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        boolean boolean4 = game1.isLosing();
        boolean boolean5 = game1.isFull();
        boolean boolean6 = game1.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test245() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test245");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = board4.getCell(100, 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 10) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test246() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test246");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean6 = board4.equals((java.lang.Object) 300);
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board4, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test247() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test247");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = cell4.canMergeWith(cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test248() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test248");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int3 = cell2.getValue();
        boolean boolean4 = cell1.canMergeWith(cell2);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell5 = cell0.mergeWith(cell2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test249() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test249");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        java.lang.Class<?> wildcardClass3 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test250() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test250");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) 'a');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isFull();
        boolean boolean7 = board1.equals((java.lang.Object) boolean6);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test251() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test251");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board1.getEmptyPositions();
        org.junit.Assert.assertNotNull(positionSet3);
    }

    @Test
    public void test252() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test252");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        int int4 = game1.getScore();
        boolean boolean5 = game1.isWinning();
        boolean boolean6 = game1.isFull();
        boolean boolean7 = game1.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test253() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test253");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        int int11 = cell7.getValue();
        java.lang.String str12 = cell7.toString();
        java.lang.Class<?> wildcardClass13 = cell7.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test254() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test254");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        int int9 = cell6.getValue();
        boolean boolean10 = cell6.isEmpty();
        int int11 = cell6.getValue();
        board1.setCell((int) (byte) 0, 1, cell6);
        java.lang.Class<?> wildcardClass13 = cell6.getClass();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test255() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test255");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 1);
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
    public void test256() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test256");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game2.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test257() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test257");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board2);
        java.lang.String str5 = board4.toString();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board4);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str5, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test258() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test258");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        java.lang.String str11 = cell9.toString();
        boolean boolean12 = cell9.isEmpty();
        boolean boolean13 = cell9.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board6.setCell((int) ' ', (int) (short) 10, cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (32, 10) is outside the 1x1 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test259() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test259");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(0, 4);
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int13 = cell12.getValue();
        boolean boolean14 = cell8.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int16 = cell15.getValue();
        boolean boolean17 = cell12.canMergeWith(cell15);
        boolean boolean18 = cell15.isEmpty();
        boolean boolean19 = cell15.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell20 = cell7.mergeWith(cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test260() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test260");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Cell cell9 = board5.getCell((int) 'a', (int) (short) 1);
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult11 = board5.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(cell9);
    }

    @Test
    public void test261() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test261");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test262() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test262");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult10 = board5.move(direction9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test263() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test263");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        int int7 = game1.getScore();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test264() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test264");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board3);
        java.lang.Class<?> wildcardClass5 = board4.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test265() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test265");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(0, 4);
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board4.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test266() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test266");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell0.canMergeWith(cell9);
        boolean boolean12 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell13 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell14 = cell0.mergeWith(cell13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test267() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test267");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        boolean boolean7 = game1.hasEmptyCells();
        boolean boolean8 = game1.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test268() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test268");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(52);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test269() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test269");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board8);
        ar.edu.unrc.game2048.model.Direction direction11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = game10.move(direction11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test270() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test270");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell11 = board8.getCell((int) (short) 1, 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 100) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test271() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test271");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell9.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int14 = cell13.getValue();
        boolean boolean15 = cell9.canMergeWith(cell13);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int17 = cell16.getValue();
        boolean boolean18 = cell13.canMergeWith(cell16);
        boolean boolean19 = cell16.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board5.setCell(0, (-1), cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, -1) is outside the 100x100 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test272() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test272");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean9 = game8.isLosing();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test273() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test273");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test274() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test274");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board4.getEmptyPositions();
        java.lang.String str7 = board4.toString();
        int int8 = board4.getSize();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str7, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test275() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test275");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet10 = board5.getEmptyPositions();
        ar.edu.unrc.game2048.model.Direction direction11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult12 = board5.move(direction11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(positionSet10);
    }

    @Test
    public void test276() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test276");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test277() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test277");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 52");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test278() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test278");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board5.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test279() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test279");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = board6.getCell((int) (byte) 1, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 97) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test280() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test280");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board1.getEmptyPositions();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) (short) 1, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet3);
    }

    @Test
    public void test281() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test281");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) 'a');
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
    public void test282() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test282");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.lang.String str5 = board4.toString();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board4.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str5, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test283() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test283");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test284() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test284");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        java.lang.Class<?> wildcardClass3 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test285() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test285");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet10 = board4.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(positionSet10);
    }

    @Test
    public void test286() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test286");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board8);
        boolean boolean11 = game10.isFull();
        ar.edu.unrc.game2048.model.Direction direction12 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean13 = game10.move(direction12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test287() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test287");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult11 = board9.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
    }

    @Test
    public void test288() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test288");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test289() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test289");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        boolean boolean1 = game0.isFull();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isFull();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test290() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test290");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean11 = board9.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board9);
        ar.edu.unrc.game2048.model.Cell cell15 = board12.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int18 = cell17.getValue();
        boolean boolean19 = cell16.canMergeWith(cell17);
        boolean boolean20 = cell15.canMergeWith(cell16);
        // The following exception was thrown during execution in test generation
        try {
            board5.setCell(300, 97, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (300, 97) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test291() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test291");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(4);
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
    public void test292() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test292");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board2, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test293() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test293");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) '#', 10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(positionSet7);
    }

    @Test
    public void test294() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test294");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell((int) (short) 100, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 0) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test295() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test295");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.hasEmptyCells();
        boolean boolean8 = game6.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test296() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test296");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = game8.getBoard();
        boolean boolean11 = game8.isFull();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test297() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test297");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        int int7 = cell1.getValue();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet14 = board13.getEmptyPositions();
        boolean boolean15 = cell8.equals((java.lang.Object) board13);
        ar.edu.unrc.game2048.model.Game game16 = new ar.edu.unrc.game2048.model.Game(board13);
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board13);
        ar.edu.unrc.game2048.model.Board board18 = new ar.edu.unrc.game2048.model.Board(board13);
        ar.edu.unrc.game2048.model.Cell cell21 = board13.getCell(4, (int) ' ');
        boolean boolean22 = cell1.canMergeWith(cell21);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(positionSet14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test298() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test298");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isWinning();
        boolean boolean8 = game5.isLosing();
        ar.edu.unrc.game2048.model.Board board9 = game5.getBoard();
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = game5.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
    }

    @Test
    public void test299() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test299");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.isLosing();
        boolean boolean8 = cell0.equals((java.lang.Object) game6);
        boolean boolean9 = game6.isFull();
        boolean boolean10 = game6.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction11 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean12 = game6.move(direction11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test300() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test300");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board1.getEmptyPositions();
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test301() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test301");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.hasEmptyCells();
        boolean boolean5 = game1.isFull();
        boolean boolean6 = game1.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test302() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test302");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        int int4 = game1.getScore();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int9 = cell8.getValue();
        boolean boolean10 = cell7.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet13 = board12.getEmptyPositions();
        boolean boolean14 = cell7.equals((java.lang.Object) board12);
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game(board12);
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board12);
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str20 = cell19.toString();
        board12.setCell((int) (short) 0, (int) (short) 1, cell19);
        boolean boolean22 = cell6.canMergeWith(cell19);
        java.lang.String str23 = cell19.toString();
        boolean boolean24 = board5.equals((java.lang.Object) cell19);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test303() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test303");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test304() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test304");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board1.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test305() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test305");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean10 = game9.isWinning();
        boolean boolean11 = game9.hasEmptyCells();
        boolean boolean12 = game9.isLosing();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test306() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test306");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        int int5 = board4.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
    }

    @Test
    public void test307() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test307");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        boolean boolean4 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game1.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test308() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test308");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell9.canMergeWith(cell10);
        boolean boolean13 = cell0.canMergeWith(cell9);
        java.lang.String str14 = cell0.toString();
        boolean boolean15 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test309() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test309");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) 'a');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test310() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test310");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test311() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test311");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        int int6 = board5.getSize();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board5.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test312() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test312");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        int int5 = board3.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Cell cell9 = board6.getCell((int) (byte) 1, (int) (byte) 0);
        int int10 = board6.getSize();
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
    }

    @Test
    public void test313() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test313");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board10 = game9.getBoard();
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean16 = board14.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board14);
        ar.edu.unrc.game2048.model.Cell cell20 = board17.getCell(1, 1);
        // The following exception was thrown during execution in test generation
        try {
            board10.setCell(0, 2048, cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, 2048) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell20);
    }

    @Test
    public void test314() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test314");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board1.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test315() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test315");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        int int5 = board4.getSize();
        java.lang.Class<?> wildcardClass6 = board4.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test316() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test316");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        int int10 = board5.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board5.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
        org.junit.Assert.assertNotNull(positionSet11);
    }

    @Test
    public void test317() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test317");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        int int8 = cell7.getValue();
        java.lang.Class<?> wildcardClass9 = cell7.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(wildcardClass9);
    }

    @Test
    public void test318() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test318");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        int int11 = cell7.getValue();
        java.lang.String str12 = cell7.toString();
        int int13 = cell7.getValue();
        boolean boolean14 = cell7.isEmpty();
        java.lang.Class<?> wildcardClass15 = cell7.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertNotNull(wildcardClass15);
    }

    @Test
    public void test319() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test319");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 1);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell((int) '4', (int) (short) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, -1) is outside the 1x1 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test320() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test320");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell8.canMergeWith(cell9);
        boolean boolean12 = cell7.canMergeWith(cell8);
        boolean boolean13 = cell8.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        java.lang.String str16 = cell14.toString();
        int int17 = cell14.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell18 = cell8.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
    }

    @Test
    public void test321() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test321");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell0.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board13);
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board(board14);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board15.getEmptyPositions();
        int int17 = board15.getSize();
        ar.edu.unrc.game2048.model.Board board18 = new ar.edu.unrc.game2048.model.Board(board15);
        ar.edu.unrc.game2048.model.Cell cell21 = board18.getCell((int) (byte) 1, (int) (byte) 0);
        boolean boolean22 = cell0.canMergeWith(cell21);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 52 + "'", int17 == 52);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test322() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test322");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        boolean boolean4 = board1.equals((java.lang.Object) (-1L));
        ar.edu.unrc.game2048.model.Cell cell7 = board1.getCell((int) (byte) 10, (int) (short) 0);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean9 = game8.isFull();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test323() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test323");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game4.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test324() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test324");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        int int11 = cell7.getValue();
        java.lang.String str12 = cell7.toString();
        int int13 = cell7.getValue();
        boolean boolean14 = cell7.isEmpty();
        java.lang.String str15 = cell7.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
    }

    @Test
    public void test325() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test325");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int1 = cell0.getValue();
        java.lang.String str2 = cell0.toString();
        java.lang.String str3 = cell0.toString();
        java.lang.String str4 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
    }

    @Test
    public void test326() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test326");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board3.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test327() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test327");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        int int7 = cell1.getValue();
        int int8 = cell1.getValue();
        java.lang.String str9 = cell1.toString();
        java.lang.String str10 = cell1.toString();
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board12);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board12);
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game16 = new ar.edu.unrc.game2048.model.Game(board15);
        ar.edu.unrc.game2048.model.Board board17 = game16.getBoard();
        int int18 = game16.getScore();
        boolean boolean19 = game16.isFull();
        ar.edu.unrc.game2048.model.Board board20 = game16.getBoard();
        boolean boolean21 = board14.equals((java.lang.Object) game16);
        boolean boolean22 = cell1.equals((java.lang.Object) boolean21);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(board17);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(board20);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test328() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test328");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        int int4 = game1.getScore();
        boolean boolean5 = game1.isLosing();
        boolean boolean6 = game1.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test329() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test329");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean8 = board6.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Cell cell12 = board9.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell13.canMergeWith(cell14);
        boolean boolean17 = cell12.canMergeWith(cell13);
        boolean boolean18 = cell0.canMergeWith(cell13);
        boolean boolean19 = cell13.isEmpty();
        java.lang.String str20 = cell13.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test330() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test330");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        int int11 = cell7.getValue();
        java.lang.String str12 = cell7.toString();
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int14 = cell13.getValue();
        java.lang.String str15 = cell13.toString();
        int int16 = cell13.getValue();
        boolean boolean17 = cell13.isEmpty();
        boolean boolean18 = cell7.canMergeWith(cell13);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test331() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test331");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = game8.getBoard();
        int int11 = board10.getSize();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
    }

    @Test
    public void test332() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test332");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(97);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 97");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test333() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test333");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell3 = board0.getCell((int) (byte) 10, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test334() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test334");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.isLosing();
        boolean boolean8 = cell0.equals((java.lang.Object) game6);
        boolean boolean9 = game6.isFull();
        boolean boolean10 = game6.hasEmptyCells();
        boolean boolean11 = game6.isWinning();
        boolean boolean12 = game6.isWinning();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test335() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test335");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test336() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test336");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        int int5 = board3.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Cell cell9 = board6.getCell((int) (byte) 1, (int) (byte) 0);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell12 = board6.getCell((int) (short) 10, (int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 100) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(cell9);
    }

    @Test
    public void test337() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test337");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        int int7 = board6.getSize();
        int int8 = board6.getSize();
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
    }

    @Test
    public void test338() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test338");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        int int7 = game5.getScore();
        boolean boolean8 = game5.isFull();
        ar.edu.unrc.game2048.model.Board board9 = game5.getBoard();
        boolean boolean10 = board3.equals((java.lang.Object) game5);
        boolean boolean11 = game5.isWinning();
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test339() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test339");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board10.getEmptyPositions();
        boolean boolean12 = cell5.equals((java.lang.Object) board10);
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board10);
        boolean boolean14 = board4.equals((java.lang.Object) game13);
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game(board4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell18 = board4.getCell(52, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 52) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test340() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test340");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        ar.edu.unrc.game2048.model.Cell cell5 = new ar.edu.unrc.game2048.model.Cell(4);
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell(100, 100, cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 100) is outside the 10x10 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test341() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test341");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        boolean boolean10 = game8.isWinning();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test342() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test342");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board10.getEmptyPositions();
        boolean boolean12 = cell5.equals((java.lang.Object) board10);
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board10);
        boolean boolean14 = board4.equals((java.lang.Object) game13);
        boolean boolean15 = game13.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board16 = game13.getBoard();
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board16);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell20 = board16.getCell((int) (short) 100, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 97) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(board16);
    }

    @Test
    public void test343() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test343");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        boolean boolean6 = game1.hasEmptyCells();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test344() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test344");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        int int7 = board6.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = board6.getCell(97, (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (97, 10) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
    }

    @Test
    public void test345() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test345");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board1.getEmptyPositions();
        int int6 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Score score8 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board1, score8, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
    }

    @Test
    public void test346() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test346");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board3, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test347() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test347");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        int int5 = board3.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Cell cell9 = board6.getCell((int) (byte) 1, (int) (byte) 0);
        ar.edu.unrc.game2048.model.Score score10 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board6, score10, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(cell9);
    }

    @Test
    public void test348() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test348");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Score score8 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board5, score8, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test349() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test349");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        boolean boolean6 = game1.isLosing();
        boolean boolean7 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board8 = game1.getBoard();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
    }

    @Test
    public void test350() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test350");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) 'a');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isFull();
        boolean boolean7 = board1.equals((java.lang.Object) boolean6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game();
        java.lang.Class<?> wildcardClass9 = game8.getClass();
        boolean boolean10 = board1.equals((java.lang.Object) game8);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test351() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test351");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.hasEmptyCells();
        int int8 = game5.getScore();
        boolean boolean9 = game5.isWinning();
        boolean boolean10 = game5.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test352() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test352");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        java.lang.String str11 = cell7.toString();
        boolean boolean12 = cell7.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test353() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test353");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board2.getSize();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board7);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        int int10 = game8.getScore();
        boolean boolean11 = game8.isFull();
        boolean boolean12 = game8.hasEmptyCells();
        boolean boolean13 = board6.equals((java.lang.Object) game8);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int18 = cell17.getValue();
        boolean boolean19 = cell16.canMergeWith(cell17);
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int21 = cell20.getValue();
        boolean boolean22 = cell16.canMergeWith(cell20);
        boolean boolean23 = cell20.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board6.setCell(1, (int) (byte) 0, cell20);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 0) is outside the 1x1 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test354() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test354");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean8 = board6.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Cell cell12 = board9.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell13.canMergeWith(cell14);
        boolean boolean17 = cell12.canMergeWith(cell13);
        boolean boolean18 = cell0.canMergeWith(cell13);
        int int19 = cell0.getValue();
        boolean boolean20 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test355() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test355");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test356() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test356");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet9 = board8.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(positionSet9);
    }

    @Test
    public void test357() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test357");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        int int5 = board3.getSize();
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board3, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
    }

    @Test
    public void test358() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test358");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        int int5 = board3.getSize();
        java.lang.String str6 = board3.toString();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+\n|     |\n+-----+\n" + "'", str6, "+-----+\n|     |\n+-----+\n");
    }

    @Test
    public void test359() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test359");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        java.lang.Class<?> wildcardClass3 = game2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test360() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test360");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell8 = board5.getCell((int) (short) 1, (-1));
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test361() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test361");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        int int5 = board3.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Cell cell9 = board6.getCell((int) (byte) 1, (int) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int12 = cell11.getValue();
        boolean boolean13 = cell10.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell10.canMergeWith(cell14);
        boolean boolean18 = cell14.equals((java.lang.Object) (byte) -1);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell19 = cell9.mergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test362() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test362");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        boolean boolean4 = board1.equals((java.lang.Object) (-1L));
        ar.edu.unrc.game2048.model.Cell cell7 = board1.getCell((int) (byte) 10, (int) (short) 0);
        java.lang.String str8 = cell7.toString();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
    }

    @Test
    public void test363() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test363");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board11);
        boolean boolean13 = game12.isFull();
        ar.edu.unrc.game2048.model.Board board14 = game12.getBoard();
        ar.edu.unrc.game2048.model.Board board15 = game12.getBoard();
        ar.edu.unrc.game2048.model.Board board16 = game12.getBoard();
        int int17 = game12.getScore();
        boolean boolean18 = game12.hasEmptyCells();
        boolean boolean19 = cell7.equals((java.lang.Object) game12);
        ar.edu.unrc.game2048.model.Direction direction20 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean21 = game12.move(direction20);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(board14);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertNotNull(board16);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test364() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test364");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board2.getSize();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test365() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test365");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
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
    public void test366() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test366");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        boolean boolean7 = game1.hasEmptyCells();
        int int8 = game1.getScore();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test367() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test367");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        boolean boolean8 = cell4.equals((java.lang.Object) (byte) -1);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean12 = board10.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board10);
        ar.edu.unrc.game2048.model.Cell cell16 = board13.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board13);
        ar.edu.unrc.game2048.model.Board board18 = new ar.edu.unrc.game2048.model.Board(board17);
        boolean boolean19 = cell4.equals((java.lang.Object) board17);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test368() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test368");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
    }

    @Test
    public void test369() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test369");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell8 = board5.getCell(4, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (4, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test370() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test370");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) 'a');
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell(52, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 100) is outside the 97x97 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test371() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test371");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test372() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test372");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        java.lang.String str10 = cell7.toString();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int13 = cell12.getValue();
        boolean boolean14 = cell11.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int16 = cell15.getValue();
        boolean boolean17 = cell11.canMergeWith(cell15);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int19 = cell18.getValue();
        boolean boolean20 = cell15.canMergeWith(cell18);
        java.lang.String str21 = cell18.toString();
        boolean boolean22 = cell18.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell23 = cell7.mergeWith(cell18);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test373() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test373");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        java.lang.String str10 = cell7.toString();
        boolean boolean11 = cell7.isEmpty();
        boolean boolean12 = cell7.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
    }

    @Test
    public void test374() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test374");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        java.lang.Object obj10 = null;
        boolean boolean11 = cell7.equals(obj10);
        boolean boolean12 = cell7.isEmpty();
        boolean boolean13 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int16 = cell15.getValue();
        boolean boolean17 = cell14.canMergeWith(cell15);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int19 = cell18.getValue();
        boolean boolean20 = cell14.canMergeWith(cell18);
        boolean boolean22 = cell18.equals((java.lang.Object) (byte) -1);
        boolean boolean23 = cell18.isEmpty();
        boolean boolean24 = cell7.canMergeWith(cell18);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test375() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test375");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult4 = board1.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
    }

    @Test
    public void test376() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test376");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board1.getEmptyPositions();
        int int8 = board1.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
    }

    @Test
    public void test377() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test377");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell4.isEmpty();
        java.lang.String str11 = cell4.toString();
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int14 = cell13.getValue();
        boolean boolean15 = cell12.canMergeWith(cell13);
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet18 = board17.getEmptyPositions();
        boolean boolean19 = cell12.equals((java.lang.Object) board17);
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game(board17);
        ar.edu.unrc.game2048.model.Game game21 = new ar.edu.unrc.game2048.model.Game(board17);
        int int22 = board17.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet23 = board17.getEmptyPositions();
        boolean boolean24 = cell4.equals((java.lang.Object) board17);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(positionSet18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 52 + "'", int22 == 52);
        org.junit.Assert.assertNotNull(positionSet23);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test378() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test378");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board2.getSize();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board7);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        int int10 = game8.getScore();
        boolean boolean11 = game8.isFull();
        boolean boolean12 = game8.hasEmptyCells();
        boolean boolean13 = board6.equals((java.lang.Object) game8);
        java.lang.String str14 = board6.toString();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "+-----+\n|     |\n+-----+\n" + "'", str14, "+-----+\n|     |\n+-----+\n");
    }

    @Test
    public void test379() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test379");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean7 = game1.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test380() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test380");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test381() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test381");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        int int10 = game8.getScore();
        ar.edu.unrc.game2048.model.Board board11 = game8.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board11, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(board11);
    }

    @Test
    public void test382() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test382");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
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
    public void test383() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test383");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertNotNull(board6);
    }

    @Test
    public void test384() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test384");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(97);
    }

    @Test
    public void test385() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test385");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell4.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell12 = new ar.edu.unrc.game2048.model.Cell(4);
        boolean boolean13 = cell12.isEmpty();
        java.lang.String str14 = cell12.toString();
        java.lang.String str15 = cell12.toString();
        boolean boolean16 = cell4.canMergeWith(cell12);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "4" + "'", str14, "4");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "4" + "'", str15, "4");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test386() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test386");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        java.lang.String str12 = cell10.toString();
        int int13 = cell10.getValue();
        boolean boolean15 = cell10.equals((java.lang.Object) (-1.0d));
        boolean boolean16 = cell10.isEmpty();
        java.lang.String str17 = cell10.toString();
        java.lang.Class<?> wildcardClass18 = cell10.getClass();
        boolean boolean19 = cell4.equals((java.lang.Object) cell10);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertNotNull(wildcardClass18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test387() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test387");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        boolean boolean5 = game1.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test388() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test388");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(300);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult4 = board1.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 300 + "'", int2 == 300);
    }

    @Test
    public void test389() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test389");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board1.getEmptyPositions();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) (byte) 10, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet3);
    }

    @Test
    public void test390() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test390");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        boolean boolean7 = cell1.isEmpty();
        int int8 = cell1.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test391() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test391");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
    }

    @Test
    public void test392() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test392");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.isLosing();
        boolean boolean8 = cell0.equals((java.lang.Object) game6);
        int int9 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int12 = cell11.getValue();
        boolean boolean13 = cell10.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell10.canMergeWith(cell14);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int18 = cell17.getValue();
        boolean boolean19 = cell14.canMergeWith(cell17);
        boolean boolean20 = cell17.isEmpty();
        int int21 = cell17.getValue();
        int int22 = cell17.getValue();
        boolean boolean23 = cell0.canMergeWith(cell17);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test393() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test393");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board10.getEmptyPositions();
        boolean boolean12 = cell5.equals((java.lang.Object) board10);
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board10);
        boolean boolean14 = board4.equals((java.lang.Object) game13);
        int int15 = game13.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test394() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test394");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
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
    public void test395() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test395");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        int int7 = game6.getScore();
        boolean boolean8 = game6.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test396() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test396");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell5.canMergeWith(cell9);
        boolean boolean12 = cell5.isEmpty();
        boolean boolean13 = cell5.isEmpty();
        boolean boolean14 = cell5.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board1.setCell(10, (int) 'a', cell5);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 97) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test397() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test397");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board8);
        int int11 = game10.getScore();
        boolean boolean12 = game10.isFull();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test398() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test398");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean10 = game9.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game9.getBoard();
        int int12 = board11.getSize();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 52 + "'", int12 == 52);
    }

    @Test
    public void test399() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test399");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board2.getSize();
        java.lang.Class<?> wildcardClass5 = board2.getClass();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test400() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test400");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int9 = cell8.getValue();
        boolean boolean10 = cell7.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int12 = cell11.getValue();
        boolean boolean13 = cell7.canMergeWith(cell11);
        boolean boolean14 = cell7.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell(0, (int) (short) -1, cell7);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (0, -1) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test401() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test401");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        boolean boolean7 = game5.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test402() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test402");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        boolean boolean7 = cell1.isEmpty();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean11 = board9.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board9);
        ar.edu.unrc.game2048.model.Cell cell15 = board12.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int18 = cell17.getValue();
        boolean boolean19 = cell16.canMergeWith(cell17);
        boolean boolean20 = cell15.canMergeWith(cell16);
        boolean boolean21 = cell16.isEmpty();
        boolean boolean22 = cell1.canMergeWith(cell16);
        java.lang.String str23 = cell1.toString();
        java.lang.String str24 = cell1.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
    }

    @Test
    public void test403() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test403");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (byte) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 100");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test404() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test404");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        boolean boolean7 = cell0.isEmpty();
        java.lang.String str8 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
    }

    @Test
    public void test405() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test405");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        boolean boolean4 = game1.isFull();
        int int5 = game1.getScore();
        boolean boolean6 = game1.isFull();
        boolean boolean7 = game1.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test406() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test406");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game2.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test407() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test407");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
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
    public void test408() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test408");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        int int7 = board6.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
    }

    @Test
    public void test409() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test409");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell0.canMergeWith(cell9);
        boolean boolean12 = cell0.isEmpty();
        int int13 = cell0.getValue();
        boolean boolean14 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test410() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test410");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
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
    public void test411() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test411");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board10 = game9.getBoard();
        boolean boolean11 = game9.isLosing();
        boolean boolean12 = game9.isFull();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test412() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test412");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 1);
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
    public void test413() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test413");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        java.lang.String str8 = cell7.toString();
        ar.edu.unrc.game2048.model.Cell cell9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = cell7.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
    }

    @Test
    public void test414() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test414");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int9 = cell8.getValue();
        java.lang.String str10 = cell8.toString();
        java.lang.String str11 = cell8.toString();
        board4.setCell(52, 4, cell8);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean16 = board14.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board14);
        int int18 = board14.getSize();
        ar.edu.unrc.game2048.model.Board board19 = new ar.edu.unrc.game2048.model.Board(board14);
        ar.edu.unrc.game2048.model.Board board20 = new ar.edu.unrc.game2048.model.Board(board19);
        boolean boolean21 = board4.equals((java.lang.Object) board20);
        ar.edu.unrc.game2048.model.Direction direction22 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult23 = board20.move(direction22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 52 + "'", int18 == 52);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test415() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test415");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Score score4 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board3, score4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
    }

    @Test
    public void test416() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test416");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        boolean boolean1 = game0.isFull();
        boolean boolean2 = game0.hasEmptyCells();
        java.lang.Class<?> wildcardClass3 = game0.getClass();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(wildcardClass3);
    }

    @Test
    public void test417() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test417");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        boolean boolean4 = board1.equals((java.lang.Object) (-1L));
        ar.edu.unrc.game2048.model.Cell cell7 = board1.getCell((int) (byte) 10, (int) (short) 0);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int13 = board12.getSize();
        boolean boolean15 = board12.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board12);
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board16);
        ar.edu.unrc.game2048.model.Cell cell20 = board16.getCell((int) 'a', (int) (short) 1);
        board1.setCell(0, 1, cell20);
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 100 + "'", int13 == 100);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell20);
    }

    @Test
    public void test418() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test418");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        int int4 = game3.getScore();
        boolean boolean5 = game3.isWinning();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test419() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test419");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        boolean boolean7 = cell0.isEmpty();
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell10 = new ar.edu.unrc.game2048.model.Cell((int) ' ');
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        java.lang.String str13 = cell11.toString();
        boolean boolean15 = cell11.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board16);
        boolean boolean18 = game17.isLosing();
        boolean boolean19 = cell11.equals((java.lang.Object) game17);
        int int20 = cell11.getValue();
        boolean boolean21 = cell10.canMergeWith(cell11);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell22 = cell0.mergeWith(cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and 32");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test420() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test420");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.String str7 = cell1.toString();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        java.lang.String str10 = cell8.toString();
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean14 = board12.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell17 = board12.getCell((int) '#', 10);
        boolean boolean18 = cell8.equals((java.lang.Object) '#');
        boolean boolean19 = cell1.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game();
        boolean boolean21 = cell8.equals((java.lang.Object) game20);
        ar.edu.unrc.game2048.model.Direction direction22 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean23 = game20.move(direction22);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test421() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test421");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int4 = cell3.getValue();
        boolean boolean5 = cell2.canMergeWith(cell3);
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell2.canMergeWith(cell6);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell6.canMergeWith(cell9);
        boolean boolean12 = cell9.isEmpty();
        boolean boolean13 = cell9.isEmpty();
        boolean boolean14 = board0.equals((java.lang.Object) boolean13);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test422() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test422");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        java.lang.Object obj4 = null;
        boolean boolean5 = cell1.equals(obj4);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test423() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test423");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean10 = cell9.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        boolean boolean13 = cell9.canMergeWith(cell11);
        // The following exception was thrown during execution in test generation
        try {
            board5.setCell(100, 300, cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 300) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test424() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test424");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int11 = cell10.getValue();
        boolean boolean12 = cell9.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet15 = board14.getEmptyPositions();
        boolean boolean16 = cell9.equals((java.lang.Object) board14);
        boolean boolean17 = cell9.isEmpty();
        boolean boolean18 = cell0.canMergeWith(cell9);
        java.lang.String str19 = cell0.toString();
        boolean boolean20 = cell0.isEmpty();
        int int21 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
    }

    @Test
    public void test425() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test425");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean4 = game3.isWinning();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test426() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test426");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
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
    public void test427() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test427");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean9 = game8.isFull();
        boolean boolean10 = game8.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game8.getBoard();
        ar.edu.unrc.game2048.model.Board board12 = game8.getBoard();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board12);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game(board14);
        boolean boolean16 = game15.hasEmptyCells();
        boolean boolean17 = game15.isFull();
        boolean boolean18 = game15.isWinning();
        ar.edu.unrc.game2048.model.Board board19 = game15.getBoard();
        boolean boolean20 = board12.equals((java.lang.Object) board19);
        ar.edu.unrc.game2048.model.Board board21 = new ar.edu.unrc.game2048.model.Board(board19);
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str23 = cell22.toString();
        boolean boolean24 = board19.equals((java.lang.Object) str23);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertNotNull(board12);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(board19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test428() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test428");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board1, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test429() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test429");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
    }

    @Test
    public void test430() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test430");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board8);
        boolean boolean11 = game10.isFull();
        int int12 = game10.getScore();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test431() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test431");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean7 = game6.isFull();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test432() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test432");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int3 = cell2.getValue();
        boolean boolean4 = cell1.canMergeWith(cell2);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board6.getEmptyPositions();
        boolean boolean8 = cell1.equals((java.lang.Object) board6);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str14 = cell13.toString();
        board6.setCell((int) (short) 0, (int) (short) 1, cell13);
        boolean boolean16 = cell0.canMergeWith(cell13);
        int int17 = cell0.getValue();
        java.lang.String str18 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
    }

    @Test
    public void test433() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test433");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Score score8 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board7, score8, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test434() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test434");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        boolean boolean7 = cell1.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str9 = cell8.toString();
        boolean boolean10 = cell1.equals((java.lang.Object) str9);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        java.lang.String str13 = cell11.toString();
        boolean boolean14 = cell1.canMergeWith(cell11);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test435() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test435");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean10 = game9.hasEmptyCells();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test436() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test436");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        boolean boolean4 = game1.isFull();
        int int5 = game1.getScore();
        boolean boolean6 = game1.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test437() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test437");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        boolean boolean8 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell0.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int13 = cell12.getValue();
        java.lang.String str14 = cell12.toString();
        java.lang.String str15 = cell12.toString();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell16 = cell0.mergeWith(cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
    }

    @Test
    public void test438() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test438");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell8 = board5.getCell((int) (byte) -1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 35) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test439() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test439");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        boolean boolean8 = game7.isFull();
        ar.edu.unrc.game2048.model.Board board9 = game7.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = game7.getBoard();
        ar.edu.unrc.game2048.model.Board board11 = game7.getBoard();
        boolean boolean12 = game7.isLosing();
        boolean boolean13 = board5.equals((java.lang.Object) game7);
        boolean boolean14 = cell1.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board16);
        boolean boolean19 = board17.equals((java.lang.Object) (-1.0f));
        int int20 = board17.getSize();
        boolean boolean21 = cell1.equals((java.lang.Object) int20);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 52 + "'", int20 == 52);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
    }

    @Test
    public void test440() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test440");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board7);
        boolean boolean9 = game8.isFull();
        boolean boolean10 = game8.isLosing();
        ar.edu.unrc.game2048.model.Board board11 = game8.getBoard();
        boolean boolean12 = board4.equals((java.lang.Object) game8);
        ar.edu.unrc.game2048.model.Direction direction13 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean14 = game8.move(direction13);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test441() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test441");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = board1.getSize();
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
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
    }

    @Test
    public void test442() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test442");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        int int4 = game1.getScore();
        boolean boolean5 = game1.isWinning();
        boolean boolean6 = game1.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test443() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test443");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        boolean boolean6 = game1.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test444() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test444");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board6);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board6.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell12 = board6.getCell(100, (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 10) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test445() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test445");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        int int7 = game5.getScore();
        boolean boolean8 = game5.isFull();
        ar.edu.unrc.game2048.model.Board board9 = game5.getBoard();
        boolean boolean10 = board3.equals((java.lang.Object) game5);
        boolean boolean11 = game5.hasEmptyCells();
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test446() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test446");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.lang.String str6 = board5.toString();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test447() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test447");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board4.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board4.getEmptyPositions();
        java.lang.Class<?> wildcardClass8 = board4.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test448() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test448");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        boolean boolean4 = board1.equals((java.lang.Object) (-1L));
        ar.edu.unrc.game2048.model.Cell cell7 = board1.getCell((int) (byte) 10, (int) (short) 0);
        int int8 = board1.getSize();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
    }

    @Test
    public void test449() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test449");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean5 = game4.isWinning();
        boolean boolean6 = game4.hasEmptyCells();
        java.lang.Class<?> wildcardClass7 = game4.getClass();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test450() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test450");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isWinning();
        boolean boolean8 = game5.isLosing();
        ar.edu.unrc.game2048.model.Board board9 = game5.getBoard();
        boolean boolean10 = game5.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
    }

    @Test
    public void test451() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test451");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean10 = game9.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game9.getBoard();
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
    }

    @Test
    public void test452() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test452");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        boolean boolean4 = game1.isLosing();
        boolean boolean5 = game1.isFull();
        int int6 = game1.getScore();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test453() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test453");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        boolean boolean11 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board((int) 'a');
        boolean boolean14 = cell7.equals((java.lang.Object) board13);
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game(board13);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test454() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test454");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board2.getSize();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test455() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test455");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult5 = board2.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test456() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test456");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        boolean boolean5 = game2.hasEmptyCells();
        int int6 = game2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test457() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test457");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board5.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test458() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test458");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        boolean boolean7 = cell1.isEmpty();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean11 = board9.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board9);
        ar.edu.unrc.game2048.model.Cell cell15 = board12.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int18 = cell17.getValue();
        boolean boolean19 = cell16.canMergeWith(cell17);
        boolean boolean20 = cell15.canMergeWith(cell16);
        boolean boolean21 = cell16.isEmpty();
        boolean boolean22 = cell1.canMergeWith(cell16);
        boolean boolean23 = cell1.isEmpty();
        java.lang.String str24 = cell1.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
    }

    @Test
    public void test459() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test459");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board6);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board6.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean13 = board11.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Cell cell17 = board14.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int20 = cell19.getValue();
        boolean boolean21 = cell18.canMergeWith(cell19);
        boolean boolean22 = cell17.canMergeWith(cell18);
        int int23 = cell17.getValue();
        boolean boolean24 = board6.equals((java.lang.Object) int23);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test460() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test460");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        java.lang.String str6 = board4.toString();
        int int7 = board4.getSize();
        int int8 = board4.getSize();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test461() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test461");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        boolean boolean11 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board((int) 'a');
        boolean boolean14 = cell7.equals((java.lang.Object) board13);
        ar.edu.unrc.game2048.model.Direction direction15 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult16 = board13.move(direction15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test462() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test462");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isLosing();
        int int5 = game1.getScore();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test463() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test463");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        int int7 = game5.getScore();
        boolean boolean8 = game5.isFull();
        ar.edu.unrc.game2048.model.Board board9 = game5.getBoard();
        boolean boolean10 = board3.equals((java.lang.Object) game5);
        ar.edu.unrc.game2048.model.Score score11 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board3, score11, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test464() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test464");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        int int4 = game2.getScore();
        boolean boolean5 = game2.isLosing();
        boolean boolean6 = game2.isLosing();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test465() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test465");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean5 = game4.isFull();
        ar.edu.unrc.game2048.model.Board board6 = game4.getBoard();
        ar.edu.unrc.game2048.model.Board board7 = game4.getBoard();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board7);
        boolean boolean9 = game8.hasEmptyCells();
        boolean boolean10 = game8.hasEmptyCells();
        boolean boolean11 = board1.equals((java.lang.Object) game8);
        boolean boolean12 = game8.isLosing();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test466() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test466");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int8 = board7.getSize();
        boolean boolean10 = board7.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board(board7);
        ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean14 = board5.equals((java.lang.Object) board11);
        ar.edu.unrc.game2048.model.Cell cell16 = new ar.edu.unrc.game2048.model.Cell(4);
        boolean boolean17 = cell16.isEmpty();
        boolean boolean18 = board5.equals((java.lang.Object) boolean17);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
    }

    @Test
    public void test467() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test467");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell((int) (byte) -1, (int) '4');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 52) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test468() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test468");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        boolean boolean7 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean9 = game1.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test469() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test469");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell3 = board0.getCell((int) (short) 100, 300);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 300) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test470() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test470");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        int int9 = cell6.getValue();
        boolean boolean10 = cell6.isEmpty();
        int int11 = cell6.getValue();
        board1.setCell((int) (byte) 0, 1, cell6);
        java.lang.Class<?> wildcardClass13 = board1.getClass();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test471() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test471");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        ar.edu.unrc.game2048.model.Board board7 = game1.getBoard();
        boolean boolean8 = game1.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test472() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test472");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean5 = board3.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Cell cell9 = board6.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board10);
        boolean boolean12 = board1.equals((java.lang.Object) game11);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test473() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test473");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board2.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board2.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test474() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test474");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 1);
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
    public void test475() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test475");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board1.getEmptyPositions();
        int int6 = board1.getSize();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        board1.setCell((int) ' ', (int) '#', cell9);
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board12);
        ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board13);
        java.lang.String str15 = board13.toString();
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board16);
        boolean boolean18 = game17.hasEmptyCells();
        boolean boolean19 = game17.isFull();
        boolean boolean20 = game17.isWinning();
        ar.edu.unrc.game2048.model.Board board21 = game17.getBoard();
        boolean boolean22 = game17.isLosing();
        boolean boolean23 = board13.equals((java.lang.Object) game17);
        boolean boolean24 = cell9.equals((java.lang.Object) game17);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(board21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test476() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test476");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean13 = board11.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board11);
        int int15 = board11.getSize();
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board16);
        boolean boolean18 = board4.equals((java.lang.Object) board17);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet19 = board4.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertNotNull(positionSet19);
    }

    @Test
    public void test477() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test477");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board2.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test478() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test478");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.lang.String str6 = board5.toString();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board5);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test479() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test479");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board8);
        boolean boolean11 = game10.isFull();
        boolean boolean12 = game10.isWinning();
        boolean boolean13 = game10.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test480() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test480");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        board5.setCell((int) (short) 0, (int) (short) 1, cell12);
        ar.edu.unrc.game2048.model.Direction direction15 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult16 = board5.move(direction15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
    }

    @Test
    public void test481() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test481");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        int int2 = board1.getSize();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 4 + "'", int2 == 4);
    }

    @Test
    public void test482() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test482");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 10");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test483() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test483");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) ' ');
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
    }

    @Test
    public void test484() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test484");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board2.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test485() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test485");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board7);
        boolean boolean9 = game8.isLosing();
        ar.edu.unrc.game2048.model.Board board10 = game8.getBoard();
        boolean boolean11 = game8.isWinning();
        boolean boolean12 = cell4.equals((java.lang.Object) boolean11);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test486() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test486");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean7 = board5.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Cell cell11 = board8.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int14 = cell13.getValue();
        boolean boolean15 = cell12.canMergeWith(cell13);
        boolean boolean16 = cell11.canMergeWith(cell12);
        boolean boolean17 = cell12.isEmpty();
        boolean boolean18 = cell0.equals((java.lang.Object) boolean17);
        java.lang.String str19 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
    }

    @Test
    public void test487() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test487");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        int int4 = board3.getSize();
        java.lang.String str5 = board3.toString();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str5, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test488() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test488");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        int int4 = game1.getScore();
        boolean boolean5 = game1.isWinning();
        boolean boolean6 = game1.isFull();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game1.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test489() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test489");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game5.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test490() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test490");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int9 = cell8.getValue();
        boolean boolean10 = cell7.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int12 = cell11.getValue();
        boolean boolean13 = cell7.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int15 = cell14.getValue();
        boolean boolean16 = cell11.canMergeWith(cell14);
        // The following exception was thrown during execution in test generation
        try {
            board2.setCell((int) ' ', 300, cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (32, 300) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test491() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test491");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell6 = board1.getCell((int) '#', 10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board1.getEmptyPositions();
        int int8 = board1.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
    }

    @Test
    public void test492() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test492");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
    }

    @Test
    public void test493() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test493");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.lang.Class<?> wildcardClass4 = board2.getClass();
        org.junit.Assert.assertNotNull(wildcardClass4);
    }

    @Test
    public void test494() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test494");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int7 = cell6.getValue();
        boolean boolean8 = cell5.canMergeWith(cell6);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board10.getEmptyPositions();
        boolean boolean12 = cell5.equals((java.lang.Object) board10);
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board10);
        boolean boolean14 = board4.equals((java.lang.Object) game13);
        boolean boolean15 = game13.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board16 = game13.getBoard();
        boolean boolean17 = game13.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(board16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test495() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test495");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell4.canMergeWith(cell7);
        boolean boolean10 = cell7.isEmpty();
        int int11 = cell7.getValue();
        java.lang.String str12 = cell7.toString();
        boolean boolean13 = cell7.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
    }

    @Test
    public void test496() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test496");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.lang.String str6 = board5.toString();
        java.lang.String str7 = board5.toString();
        int int8 = board5.getSize();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str7, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test497() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test497");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean7 = game6.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test498() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test498");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean9 = game8.isFull();
        boolean boolean10 = game8.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game8.getBoard();
        boolean boolean12 = game8.isFull();
        ar.edu.unrc.game2048.model.Board board13 = game8.getBoard();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(board13);
    }

    @Test
    public void test499() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test499");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.hasEmptyCells();
        boolean boolean8 = game5.isWinning();
        boolean boolean9 = game5.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test500() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest0.test500");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
    }
}

