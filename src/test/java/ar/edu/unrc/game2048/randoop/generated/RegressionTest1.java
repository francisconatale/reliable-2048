package ar.edu.unrc.game2048.randoop.generated;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest1 {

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
    public void test501() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test501");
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
    public void test502() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test502");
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
        boolean boolean21 = cell0.isEmpty();
        int int22 = cell0.getValue();
        int int23 = cell0.getValue();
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
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
    }

    @Test
    public void test503() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test503");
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
        boolean boolean15 = game13.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test504() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test504");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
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
    public void test505() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test505");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertNotNull(board9);
    }

    @Test
    public void test506() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test506");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test507() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test507");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isLosing();
        int int5 = game1.getScore();
        boolean boolean6 = game1.isLosing();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test508() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test508");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board1.getEmptyPositions();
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
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test509() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test509");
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
        ar.edu.unrc.game2048.model.Direction direction15 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult16 = board5.move(direction15);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 100 + "'", int8 == 100);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test510() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test510");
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
        ar.edu.unrc.game2048.model.Direction direction11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult12 = board10.move(direction11);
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
        org.junit.Assert.assertNotNull(board10);
    }

    @Test
    public void test511() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test511");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.isLosing();
        boolean boolean8 = cell0.equals((java.lang.Object) game6);
        ar.edu.unrc.game2048.model.Direction direction9 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean10 = game6.move(direction9);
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
    }

    @Test
    public void test512() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test512");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board2.getEmptyPositions();
        int int4 = board2.getSize();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test513() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test513");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board1.getEmptyPositions();
        int int6 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board1.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 52 + "'", int6 == 52);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test514() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test514");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean11 = board9.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board9);
        ar.edu.unrc.game2048.model.Cell cell15 = board12.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int18 = cell17.getValue();
        boolean boolean19 = cell16.canMergeWith(cell17);
        boolean boolean20 = cell15.canMergeWith(cell16);
        java.lang.String str21 = cell15.toString();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) (short) 1, (int) ' ', cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 32) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
    }

    @Test
    public void test515() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test515");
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
        int int19 = board4.getSize();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 52 + "'", int19 == 52);
    }

    @Test
    public void test516() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test516");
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
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner19 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game(board17, tileSpawner19);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test517() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test517");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
    }

    @Test
    public void test518() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test518");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board6);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board6.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board6, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test519() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test519");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        boolean boolean1 = game0.isFull();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        boolean boolean4 = game0.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test520() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test520");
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
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int14 = cell13.getValue();
        boolean boolean15 = cell12.canMergeWith(cell13);
        int int16 = cell13.getValue();
        boolean boolean17 = cell7.canMergeWith(cell13);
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
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test521() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test521");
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
        java.lang.String str21 = board19.toString();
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
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str21, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test522() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test522");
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
        int int12 = cell7.getValue();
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test523() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test523");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int4 = cell3.getValue();
        boolean boolean5 = cell2.canMergeWith(cell3);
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
        boolean boolean20 = cell2.equals((java.lang.Object) boolean19);
        boolean boolean21 = cell0.canMergeWith(cell2);
        java.lang.Object obj22 = null;
        boolean boolean23 = cell0.equals(obj22);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test524() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test524");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board3.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test525() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test525");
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
        boolean boolean16 = game13.isFull();
        boolean boolean17 = game13.isWinning();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test526() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test526");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        int int5 = board3.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Cell cell9 = board6.getCell((int) (byte) 1, (int) (byte) 0);
        java.lang.Class<?> wildcardClass10 = cell9.getClass();
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test527() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test527");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        boolean boolean4 = game1.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test528() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test528");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.isFull();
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
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test529() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test529");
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
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        java.lang.String str13 = cell11.toString();
        boolean boolean15 = cell11.equals((java.lang.Object) (byte) 0);
        int int16 = cell11.getValue();
        java.lang.String str17 = cell11.toString();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell18 = cell7.mergeWith(cell11);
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
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
    }

    @Test
    public void test530() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test530");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board4);
        int int10 = game9.getScore();
        boolean boolean11 = game9.isWinning();
        java.lang.Class<?> wildcardClass12 = game9.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test531() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test531");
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
    public void test532() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test532");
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
        boolean boolean24 = cell1.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test533() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test533");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult6 = board3.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
    }

    @Test
    public void test534() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test534");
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
        java.lang.String str20 = cell0.toString();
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
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test535() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test535");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.isEmpty();
        boolean boolean5 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell6.canMergeWith(cell7);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet12 = board11.getEmptyPositions();
        boolean boolean13 = cell6.equals((java.lang.Object) board11);
        ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board11);
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board(board11);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        board11.setCell((int) (short) 0, (int) (short) 1, cell18);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet21 = board11.getEmptyPositions();
        boolean boolean22 = cell0.equals((java.lang.Object) positionSet21);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(positionSet12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(positionSet21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test536() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test536");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        int int4 = game3.getScore();
        boolean boolean5 = game3.isFull();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test537() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test537");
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
        java.lang.Class<?> wildcardClass16 = board4.getClass();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(wildcardClass16);
    }

    @Test
    public void test538() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test538");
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
        int int22 = board19.getSize();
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
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 4 + "'", int22 == 4);
    }

    @Test
    public void test539() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test539");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isLosing();
        ar.edu.unrc.game2048.model.Board board7 = game5.getBoard();
        boolean boolean8 = game5.isFull();
        boolean boolean9 = game5.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test540() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test540");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
    }

    @Test
    public void test541() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test541");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.hasEmptyCells();
        boolean boolean4 = game1.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test542() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test542");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        boolean boolean7 = game1.hasEmptyCells();
        boolean boolean8 = game1.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test543() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test543");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board5.getEmptyPositions();
        java.lang.String str8 = board5.toString();
        ar.edu.unrc.game2048.model.Cell cell12 = new ar.edu.unrc.game2048.model.Cell(4);
        boolean boolean14 = cell12.equals((java.lang.Object) 10.0f);
        // The following exception was thrown during execution in test generation
        try {
            board5.setCell(100, 300, cell12);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 300) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str8, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test544() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test544");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean5 = game4.isWinning();
        boolean boolean6 = game4.isFull();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test545() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test545");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean6 = game5.isFull();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test546() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test546");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test547() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test547");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board2.getSize();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board2);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell8 = board2.getCell((int) (byte) 100, (int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, -1) is outside the 1x1 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test548() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test548");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int12 = cell11.getValue();
        boolean boolean13 = cell10.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board15.getEmptyPositions();
        boolean boolean17 = cell10.equals((java.lang.Object) board15);
        boolean boolean18 = cell10.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) (short) -1, (int) (short) 10, cell10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 10) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test549() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test549");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        boolean boolean7 = cell4.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int13 = cell12.getValue();
        boolean boolean14 = cell8.canMergeWith(cell12);
        boolean boolean15 = cell8.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell16 = cell4.mergeWith(cell8);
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
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test550() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test550");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board5);
        java.lang.Object obj10 = null;
        boolean boolean11 = board9.equals(obj10);
        int int12 = board9.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner13 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board9, tileSpawner13);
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
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 52 + "'", int12 == 52);
    }

    @Test
    public void test551() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test551");
        ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) ' ');
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str3 = cell2.toString();
        java.lang.String str4 = cell2.toString();
        boolean boolean6 = cell2.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board7);
        boolean boolean9 = game8.isLosing();
        boolean boolean10 = cell2.equals((java.lang.Object) game8);
        int int11 = cell2.getValue();
        boolean boolean12 = cell1.canMergeWith(cell2);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board13);
        ar.edu.unrc.game2048.model.Board board15 = game14.getBoard();
        java.lang.String str16 = board15.toString();
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board15);
        ar.edu.unrc.game2048.model.Game game18 = new ar.edu.unrc.game2048.model.Game(board17);
        boolean boolean19 = cell2.equals((java.lang.Object) board17);
        java.lang.String str20 = cell2.toString();
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "." + "'", str3, ".");
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str16, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
    }

    @Test
    public void test552() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test552");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Cell cell8 = board5.getCell(10, (int) (byte) 0);
        java.lang.String str9 = cell8.toString();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
    }

    @Test
    public void test553() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test553");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell8.canMergeWith(cell9);
        boolean boolean12 = cell7.canMergeWith(cell8);
        boolean boolean13 = cell7.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell14 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = cell7.canMergeWith(cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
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
    }

    @Test
    public void test554() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test554");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        boolean boolean6 = game2.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean8 = game2.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test555() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test555");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        int int7 = board5.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board5.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test556() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test556");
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
        ar.edu.unrc.game2048.model.Cell cell23 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean24 = cell1.canMergeWith(cell23);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: other no puede ser null");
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
    }

    @Test
    public void test557() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test557");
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
        int int19 = cell8.getValue();
        int int20 = cell8.getValue();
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
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
    }

    @Test
    public void test558() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test558");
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
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board12);
        ar.edu.unrc.game2048.model.Board board14 = game13.getBoard();
        boolean boolean15 = game13.isLosing();
        ar.edu.unrc.game2048.model.Board board16 = game13.getBoard();
        boolean boolean17 = cell0.equals((java.lang.Object) game13);
        boolean boolean18 = cell0.isEmpty();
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
        org.junit.Assert.assertNotNull(board14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(board16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test559() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test559");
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
        int int14 = cell7.getValue();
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
    }

    @Test
    public void test560() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test560");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
    }

    @Test
    public void test561() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test561");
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
        java.lang.Object obj11 = null;
        boolean boolean12 = cell7.equals(obj11);
        int int13 = cell7.getValue();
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test562() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test562");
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
        boolean boolean18 = cell0.isEmpty();
        java.lang.String str19 = cell0.toString();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
    }

    @Test
    public void test563() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test563");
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
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board3.getEmptyPositions();
        java.lang.Class<?> wildcardClass12 = positionSet11.getClass();
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test564() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test564");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        int int10 = board9.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board9.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
        org.junit.Assert.assertNotNull(positionSet11);
    }

    @Test
    public void test565() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test565");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isLosing();
        boolean boolean4 = game1.hasEmptyCells();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test566() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test566");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        boolean boolean4 = board1.equals((java.lang.Object) (-1L));
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int8 = cell7.getValue();
        boolean boolean9 = cell6.canMergeWith(cell7);
        int int10 = cell7.getValue();
        boolean boolean11 = cell7.isEmpty();
        int int12 = cell7.getValue();
        boolean boolean13 = cell7.isEmpty();
        boolean boolean14 = board1.equals((java.lang.Object) boolean13);
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test567() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test567");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        int int7 = board5.getSize();
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board5.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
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
    public void test568() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test568");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isWinning();
        boolean boolean8 = game5.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test569() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test569");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        boolean boolean4 = game1.isFull();
        int int5 = game1.getScore();
        boolean boolean6 = game1.isFull();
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
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test570() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test570");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board5);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test571() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test571");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        boolean boolean1 = game0.isWinning();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game0.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(board3);
    }

    @Test
    public void test572() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test572");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean5 = game4.isWinning();
        boolean boolean6 = game4.isLosing();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test573() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test573");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.hasEmptyCells();
        boolean boolean7 = game5.hasEmptyCells();
        boolean boolean8 = game5.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test574() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test574");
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
        ar.edu.unrc.game2048.model.Board board12 = game6.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet13 = board12.getEmptyPositions();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(board12);
        org.junit.Assert.assertNotNull(positionSet13);
    }

    @Test
    public void test575() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test575");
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
        boolean boolean21 = cell0.isEmpty();
        boolean boolean22 = cell0.isEmpty();
        int int23 = cell0.getValue();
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
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
    }

    @Test
    public void test576() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test576");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean4 = board2.equals((java.lang.Object) (-1.0f));
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Score score6 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5, score6, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test577() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test577");
        ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) ' ');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        int int5 = game3.getScore();
        boolean boolean6 = game3.isFull();
        boolean boolean7 = game3.isFull();
        ar.edu.unrc.game2048.model.Board board8 = game3.getBoard();
        boolean boolean9 = cell1.equals((java.lang.Object) board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board10);
        boolean boolean12 = game11.isFull();
        boolean boolean13 = game11.isLosing();
        ar.edu.unrc.game2048.model.Board board14 = game11.getBoard();
        java.lang.String str15 = board14.toString();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board14.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board14);
        boolean boolean18 = board8.equals((java.lang.Object) board14);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(board14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test578() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test578");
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
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test579() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test579");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(300);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean4 = game3.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 300 + "'", int2 == 300);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test580() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test580");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        boolean boolean6 = game1.isWinning();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test581() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test581");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4);
        java.lang.Class<?> wildcardClass7 = game6.getClass();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test582() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test582");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        int int9 = board4.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet10 = board4.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
        org.junit.Assert.assertNotNull(positionSet10);
    }

    @Test
    public void test583() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test583");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        int int10 = board9.getSize();
        ar.edu.unrc.game2048.model.Score score11 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner12 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board9, score11, tileSpawner12);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 52 + "'", int10 == 52);
    }

    @Test
    public void test584() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test584");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = board2.getSize();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean7 = board5.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board5);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet9 = board8.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board8);
        int int11 = board10.getSize();
        boolean boolean12 = board2.equals((java.lang.Object) int11);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner13 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner13);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(positionSet9);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test585() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test585");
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
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell15 = board4.getCell(300, 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (300, 0) is outside the 100x100 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
    }

    @Test
    public void test586() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test586");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        boolean boolean4 = game1.isFull();
        int int5 = game1.getScore();
        boolean boolean6 = game1.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test587() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test587");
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
        java.lang.String str17 = cell13.toString();
        boolean boolean18 = cell13.isEmpty();
        boolean boolean19 = cell13.isEmpty();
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
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test588() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test588");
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
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game16 = new ar.edu.unrc.game2048.model.Game(board15);
        boolean boolean17 = game16.hasEmptyCells();
        boolean boolean18 = game16.isFull();
        boolean boolean19 = game16.isWinning();
        ar.edu.unrc.game2048.model.Board board20 = game16.getBoard();
        ar.edu.unrc.game2048.model.Game game21 = new ar.edu.unrc.game2048.model.Game(board20);
        boolean boolean22 = board5.equals((java.lang.Object) game21);
        ar.edu.unrc.game2048.model.Game game23 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean24 = game23.hasEmptyCells();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(board20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
    }

    @Test
    public void test589() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test589");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
    }

    @Test
    public void test590() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test590");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(positionSet6);
    }

    @Test
    public void test591() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test591");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.String str7 = cell1.toString();
        java.lang.Class<?> wildcardClass8 = cell1.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test592() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test592");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        boolean boolean8 = game7.isLosing();
        ar.edu.unrc.game2048.model.Board board9 = game7.getBoard();
        int int10 = board9.getSize();
        boolean boolean11 = board1.equals((java.lang.Object) int10);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test593() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test593");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int12 = cell11.getValue();
        java.lang.String str13 = cell11.toString();
        java.lang.String str14 = cell11.toString();
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game16 = new ar.edu.unrc.game2048.model.Game(board15);
        boolean boolean17 = game16.hasEmptyCells();
        int int18 = game16.getScore();
        boolean boolean19 = game16.isFull();
        boolean boolean20 = cell11.equals((java.lang.Object) boolean19);
        // The following exception was thrown during execution in test generation
        try {
            board8.setCell(300, (-1), cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (300, -1) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test594() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test594");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board2.getEmptyPositions();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner4 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner4);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(positionSet3);
    }

    @Test
    public void test595() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test595");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        boolean boolean7 = game1.hasEmptyCells();
        boolean boolean8 = game1.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test596() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test596");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner9);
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
    public void test597() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test597");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.hasEmptyCells();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
    }

    @Test
    public void test598() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test598");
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
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board12);
        boolean boolean14 = game13.isFull();
        ar.edu.unrc.game2048.model.Board board15 = game13.getBoard();
        boolean boolean16 = game13.isFull();
        boolean boolean17 = cell7.equals((java.lang.Object) game13);
        boolean boolean18 = cell7.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test599() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test599");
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
        boolean boolean22 = board12.equals((java.lang.Object) (byte) -1);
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
    }

    @Test
    public void test600() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test600");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell9 = board5.getCell(1, (int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 35) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test601() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test601");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board3);
        boolean boolean7 = board5.equals((java.lang.Object) (-1));
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board5.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(positionSet8);
    }

    @Test
    public void test602() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test602");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        boolean boolean1 = game0.isWinning();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell6 = board3.getCell((int) (short) 10, (int) (byte) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(board3);
    }

    @Test
    public void test603() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test603");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.isFull();
        boolean boolean8 = game6.hasEmptyCells();
        boolean boolean9 = game6.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test604() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test604");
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
        boolean boolean20 = cell0.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test605() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test605");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.lang.String str5 = board4.toString();
        java.lang.Class<?> wildcardClass6 = board4.getClass();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str5, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test606() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test606");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell4 = board1.getCell((int) '4', (int) (short) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
    }

    @Test
    public void test607() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test607");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        java.lang.String str6 = cell4.toString();
        int int7 = cell4.getValue();
        boolean boolean8 = cell4.isEmpty();
        int int9 = cell4.getValue();
        boolean boolean10 = cell0.canMergeWith(cell4);
        java.lang.String str11 = cell0.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
    }

    @Test
    public void test608() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test608");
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
        ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board11);
        boolean boolean13 = game12.isLosing();
        boolean boolean14 = game12.isFull();
        boolean boolean15 = game12.isLosing();
        boolean boolean16 = game12.isWinning();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test609() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test609");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board3);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertNotNull(positionSet6);
    }

    @Test
    public void test610() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test610");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.lang.String str3 = board2.toString();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean5 = game4.isWinning();
        boolean boolean6 = game4.hasEmptyCells();
        boolean boolean7 = game4.isWinning();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test611() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test611");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell((int) '#');
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cell value must be a power of 2 greater than 1: 35");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test612() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test612");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        int int4 = game1.getScore();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        boolean boolean7 = board5.equals((java.lang.Object) 'a');
        ar.edu.unrc.game2048.model.Score score8 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner9 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board5, score8, tileSpawner9);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test613() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test613");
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
        boolean boolean21 = cell0.equals((java.lang.Object) (short) 0);
        int int22 = cell0.getValue();
        java.lang.String str23 = cell0.toString();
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
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
    }

    @Test
    public void test614() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test614");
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
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board13);
        ar.edu.unrc.game2048.model.Board board15 = game14.getBoard();
        boolean boolean16 = game14.isLosing();
        ar.edu.unrc.game2048.model.Board board17 = game14.getBoard();
        boolean boolean18 = cell6.equals((java.lang.Object) board17);
        java.lang.String str19 = board17.toString();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(board17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str19, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test615() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test615");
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
        ar.edu.unrc.game2048.model.Board board19 = new ar.edu.unrc.game2048.model.Board(board17);
        ar.edu.unrc.game2048.model.Direction direction20 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult21 = board19.move(direction20);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 52 + "'", int15 == 52);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test616() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test616");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        int int5 = board3.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell8 = board3.getCell((int) (byte) -1, 97);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 97) is outside the 1x1 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 1 + "'", int5 == 1);
    }

    @Test
    public void test617() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test617");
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
        boolean boolean19 = cell0.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
    }

    @Test
    public void test618() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test618");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board4.getEmptyPositions();
        int int7 = board4.getSize();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test619() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test619");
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
        boolean boolean18 = game17.hasEmptyCells();
        int int19 = game17.getScore();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test620() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test620");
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
        ar.edu.unrc.game2048.model.Board board20 = game12.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner21 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game22 = new ar.edu.unrc.game2048.model.Game(board20, tileSpawner21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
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
        org.junit.Assert.assertNotNull(board20);
    }

    @Test
    public void test621() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test621");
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
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board12);
        ar.edu.unrc.game2048.model.Board board14 = game13.getBoard();
        java.lang.String str15 = board14.toString();
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board14);
        boolean boolean17 = cell7.equals((java.lang.Object) board16);
        boolean boolean18 = cell7.isEmpty();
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
        org.junit.Assert.assertNotNull(board14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test622() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test622");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean8 = board6.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Cell cell12 = board9.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board9);
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board13);
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game(board13);
        int int16 = game15.getScore();
        boolean boolean17 = board1.equals((java.lang.Object) game15);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
    }

    @Test
    public void test623() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test623");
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
        java.lang.String str19 = cell9.toString();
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
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test624() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test624");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.hasEmptyCells();
        boolean boolean5 = game1.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test625() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test625");
        ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(4);
        boolean boolean3 = cell1.equals((java.lang.Object) 10.0f);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test626() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test626");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Cell cell8 = board5.getCell(10, (int) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = cell8.mergeWith(cell9);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
    }

    @Test
    public void test627() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test627");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        int int4 = game2.getScore();
        boolean boolean5 = game2.isLosing();
        int int6 = game2.getScore();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
    }

    @Test
    public void test628() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test628");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        boolean boolean4 = cell0.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.isLosing();
        boolean boolean8 = cell0.equals((java.lang.Object) game6);
        boolean boolean9 = game6.isFull();
        boolean boolean10 = game6.isLosing();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test629() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test629");
        ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(4);
        boolean boolean3 = cell1.equals((java.lang.Object) 10.0f);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int6 = cell5.getValue();
        boolean boolean7 = cell4.canMergeWith(cell5);
        int int8 = cell5.getValue();
        boolean boolean9 = cell5.isEmpty();
        int int10 = cell5.getValue();
        java.lang.String str11 = cell5.toString();
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str13 = cell12.toString();
        java.lang.String str14 = cell12.toString();
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean18 = board16.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell21 = board16.getCell((int) '#', 10);
        boolean boolean22 = cell12.equals((java.lang.Object) '#');
        boolean boolean23 = cell5.canMergeWith(cell12);
        boolean boolean24 = cell1.canMergeWith(cell5);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
    }

    @Test
    public void test630() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test630");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        boolean boolean6 = game1.isLosing();
        boolean boolean7 = game1.hasEmptyCells();
        boolean boolean8 = game1.isFull();
        int int9 = game1.getScore();
        ar.edu.unrc.game2048.model.Direction direction10 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean11 = game1.move(direction10);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test631() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test631");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isFull();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test632() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test632");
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
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board12);
        boolean boolean14 = game13.isFull();
        ar.edu.unrc.game2048.model.Board board15 = game13.getBoard();
        boolean boolean16 = game13.isFull();
        boolean boolean17 = cell7.equals((java.lang.Object) game13);
        int int18 = game13.getScore();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test633() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test633");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        int int7 = cell1.getValue();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board8);
        boolean boolean10 = game9.hasEmptyCells();
        boolean boolean11 = game9.isFull();
        boolean boolean12 = game9.isWinning();
        ar.edu.unrc.game2048.model.Board board13 = game9.getBoard();
        java.lang.String str14 = board13.toString();
        java.lang.String str15 = board13.toString();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board13.getEmptyPositions();
        boolean boolean17 = cell1.equals((java.lang.Object) board13);
        int int18 = cell1.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(board13);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str14, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str15, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
    }

    @Test
    public void test634() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test634");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        boolean boolean1 = game0.isFull();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.hasEmptyCells();
        int int7 = game5.getScore();
        boolean boolean8 = game5.isFull();
        boolean boolean9 = game5.hasEmptyCells();
        int int10 = game5.getScore();
        boolean boolean11 = game5.isWinning();
        ar.edu.unrc.game2048.model.Board board12 = game5.getBoard();
        boolean boolean13 = board3.equals((java.lang.Object) game5);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(board12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test635() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test635");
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
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board12);
        boolean boolean14 = game13.isFull();
        ar.edu.unrc.game2048.model.Board board15 = game13.getBoard();
        boolean boolean16 = game13.isFull();
        boolean boolean17 = cell7.equals((java.lang.Object) game13);
        boolean boolean18 = game13.hasEmptyCells();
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
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
    }

    @Test
    public void test636() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test636");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        boolean boolean7 = game1.hasEmptyCells();
        boolean boolean8 = game1.hasEmptyCells();
        boolean boolean9 = game1.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test637() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test637");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        int int6 = board4.getSize();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board4);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test638() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test638");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board4, tileSpawner7);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test639() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test639");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isWinning();
        boolean boolean5 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board6 = game1.getBoard();
        boolean boolean7 = game1.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test640() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test640");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int1 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int4 = cell3.getValue();
        boolean boolean5 = cell2.canMergeWith(cell3);
        boolean boolean6 = cell2.isEmpty();
        boolean boolean7 = cell2.isEmpty();
        boolean boolean8 = cell0.canMergeWith(cell2);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test641() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test641");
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
        int int13 = cell7.getValue();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int16 = cell15.getValue();
        boolean boolean17 = cell14.canMergeWith(cell15);
        boolean boolean18 = cell14.isEmpty();
        boolean boolean19 = cell7.canMergeWith(cell14);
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
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test642() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test642");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test643() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test643");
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
        int int15 = board13.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner16 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board13, tileSpawner16);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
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
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 97 + "'", int15 == 97);
    }

    @Test
    public void test644() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test644");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 1);
        java.lang.String str2 = board1.toString();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean5 = game4.isLosing();
        ar.edu.unrc.game2048.model.Board board6 = game4.getBoard();
        boolean boolean7 = board1.equals((java.lang.Object) game4);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+\n|     |\n+-----+\n" + "'", str2, "+-----+\n|     |\n+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test645() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test645");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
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
        boolean boolean17 = cell4.canMergeWith(cell13);
        java.lang.String str18 = cell4.toString();
        boolean boolean19 = board3.equals((java.lang.Object) str18);
        ar.edu.unrc.game2048.model.Direction direction20 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult21 = board3.move(direction20);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test646() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test646");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board3);
        boolean boolean7 = board5.equals((java.lang.Object) (-1));
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean9 = game8.isWinning();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test647() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test647");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 1);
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
    public void test648() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test648");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        ar.edu.unrc.game2048.model.Direction direction3 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean4 = game1.move(direction3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test649() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test649");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean4 = board2.equals((java.lang.Object) (-1.0f));
        int int5 = board2.getSize();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board2.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
    }

    @Test
    public void test650() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test650");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        boolean boolean5 = game1.isLosing();
        boolean boolean6 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board7 = game1.getBoard();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
    }

    @Test
    public void test651() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test651");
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
        java.lang.String str16 = cell1.toString();
        int int17 = cell1.getValue();
        boolean boolean18 = cell1.isEmpty();
        int int19 = cell1.getValue();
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
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "." + "'", str16, ".");
        org.junit.Assert.assertTrue("'" + int17 + "' != '" + 0 + "'", int17 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test652() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test652");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        int int6 = board4.getSize();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
    }

    @Test
    public void test653() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test653");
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
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int16 = cell15.getValue();
        boolean boolean17 = cell14.canMergeWith(cell15);
        int int18 = cell15.getValue();
        boolean boolean19 = cell15.isEmpty();
        int int20 = cell15.getValue();
        int int21 = cell15.getValue();
        java.lang.Class<?> wildcardClass22 = cell15.getClass();
        boolean boolean23 = cell0.equals((java.lang.Object) wildcardClass22);
        java.lang.String str24 = cell0.toString();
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
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertNotNull(wildcardClass22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
    }

    @Test
    public void test654() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test654");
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
        int int11 = board10.getSize();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str15 = cell14.toString();
        int int16 = cell14.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board10.setCell(300, 2048, cell14);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (300, 2048) is outside the 52x52 board");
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
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 52 + "'", int11 == 52);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test655() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test655");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board5.getEmptyPositions();
        java.lang.String str8 = board5.toString();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell11 = board5.getCell(2048, 2048);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (2048, 2048) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str8, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test656() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test656");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        int int4 = game3.getScore();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test657() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test657");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board8);
        ar.edu.unrc.game2048.model.Cell cell13 = board8.getCell(0, (int) '#');
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell13);
    }

    @Test
    public void test658() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test658");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Score score7 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6, score7, tileSpawner8);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test659() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test659");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4);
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
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test660() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test660");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        boolean boolean4 = board1.equals((java.lang.Object) 4);
        java.lang.Class<?> wildcardClass5 = board1.getClass();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test661() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test661");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        boolean boolean5 = board2.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board2.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test662() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test662");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        boolean boolean8 = game7.hasEmptyCells();
        int int9 = game7.getScore();
        boolean boolean10 = game7.isLosing();
        boolean boolean11 = board5.equals((java.lang.Object) game7);
        int int12 = game7.getScore();
        int int13 = game7.getScore();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test663() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test663");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.hasEmptyCells();
        boolean boolean5 = game1.hasEmptyCells();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test664() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test664");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean12 = board10.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board10);
        ar.edu.unrc.game2048.model.Cell cell16 = board13.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int19 = cell18.getValue();
        boolean boolean20 = cell17.canMergeWith(cell18);
        boolean boolean21 = cell16.canMergeWith(cell17);
        java.lang.String str22 = cell16.toString();
        // The following exception was thrown during execution in test generation
        try {
            board3.setCell(97, (int) (byte) 0, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (97, 0) is outside the 52x52 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
    }

    @Test
    public void test665() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test665");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board7 = game3.getBoard();
        boolean boolean8 = game3.isLosing();
        boolean boolean9 = board1.equals((java.lang.Object) game3);
        int int10 = game3.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test666() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test666");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board9);
        boolean boolean11 = board5.equals((java.lang.Object) board9);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test667() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test667");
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
        int int12 = board1.getSize();
        boolean boolean14 = board1.equals((java.lang.Object) 100L);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 100 + "'", int12 == 100);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
    }

    @Test
    public void test668() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test668");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell8.canMergeWith(cell9);
        boolean boolean12 = cell7.canMergeWith(cell8);
        boolean boolean13 = cell7.isEmpty();
        boolean boolean14 = cell7.isEmpty();
        java.lang.String str15 = cell7.toString();
        int int16 = cell7.getValue();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
    }

    @Test
    public void test669() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test669");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        java.lang.String str2 = cell0.toString();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean6 = board4.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell9 = board4.getCell((int) '#', 10);
        boolean boolean10 = cell0.equals((java.lang.Object) '#');
        java.lang.String str11 = cell0.toString();
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean15 = board13.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Cell cell18 = board13.getCell((int) '#', 10);
        int int19 = cell18.getValue();
        boolean boolean20 = cell0.canMergeWith(cell18);
        java.lang.String str21 = cell18.toString();
        boolean boolean22 = cell18.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
    }

    @Test
    public void test670() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test670");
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
        int int13 = board12.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet14 = board12.getEmptyPositions();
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
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 52 + "'", int13 == 52);
        org.junit.Assert.assertNotNull(positionSet14);
    }

    @Test
    public void test671() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test671");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        boolean boolean7 = game1.isWinning();
        boolean boolean8 = game1.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test672() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test672");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        int int4 = board3.getSize();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 52 + "'", int4 == 52);
    }

    @Test
    public void test673() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test673");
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
        int int12 = cell7.getValue();
        int int13 = cell7.getValue();
        boolean boolean14 = cell7.isEmpty();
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test674() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test674");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board4);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
    }

    @Test
    public void test675() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test675");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 100);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test676() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test676");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isLosing();
        int int7 = game5.getScore();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test677() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test677");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.hasEmptyCells();
        boolean boolean4 = game2.isFull();
        boolean boolean5 = game2.hasEmptyCells();
        boolean boolean6 = cell0.equals((java.lang.Object) boolean5);
        int int7 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
    }

    @Test
    public void test678() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test678");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int4 = cell3.getValue();
        boolean boolean5 = cell2.canMergeWith(cell3);
        int int6 = cell3.getValue();
        boolean boolean7 = cell3.isEmpty();
        int int8 = cell3.getValue();
        int int9 = cell3.getValue();
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board10);
        boolean boolean12 = game11.hasEmptyCells();
        boolean boolean13 = game11.isFull();
        boolean boolean14 = game11.isWinning();
        ar.edu.unrc.game2048.model.Board board15 = game11.getBoard();
        java.lang.String str16 = board15.toString();
        java.lang.String str17 = board15.toString();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet18 = board15.getEmptyPositions();
        boolean boolean19 = cell3.equals((java.lang.Object) board15);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell20 = cell0.mergeWith(cell3);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertEquals("'" + str16 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str16, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str17, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test679() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test679");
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
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet15 = board5.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner17 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game18 = new ar.edu.unrc.game2048.model.Game(board16, tileSpawner17);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertNotNull(positionSet15);
    }

    @Test
    public void test680() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test680");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board2.getEmptyPositions();
        org.junit.Assert.assertNotNull(positionSet3);
    }

    @Test
    public void test681() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test681");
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
        int int11 = cell1.getValue();
        java.lang.String str12 = cell1.toString();
        java.lang.Class<?> wildcardClass13 = cell1.getClass();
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
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertNotNull(wildcardClass13);
    }

    @Test
    public void test682() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test682");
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
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell24 = board21.getCell(52, (int) (short) 0);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (52, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(board19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
    }

    @Test
    public void test683() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test683");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        boolean boolean3 = board1.equals((java.lang.Object) 100.0f);
        int int4 = board1.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test684() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test684");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        java.lang.Class<?> wildcardClass6 = game5.getClass();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(wildcardClass6);
    }

    @Test
    public void test685() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test685");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        boolean boolean7 = cell0.isEmpty();
        boolean boolean8 = cell0.isEmpty();
        boolean boolean9 = cell0.isEmpty();
        java.lang.String str10 = cell0.toString();
        boolean boolean11 = cell0.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test686() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test686");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        java.lang.String str3 = board1.toString();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.hasEmptyCells();
        boolean boolean7 = game5.isFull();
        boolean boolean8 = game5.isWinning();
        ar.edu.unrc.game2048.model.Board board9 = game5.getBoard();
        boolean boolean10 = game5.isLosing();
        boolean boolean11 = board1.equals((java.lang.Object) game5);
        int int12 = game5.getScore();
        boolean boolean13 = game5.isLosing();
        org.junit.Assert.assertEquals("'" + str3 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str3, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test687() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test687");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean9 = game8.isFull();
        boolean boolean10 = game8.isFull();
        boolean boolean11 = game8.hasEmptyCells();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test688() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test688");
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
        boolean boolean18 = game17.hasEmptyCells();
        boolean boolean19 = game17.isWinning();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test689() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test689");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board8);
        boolean boolean11 = game10.isFull();
        boolean boolean12 = game10.isWinning();
        int int13 = game10.getScore();
        ar.edu.unrc.game2048.model.Direction direction14 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean15 = game10.move(direction14);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test690() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test690");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board6);
        int int10 = game9.getScore();
        boolean boolean11 = game9.isWinning();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test691() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test691");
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
        boolean boolean16 = game13.hasEmptyCells();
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
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test692() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test692");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean6 = board4.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        boolean boolean8 = board2.equals((java.lang.Object) board7);
        java.lang.String str9 = board2.toString();
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "+-----+\n|     |\n+-----+\n" + "'", str9, "+-----+\n|     |\n+-----+\n");
    }

    @Test
    public void test693() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test693");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean3 = cell0.canMergeWith(cell2);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test694() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test694");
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
        java.lang.Class<?> wildcardClass12 = game8.getClass();
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 100 + "'", int2 == 100);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(wildcardClass12);
    }

    @Test
    public void test695() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test695");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.hasEmptyCells();
        int int5 = game3.getScore();
        boolean boolean6 = game3.isFull();
        boolean boolean7 = game3.hasEmptyCells();
        int int8 = game3.getScore();
        ar.edu.unrc.game2048.model.Board board9 = game3.getBoard();
        boolean boolean10 = board1.equals((java.lang.Object) game3);
        ar.edu.unrc.game2048.model.Board board11 = game3.getBoard();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
    }

    @Test
    public void test696() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test696");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        int int7 = board5.getSize();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board5);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
    }

    @Test
    public void test697() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test697");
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
        java.lang.Object obj11 = null;
        boolean boolean12 = cell7.equals(obj11);
        java.lang.String str13 = cell7.toString();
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
    }

    @Test
    public void test698() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test698");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        ar.edu.unrc.game2048.model.Direction direction4 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean5 = game1.move(direction4);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
    }

    @Test
    public void test699() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test699");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board2.getSize();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board2);
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board2.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
    }

    @Test
    public void test700() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test700");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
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
        boolean boolean17 = cell4.canMergeWith(cell13);
        java.lang.String str18 = cell4.toString();
        boolean boolean19 = board3.equals((java.lang.Object) str18);
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game(board3);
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
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test701() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test701");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        boolean boolean5 = game2.isLosing();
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
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
    }

    @Test
    public void test702() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test702");
        ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(4);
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
        int int19 = cell2.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell20 = cell1.mergeWith(cell2);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: 4 and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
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
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
    }

    @Test
    public void test703() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test703");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int10 = cell9.getValue();
        boolean boolean11 = cell8.canMergeWith(cell9);
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int13 = cell12.getValue();
        boolean boolean14 = cell8.canMergeWith(cell12);
        boolean boolean15 = cell8.isEmpty();
        boolean boolean16 = cell8.isEmpty();
        board5.setCell(0, 0, cell8);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test704() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test704");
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
        boolean boolean18 = game17.hasEmptyCells();
        boolean boolean19 = game17.isFull();
        boolean boolean20 = game17.hasEmptyCells();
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
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
    }

    @Test
    public void test705() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test705");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board6.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertNotNull(positionSet7);
    }

    @Test
    public void test706() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test706");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isLosing();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isWinning();
        boolean boolean5 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board6 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board7 = game1.getBoard();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell10 = board7.getCell(300, 52);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (300, 52) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(board7);
    }

    @Test
    public void test707() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test707");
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
        ar.edu.unrc.game2048.model.Board board13 = game8.getBoard();
        boolean boolean14 = game8.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(board13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
    }

    @Test
    public void test708() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test708");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board8);
        boolean boolean11 = game10.isFull();
        boolean boolean12 = game10.isWinning();
        int int13 = game10.getScore();
        boolean boolean14 = game10.isFull();
        boolean boolean15 = game10.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
    }

    @Test
    public void test709() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test709");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board7 = game5.getBoard();
        boolean boolean8 = game5.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test710() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test710");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        int int5 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Cell cell9 = board3.getCell(10, (int) (short) 1);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertNotNull(cell9);
    }

    @Test
    public void test711() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test711");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isFull();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test712() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test712");
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) -1);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Board size must be positive: -1");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
    }

    @Test
    public void test713() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test713");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        boolean boolean4 = cell0.isEmpty();
        java.lang.Class<?> wildcardClass5 = cell0.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test714() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test714");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = game2.getScore();
        ar.edu.unrc.game2048.model.Board board4 = game2.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        boolean boolean6 = game2.hasEmptyCells();
        boolean boolean7 = game2.isFull();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test715() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test715");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board3);
        boolean boolean8 = board3.equals((java.lang.Object) (byte) -1);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test716() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test716");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board1.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board9);
        boolean boolean11 = board1.equals((java.lang.Object) board9);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test717() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test717");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        boolean boolean3 = game1.isFull();
        boolean boolean4 = game1.hasEmptyCells();
        boolean boolean5 = game1.isFull();
        boolean boolean6 = game1.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test718() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test718");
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
        ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board11);
        boolean boolean13 = game12.isLosing();
        boolean boolean14 = game12.isFull();
        boolean boolean15 = game12.isWinning();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test719() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test719");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        boolean boolean3 = game1.isWinning();
        boolean boolean4 = game1.hasEmptyCells();
        java.lang.Class<?> wildcardClass5 = game1.getClass();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(wildcardClass5);
    }

    @Test
    public void test720() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test720");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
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
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test721() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test721");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(52);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        int int3 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board1.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board1.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(positionSet6);
    }

    @Test
    public void test722() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test722");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        int int5 = board1.getSize();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        int int7 = board6.getSize();
        int int8 = board6.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet9 = board6.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score10 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board6, score10, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 52 + "'", int5 == 52);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 52 + "'", int7 == 52);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
        org.junit.Assert.assertNotNull(positionSet9);
    }

    @Test
    public void test723() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test723");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        boolean boolean5 = board2.equals((java.lang.Object) ".");
        java.lang.String str6 = board2.toString();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+\n|     |\n+-----+\n" + "'", str6, "+-----+\n|     |\n+-----+\n");
    }

    @Test
    public void test724() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test724");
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
        ar.edu.unrc.game2048.model.Direction direction17 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult18 = board16.move(direction17);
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
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(board16);
    }

    @Test
    public void test725() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test725");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 1);
        int int2 = board1.getSize();
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner3 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1, tileSpawner3);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 1 + "'", int2 == 1);
    }

    @Test
    public void test726() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test726");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        boolean boolean6 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board7 = game1.getBoard();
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
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
    }

    @Test
    public void test727() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test727");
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
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board5.getEmptyPositions();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(positionSet10);
        org.junit.Assert.assertNotNull(positionSet11);
    }

    @Test
    public void test728() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test728");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        boolean boolean6 = game1.isWinning();
        ar.edu.unrc.game2048.model.Board board7 = game1.getBoard();
        ar.edu.unrc.game2048.model.Direction direction8 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult9 = board7.move(direction8);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
    }

    @Test
    public void test729() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test729");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        boolean boolean1 = game0.isFull();
        boolean boolean2 = game0.isFull();
        boolean boolean3 = game0.hasEmptyCells();
        boolean boolean4 = game0.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + false + "'", boolean1 == false);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test730() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test730");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        java.lang.Class<?> wildcardClass7 = board3.getClass();
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test731() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test731");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        java.lang.String str6 = board4.toString();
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
        int int20 = cell16.getValue();
        int int21 = cell16.getValue();
        int int22 = cell16.getValue();
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) (short) 10, 0, cell16);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str6, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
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
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
    }

    @Test
    public void test732() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test732");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board4);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test733() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test733");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int5 = cell4.getValue();
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str8 = cell7.toString();
        java.lang.String str9 = cell7.toString();
        boolean boolean11 = cell7.equals((java.lang.Object) (byte) 0);
        int int12 = cell7.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell13 = cell0.mergeWith(cell7);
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
        org.junit.Assert.assertEquals("'" + str8 + "' != '" + "." + "'", str8, ".");
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test734() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test734");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.hasEmptyCells();
        int int3 = game1.getScore();
        boolean boolean4 = game1.isFull();
        boolean boolean5 = game1.hasEmptyCells();
        int int6 = game1.getScore();
        boolean boolean7 = game1.isWinning();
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
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test735() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test735");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board8);
        ar.edu.unrc.game2048.model.Score score10 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner11 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board8, score10, tileSpawner11);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test736() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test736");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        int int4 = cell1.getValue();
        boolean boolean5 = cell1.isEmpty();
        int int6 = cell1.getValue();
        java.lang.String str7 = cell1.toString();
        int int8 = cell1.getValue();
        int int9 = cell1.getValue();
        int int10 = cell1.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test737() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test737");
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
        java.lang.String str20 = cell15.toString();
        boolean boolean21 = cell15.isEmpty();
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
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "." + "'", str20, ".");
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
    }

    @Test
    public void test738() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test738");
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
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board4);
        java.lang.String str14 = board4.toString();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str14, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test739() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test739");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.hasEmptyCells();
        boolean boolean4 = game2.isFull();
        boolean boolean5 = game2.hasEmptyCells();
        boolean boolean6 = cell0.equals((java.lang.Object) boolean5);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean10 = board8.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board(board8);
        int int12 = board11.getSize();
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board13);
        ar.edu.unrc.game2048.model.Board board15 = game14.getBoard();
        boolean boolean16 = game14.isLosing();
        boolean boolean17 = game14.isLosing();
        boolean boolean18 = board11.equals((java.lang.Object) boolean17);
        boolean boolean19 = cell0.equals((java.lang.Object) boolean17);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 52 + "'", int12 == 52);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
    }

    @Test
    public void test740() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test740");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        int int2 = cell1.getValue();
        boolean boolean3 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board5.getEmptyPositions();
        boolean boolean7 = cell0.equals((java.lang.Object) board5);
        int int8 = board5.getSize();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 52 + "'", int8 == 52);
    }

    @Test
    public void test741() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test741");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        boolean boolean4 = board1.equals((java.lang.Object) (-1L));
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        boolean boolean8 = game7.isFull();
        ar.edu.unrc.game2048.model.Board board9 = game7.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = game7.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board10.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board10);
        boolean boolean13 = board1.equals((java.lang.Object) board12);
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertNotNull(positionSet11);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
    }

    @Test
    public void test742() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test742");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board2);
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        java.lang.String str7 = board6.toString();
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 1 + "'", int4 == 1);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "+-----+\n|     |\n+-----+\n" + "'", str7, "+-----+\n|     |\n+-----+\n");
    }

    @Test
    public void test743() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test743");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = board2.getSize();
        ar.edu.unrc.game2048.model.Score score4 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board2, score4, tileSpawner5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 4 + "'", int3 == 4);
    }

    @Test
    public void test744() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test744");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        int int3 = game1.getScore();
        boolean boolean4 = game1.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        boolean boolean8 = game7.hasEmptyCells();
        int int9 = game7.getScore();
        boolean boolean10 = game7.isLosing();
        boolean boolean11 = board5.equals((java.lang.Object) game7);
        ar.edu.unrc.game2048.model.Board board12 = game7.getBoard();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(board12);
    }

    @Test
    public void test745() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test745");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        boolean boolean3 = board1.equals((java.lang.Object) false);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Cell cell7 = board4.getCell(1, 1);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Score score9 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board4, score9, tileSpawner10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(cell7);
    }

    @Test
    public void test746() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test746");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        int int4 = game3.getScore();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Direction direction6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult7 = board5.move(direction6);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test747() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test747");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        boolean boolean3 = game1.isLosing();
        int int4 = game1.getScore();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game1.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
    }

    @Test
    public void test748() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test748");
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
        int int12 = cell7.getValue();
        java.lang.String str13 = cell7.toString();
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
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertEquals("'" + str13 + "' != '" + "." + "'", str13, ".");
    }

    @Test
    public void test749() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test749");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean2 = game1.isFull();
        ar.edu.unrc.game2048.model.Board board3 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board4 = game1.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game1.getBoard();
        int int6 = game1.getScore();
        boolean boolean7 = game1.isFull();
        int int8 = game1.getScore();
        ar.edu.unrc.game2048.model.Board board9 = game1.getBoard();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(board9);
    }

    @Test
    public void test750() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test750");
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
        boolean boolean12 = game8.isWinning();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test751() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest1.test751");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Game game1 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board2 = game1.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board2.getEmptyPositions();
        java.lang.Class<?> wildcardClass4 = board2.getClass();
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertNotNull(wildcardClass4);
    }
}

