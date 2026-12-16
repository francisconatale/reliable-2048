package ar.edu.unrc.game2048.randoop.generated;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class RegressionTest6 {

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
    public void test3001() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3001");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.view.GameView gameView5 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController6 = new ar.edu.unrc.game2048.controller.GameController(game4, gameView5);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(positionSet3);
    }

    @Test
    public void test3002() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3002");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board10 = game9.getBoard();
        boolean boolean11 = game9.isLosing();
        boolean boolean12 = game9.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board13 = game9.getBoard();
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board13);
        int int15 = board14.getSize();
        int int16 = board14.getSize();
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game(board14);
        boolean boolean18 = board4.equals((java.lang.Object) game17);
        boolean boolean19 = game17.isWinning();
        java.lang.Class<?> wildcardClass20 = game17.getClass();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(board13);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertNotNull(wildcardClass20);
    }

    @Test
    public void test3003() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3003");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        int int6 = game3.getScore();
        boolean boolean7 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board8 = game3.getBoard();
        ar.edu.unrc.game2048.model.Score score9 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner10 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board8, score9, tileSpawner10);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
    }

    @Test
    public void test3004() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3004");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        int int6 = game5.getScore();
        boolean boolean7 = game5.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test3005() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3005");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        boolean boolean4 = board0.equals((java.lang.Object) 10.0d);
        java.lang.Object obj5 = null;
        boolean boolean6 = board0.equals(obj5);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell7.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell14.canMergeWith(cell15);
        boolean boolean17 = cell15.isEmpty();
        java.lang.String str18 = cell15.toString();
        int int19 = cell15.getValue();
        boolean boolean20 = cell11.canMergeWith(cell15);
        boolean boolean21 = cell15.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean23 = cell22.isEmpty();
        java.lang.String str24 = cell22.toString();
        boolean boolean25 = cell22.isEmpty();
        boolean boolean26 = cell15.equals((java.lang.Object) boolean25);
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean29 = cell27.canMergeWith(cell28);
        boolean boolean31 = cell27.equals((java.lang.Object) ".");
        boolean boolean32 = cell15.canMergeWith(cell27);
        boolean boolean33 = board0.equals((java.lang.Object) boolean32);
        ar.edu.unrc.game2048.model.Game game34 = new ar.edu.unrc.game2048.model.Game(board0);
        int int35 = game34.getScore();
        boolean boolean36 = game34.isLosing();
        boolean boolean37 = game34.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test3006() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3006");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        boolean boolean10 = cell8.isEmpty();
        boolean boolean11 = cell8.isEmpty();
        boolean boolean13 = cell8.equals((java.lang.Object) (byte) 0);
        boolean boolean14 = board6.equals((java.lang.Object) cell8);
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
        boolean boolean27 = cell24.isEmpty();
        boolean boolean29 = cell24.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell30 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        boolean boolean32 = cell24.canMergeWith(cell30);
        boolean boolean33 = cell20.canMergeWith(cell24);
        boolean boolean34 = cell20.isEmpty();
        boolean boolean35 = cell8.canMergeWith(cell20);
        ar.edu.unrc.game2048.model.Board board37 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet38 = board37.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board39 = new ar.edu.unrc.game2048.model.Board(board37);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet40 = board39.getEmptyPositions();
        java.lang.Object obj41 = null;
        boolean boolean42 = board39.equals(obj41);
        ar.edu.unrc.game2048.model.Board board43 = new ar.edu.unrc.game2048.model.Board(board39);
        boolean boolean44 = cell20.equals((java.lang.Object) board39);
        boolean boolean45 = board2.equals((java.lang.Object) board39);
        ar.edu.unrc.game2048.model.Board board46 = new ar.edu.unrc.game2048.model.Board(board2);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet47 = board2.getEmptyPositions();
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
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
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(positionSet38);
        org.junit.Assert.assertNotNull(positionSet40);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(positionSet47);
    }

    @Test
    public void test3007() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3007");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        int int4 = board1.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        ar.edu.unrc.game2048.model.Board board7 = game5.getBoard();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 35 + "'", int4 == 35);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(board7);
    }

    @Test
    public void test3008() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3008");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        int int7 = game5.getScore();
        boolean boolean8 = cell0.equals((java.lang.Object) game5);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board11);
        boolean boolean13 = cell10.equals((java.lang.Object) board11);
        boolean boolean14 = cell9.canMergeWith(cell10);
        java.lang.String str15 = cell10.toString();
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        boolean boolean19 = cell17.isEmpty();
        boolean boolean20 = cell17.isEmpty();
        boolean boolean22 = cell17.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str24 = cell23.toString();
        boolean boolean25 = cell17.canMergeWith(cell23);
        int int26 = cell17.getValue();
        boolean boolean27 = cell10.canMergeWith(cell17);
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean30 = cell28.canMergeWith(cell29);
        int int31 = cell28.getValue();
        boolean boolean32 = cell17.canMergeWith(cell28);
        boolean boolean33 = cell28.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean36 = cell34.canMergeWith(cell35);
        boolean boolean37 = cell35.isEmpty();
        boolean boolean38 = cell35.isEmpty();
        boolean boolean40 = cell35.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell41 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str42 = cell41.toString();
        boolean boolean43 = cell35.canMergeWith(cell41);
        java.lang.String str44 = cell35.toString();
        int int45 = cell35.getValue();
        int int46 = cell35.getValue();
        ar.edu.unrc.game2048.model.Game game47 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board48 = game47.getBoard();
        boolean boolean49 = game47.isLosing();
        boolean boolean50 = game47.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board51 = game47.getBoard();
        ar.edu.unrc.game2048.model.Board board52 = new ar.edu.unrc.game2048.model.Board(board51);
        int int53 = board51.getSize();
        ar.edu.unrc.game2048.model.Board board54 = new ar.edu.unrc.game2048.model.Board(board51);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet55 = board51.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet56 = board51.getEmptyPositions();
        boolean boolean57 = cell35.equals((java.lang.Object) board51);
        int int58 = cell35.getValue();
        boolean boolean59 = cell35.isEmpty();
        boolean boolean60 = cell28.canMergeWith(cell35);
        boolean boolean61 = cell0.canMergeWith(cell28);
        boolean boolean62 = cell28.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell63 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean64 = cell63.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell65 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell66 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean67 = cell65.canMergeWith(cell66);
        boolean boolean68 = cell66.isEmpty();
        boolean boolean69 = cell66.isEmpty();
        boolean boolean70 = cell66.isEmpty();
        boolean boolean71 = cell63.canMergeWith(cell66);
        int int72 = cell63.getValue();
        java.lang.String str73 = cell63.toString();
        ar.edu.unrc.game2048.model.Board board75 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Game game76 = new ar.edu.unrc.game2048.model.Game();
        int int77 = game76.getScore();
        boolean boolean78 = game76.hasEmptyCells();
        boolean boolean79 = game76.isWinning();
        boolean boolean80 = board75.equals((java.lang.Object) game76);
        ar.edu.unrc.game2048.model.Board board81 = new ar.edu.unrc.game2048.model.Board(board75);
        ar.edu.unrc.game2048.model.Game game82 = new ar.edu.unrc.game2048.model.Game();
        int int83 = game82.getScore();
        boolean boolean84 = game82.hasEmptyCells();
        boolean boolean85 = game82.isWinning();
        ar.edu.unrc.game2048.model.Board board86 = game82.getBoard();
        int int87 = board86.getSize();
        int int88 = board86.getSize();
        ar.edu.unrc.game2048.model.Cell cell91 = board86.getCell((int) (byte) 1, 0);
        boolean boolean92 = cell91.isEmpty();
        java.lang.String str93 = cell91.toString();
        int int94 = cell91.getValue();
        boolean boolean95 = board81.equals((java.lang.Object) cell91);
        boolean boolean96 = cell63.canMergeWith(cell91);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell97 = cell28.mergeWith(cell63);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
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
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertEquals("'" + str15 + "' != '" + "." + "'", str15, ".");
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + true + "'", boolean19 == true);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 0 + "'", int46 == 0);
        org.junit.Assert.assertNotNull(board48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertNotNull(board51);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 4 + "'", int53 == 4);
        org.junit.Assert.assertNotNull(positionSet55);
        org.junit.Assert.assertNotNull(positionSet56);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 0 + "'", int58 == 0);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertNotNull(cell63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertNotNull(cell65);
        org.junit.Assert.assertNotNull(cell66);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + int72 + "' != '" + 0 + "'", int72 == 0);
        org.junit.Assert.assertEquals("'" + str73 + "' != '" + "." + "'", str73, ".");
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + 0 + "'", int77 == 0);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + true + "'", boolean78 == true);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertTrue("'" + int83 + "' != '" + 0 + "'", int83 == 0);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + true + "'", boolean84 == true);
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertNotNull(board86);
        org.junit.Assert.assertTrue("'" + int87 + "' != '" + 4 + "'", int87 == 4);
        org.junit.Assert.assertTrue("'" + int88 + "' != '" + 4 + "'", int88 == 4);
        org.junit.Assert.assertNotNull(cell91);
// flaky "1) test3008(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertTrue("'" + boolean92 + "' != '" + true + "'", boolean92 == true);
        org.junit.Assert.assertEquals("'" + str93 + "' != '" + "." + "'", str93, ".");
        org.junit.Assert.assertTrue("'" + int94 + "' != '" + 0 + "'", int94 == 0);
        org.junit.Assert.assertTrue("'" + boolean95 + "' != '" + false + "'", boolean95 == false);
        org.junit.Assert.assertTrue("'" + boolean96 + "' != '" + false + "'", boolean96 == false);
    }

    @Test
    public void test3009() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3009");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell5 = board0.getCell(100, 4);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (100, 4) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
    }

    @Test
    public void test3010() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3010");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isWinning();
        boolean boolean7 = game0.isWinning();
        boolean boolean8 = game0.isWinning();
        boolean boolean9 = game0.hasEmptyCells();
        int int10 = game0.getScore();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3011() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3011");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        boolean boolean4 = game2.isLosing();
        boolean boolean5 = game2.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board6 = game2.getBoard();
        boolean boolean8 = board6.equals((java.lang.Object) (byte) -1);
        boolean boolean9 = board1.equals((java.lang.Object) boolean8);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game();
        int int11 = game10.getScore();
        ar.edu.unrc.game2048.model.Board board12 = game10.getBoard();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board12);
        int int14 = board12.getSize();
        int int15 = board12.getSize();
        boolean boolean16 = board1.equals((java.lang.Object) board12);
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board12);
        int int18 = board17.getSize();
        java.lang.String str19 = board17.toString();
        ar.edu.unrc.game2048.model.Score score20 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner21 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game22 = new ar.edu.unrc.game2048.model.Game(board17, score20, tileSpawner21);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(board12);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 4 + "'", int18 == 4);
// flaky "2) test3011(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertEquals("'" + str19 + "' != '" + "+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n" + "'", str19, "+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test3012() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3012");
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
        ar.edu.unrc.game2048.model.Board board35 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board36 = new ar.edu.unrc.game2048.model.Board(board35);
        boolean boolean37 = cell34.equals((java.lang.Object) board35);
        boolean boolean38 = cell33.canMergeWith(cell34);
        int int39 = cell33.getValue();
        board1.setCell(0, 0, cell33);
        ar.edu.unrc.game2048.model.Game game41 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean42 = game41.hasEmptyCells();
        int int43 = game41.getScore();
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
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + int39 + "' != '" + 0 + "'", int39 == 0);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
    }

    @Test
    public void test3013() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3013");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isFull();
        boolean boolean8 = game5.isFull();
        boolean boolean9 = game5.isWinning();
        int int10 = game5.getScore();
        boolean boolean11 = game5.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test3014() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3014");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isFull();
        ar.edu.unrc.game2048.model.Board board8 = game5.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board10);
        boolean boolean12 = board8.equals((java.lang.Object) game11);
        ar.edu.unrc.game2048.model.Board board13 = game11.getBoard();
        boolean boolean14 = game11.isLosing();
        boolean boolean15 = game11.isLosing();
        boolean boolean16 = game11.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(board13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
    }

    @Test
    public void test3015() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3015");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        int int4 = board2.getSize();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        boolean boolean8 = cell5.equals((java.lang.Object) (-1.0f));
        boolean boolean9 = cell5.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell5.canMergeWith(cell10);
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
        java.lang.String str24 = cell21.toString();
        int int25 = cell21.getValue();
        boolean boolean26 = cell17.canMergeWith(cell21);
        boolean boolean27 = cell5.canMergeWith(cell21);
        boolean boolean28 = board2.equals((java.lang.Object) cell21);
        boolean boolean29 = cell21.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell30 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        boolean boolean33 = cell30.equals((java.lang.Object) (-1.0f));
        int int34 = cell30.getValue();
        ar.edu.unrc.game2048.model.Game game35 = new ar.edu.unrc.game2048.model.Game();
        int int36 = game35.getScore();
        boolean boolean37 = game35.isLosing();
        boolean boolean38 = cell30.equals((java.lang.Object) boolean37);
        boolean boolean39 = cell30.isEmpty();
        boolean boolean40 = cell21.equals((java.lang.Object) cell30);
        java.lang.String str41 = cell21.toString();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(cell10);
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
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertTrue("'" + int36 + "' != '" + 0 + "'", int36 == 0);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
    }

    @Test
    public void test3016() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3016");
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
        int int16 = cell6.getValue();
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board18 = game17.getBoard();
        boolean boolean19 = game17.isLosing();
        boolean boolean20 = game17.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board21 = game17.getBoard();
        ar.edu.unrc.game2048.model.Board board22 = game17.getBoard();
        boolean boolean23 = cell6.equals((java.lang.Object) board22);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner24 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game25 = new ar.edu.unrc.game2048.model.Game(board22, tileSpawner24);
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
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertNotNull(board18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertNotNull(board21);
        org.junit.Assert.assertNotNull(board22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
    }

    @Test
    public void test3017() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3017");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        int int5 = game0.getScore();
        boolean boolean6 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board7 = game0.getBoard();
        boolean boolean8 = game0.hasEmptyCells();
        boolean boolean9 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board10 = game0.getBoard();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(board10);
    }

    @Test
    public void test3018() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3018");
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
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game();
        int int16 = game15.getScore();
        boolean boolean17 = game15.hasEmptyCells();
        boolean boolean18 = game15.isWinning();
        ar.edu.unrc.game2048.model.Board board19 = game15.getBoard();
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game(board19);
        boolean boolean21 = cell12.equals((java.lang.Object) board19);
        boolean boolean22 = cell12.isEmpty();
        boolean boolean23 = cell12.isEmpty();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(board19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
    }

    @Test
    public void test3019() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3019");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.isWinning();
        boolean boolean3 = game0.isLosing();
        boolean boolean4 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board5 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        int int9 = board7.getSize();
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
        int int25 = cell22.getValue();
        board7.setCell((int) (short) 10, (int) (byte) 10, cell22);
        boolean boolean27 = board5.equals((java.lang.Object) (byte) 10);
        ar.edu.unrc.game2048.model.Board board28 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean30 = board28.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet31 = board28.getEmptyPositions();
        int int32 = board28.getSize();
        ar.edu.unrc.game2048.model.Game game33 = new ar.edu.unrc.game2048.model.Game(board28);
        boolean boolean34 = game33.isLosing();
        boolean boolean35 = game33.isLosing();
        boolean boolean36 = game33.isFull();
        int int37 = game33.getScore();
        boolean boolean38 = board5.equals((java.lang.Object) int37);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 52 + "'", int9 == 52);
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
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(positionSet31);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 4 + "'", int32 == 4);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
    }

    @Test
    public void test3020() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3020");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        boolean boolean5 = cell0.isEmpty();
        java.lang.String str6 = cell0.toString();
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
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        boolean boolean20 = cell18.isEmpty();
        int int21 = cell18.getValue();
        boolean boolean22 = cell8.canMergeWith(cell18);
        boolean boolean23 = cell0.canMergeWith(cell8);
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
        ar.edu.unrc.game2048.model.Cell cell46 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell47 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean48 = cell46.canMergeWith(cell47);
        boolean boolean49 = cell43.canMergeWith(cell47);
        ar.edu.unrc.game2048.model.Cell cell50 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell51 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean52 = cell50.canMergeWith(cell51);
        boolean boolean53 = cell51.isEmpty();
        boolean boolean54 = cell51.isEmpty();
        boolean boolean56 = cell51.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell57 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str58 = cell57.toString();
        boolean boolean59 = cell51.canMergeWith(cell57);
        boolean boolean60 = cell47.canMergeWith(cell51);
        boolean boolean61 = cell47.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell62 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell63 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean64 = cell62.canMergeWith(cell63);
        boolean boolean65 = cell63.isEmpty();
        boolean boolean66 = cell47.canMergeWith(cell63);
        boolean boolean67 = cell25.canMergeWith(cell63);
        boolean boolean68 = cell8.canMergeWith(cell63);
        ar.edu.unrc.game2048.model.Board board70 = new ar.edu.unrc.game2048.model.Board((int) '#');
        ar.edu.unrc.game2048.model.Game game71 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board72 = game71.getBoard();
        boolean boolean73 = game71.isLosing();
        boolean boolean74 = game71.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board75 = game71.getBoard();
        boolean boolean77 = board75.equals((java.lang.Object) (byte) -1);
        boolean boolean78 = board70.equals((java.lang.Object) boolean77);
        boolean boolean79 = cell8.equals((java.lang.Object) board70);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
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
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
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
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertNotNull(cell63);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertNotNull(board72);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
        org.junit.Assert.assertNotNull(board75);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
    }

    @Test
    public void test3021() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3021");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board4.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board4);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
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
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean33 = cell31.canMergeWith(cell32);
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean36 = cell34.canMergeWith(cell35);
        boolean boolean37 = cell31.canMergeWith(cell35);
        java.lang.String str38 = cell35.toString();
        boolean boolean39 = cell24.canMergeWith(cell35);
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str41 = cell40.toString();
        boolean boolean43 = cell40.equals((java.lang.Object) (-1.0f));
        boolean boolean44 = cell40.isEmpty();
        boolean boolean45 = cell40.isEmpty();
        boolean boolean46 = cell24.canMergeWith(cell40);
        ar.edu.unrc.game2048.model.Game game47 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board48 = game47.getBoard();
        boolean boolean49 = game47.isLosing();
        boolean boolean50 = game47.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board51 = game47.getBoard();
        boolean boolean53 = board51.equals((java.lang.Object) (byte) -1);
        ar.edu.unrc.game2048.model.Game game54 = new ar.edu.unrc.game2048.model.Game(board51);
        ar.edu.unrc.game2048.model.Game game55 = new ar.edu.unrc.game2048.model.Game(board51);
        boolean boolean56 = game55.hasEmptyCells();
        boolean boolean57 = cell24.equals((java.lang.Object) game55);
        ar.edu.unrc.game2048.model.Board board58 = game55.getBoard();
        java.lang.Class<?> wildcardClass59 = game55.getClass();
        boolean boolean60 = board6.equals((java.lang.Object) wildcardClass59);
        ar.edu.unrc.game2048.model.Direction direction61 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult62 = board6.move(direction61);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(positionSet5);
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
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + true + "'", boolean45 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(board48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertNotNull(board51);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(board58);
        org.junit.Assert.assertNotNull(wildcardClass59);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
    }

    @Test
    public void test3022() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3022");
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
        int int15 = cell11.getValue();
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean18 = cell16.canMergeWith(cell17);
        boolean boolean20 = cell16.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean23 = cell21.canMergeWith(cell22);
        boolean boolean24 = cell22.isEmpty();
        boolean boolean25 = cell22.isEmpty();
        boolean boolean27 = cell22.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str29 = cell28.toString();
        boolean boolean30 = cell22.canMergeWith(cell28);
        java.lang.String str31 = cell22.toString();
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell33 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean34 = cell32.canMergeWith(cell33);
        boolean boolean35 = cell33.isEmpty();
        java.lang.String str36 = cell33.toString();
        boolean boolean37 = cell22.canMergeWith(cell33);
        boolean boolean38 = cell16.canMergeWith(cell22);
        boolean boolean39 = cell11.canMergeWith(cell16);
        ar.edu.unrc.game2048.model.Board board41 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board42 = new ar.edu.unrc.game2048.model.Board(board41);
        ar.edu.unrc.game2048.model.Game game43 = new ar.edu.unrc.game2048.model.Game(board42);
        ar.edu.unrc.game2048.model.Game game44 = new ar.edu.unrc.game2048.model.Game(board42);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet45 = board42.getEmptyPositions();
        boolean boolean46 = cell11.equals((java.lang.Object) board42);
        int int47 = cell11.getValue();
        boolean boolean49 = cell11.equals((java.lang.Object) "+-----+-----+-----+-----+\n|    2|     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        ar.edu.unrc.game2048.model.Cell cell50 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell51 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean52 = cell50.canMergeWith(cell51);
        boolean boolean53 = cell51.isEmpty();
        boolean boolean54 = cell51.isEmpty();
        boolean boolean55 = cell51.isEmpty();
        ar.edu.unrc.game2048.model.Board board57 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board58 = new ar.edu.unrc.game2048.model.Board(board57);
        ar.edu.unrc.game2048.model.Board board59 = new ar.edu.unrc.game2048.model.Board(board57);
        ar.edu.unrc.game2048.model.Cell cell62 = board57.getCell(0, (int) ' ');
        boolean boolean63 = cell51.canMergeWith(cell62);
        ar.edu.unrc.game2048.model.Board board65 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet66 = board65.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board67 = new ar.edu.unrc.game2048.model.Board(board65);
        boolean boolean68 = cell62.equals((java.lang.Object) board65);
        boolean boolean69 = cell11.canMergeWith(cell62);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + true + "'", boolean35 == true);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(positionSet45);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + true + "'", boolean55 == true);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertNotNull(positionSet66);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
    }

    @Test
    public void test3023() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3023");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean3 = cell0.equals((java.lang.Object) board1);
        java.lang.String str4 = cell0.toString();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game();
        int int6 = game5.getScore();
        boolean boolean7 = game5.isWinning();
        java.lang.Class<?> wildcardClass8 = game5.getClass();
        boolean boolean9 = cell0.equals((java.lang.Object) game5);
        boolean boolean10 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game();
        int int12 = game11.getScore();
        ar.edu.unrc.game2048.model.Board board13 = game11.getBoard();
        ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board13);
        boolean boolean15 = game14.isWinning();
        boolean boolean16 = game14.isLosing();
        ar.edu.unrc.game2048.model.Board board17 = game14.getBoard();
        ar.edu.unrc.game2048.model.Game game18 = new ar.edu.unrc.game2048.model.Game(board17);
        ar.edu.unrc.game2048.model.Board board19 = new ar.edu.unrc.game2048.model.Board(board17);
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game();
        int int21 = game20.getScore();
        ar.edu.unrc.game2048.model.Board board22 = game20.getBoard();
        ar.edu.unrc.game2048.model.Game game23 = new ar.edu.unrc.game2048.model.Game(board22);
        boolean boolean24 = game23.isWinning();
        boolean boolean25 = game23.isLosing();
        ar.edu.unrc.game2048.model.Board board26 = game23.getBoard();
        ar.edu.unrc.game2048.model.Game game27 = new ar.edu.unrc.game2048.model.Game(board26);
        ar.edu.unrc.game2048.model.Board board28 = new ar.edu.unrc.game2048.model.Board(board26);
        ar.edu.unrc.game2048.model.Board board29 = new ar.edu.unrc.game2048.model.Board(board26);
        ar.edu.unrc.game2048.model.Game game30 = new ar.edu.unrc.game2048.model.Game(board26);
        ar.edu.unrc.game2048.model.Game game31 = new ar.edu.unrc.game2048.model.Game();
        int int32 = game31.getScore();
        ar.edu.unrc.game2048.model.Board board33 = game31.getBoard();
        ar.edu.unrc.game2048.model.Game game34 = new ar.edu.unrc.game2048.model.Game(board33);
        boolean boolean35 = game34.isLosing();
        ar.edu.unrc.game2048.model.Board board36 = game34.getBoard();
        boolean boolean37 = game34.isLosing();
        int int38 = game34.getScore();
        boolean boolean39 = game34.isLosing();
        int int40 = game34.getScore();
        boolean boolean41 = game34.hasEmptyCells();
        boolean boolean42 = board26.equals((java.lang.Object) boolean41);
        ar.edu.unrc.game2048.model.Game game43 = new ar.edu.unrc.game2048.model.Game(board26);
        ar.edu.unrc.game2048.model.Board board44 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board45 = new ar.edu.unrc.game2048.model.Board(board44);
        boolean boolean47 = board45.equals((java.lang.Object) 100L);
        ar.edu.unrc.game2048.model.Board board48 = new ar.edu.unrc.game2048.model.Board(board45);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet49 = board45.getEmptyPositions();
        java.lang.String str50 = board45.toString();
        boolean boolean51 = board26.equals((java.lang.Object) board45);
        java.lang.String str52 = board26.toString();
        boolean boolean53 = board17.equals((java.lang.Object) board26);
        boolean boolean54 = cell0.equals((java.lang.Object) boolean53);
        ar.edu.unrc.game2048.model.Board board55 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean57 = board55.equals((java.lang.Object) 0L);
        boolean boolean59 = board55.equals((java.lang.Object) 10.0d);
        ar.edu.unrc.game2048.model.Cell cell62 = board55.getCell((int) (short) 0, (int) (short) 1);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell63 = cell0.mergeWith(cell62);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(wildcardClass8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(board13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(board17);
        org.junit.Assert.assertTrue("'" + int21 + "' != '" + 0 + "'", int21 == 0);
        org.junit.Assert.assertNotNull(board22);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertNotNull(board26);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(board33);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(board36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertNotNull(positionSet49);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str50, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
// flaky "3) test3023(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertEquals("'" + str52 + "' != '" + "+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str52, "+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertNotNull(cell62);
    }

    @Test
    public void test3024() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3024");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        boolean boolean7 = game5.isLosing();
        boolean boolean8 = game5.isWinning();
        boolean boolean9 = game5.isWinning();
        boolean boolean10 = game5.isFull();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }

    @Test
    public void test3025() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3025");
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
        java.lang.Class<?> wildcardClass10 = game5.getClass();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(wildcardClass10);
    }

    @Test
    public void test3026() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3026");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        int int4 = board3.getSize();
        int int5 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board3);
        int int7 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board3);
        boolean boolean11 = board3.equals((java.lang.Object) "+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet12 = board3.getEmptyPositions();
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 4 + "'", int5 == 4);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 4 + "'", int7 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(positionSet12);
    }

    @Test
    public void test3027() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3027");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.isWinning();
        boolean boolean3 = game0.isLosing();
        boolean boolean4 = game0.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game0.getBoard();
        boolean boolean6 = game0.isLosing();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
    }

    @Test
    public void test3028() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3028");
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
        boolean boolean22 = cell20.isEmpty();
        boolean boolean23 = cell4.canMergeWith(cell20);
        ar.edu.unrc.game2048.model.Game game24 = new ar.edu.unrc.game2048.model.Game();
        int int25 = game24.getScore();
        ar.edu.unrc.game2048.model.Board board26 = game24.getBoard();
        ar.edu.unrc.game2048.model.Game game27 = new ar.edu.unrc.game2048.model.Game(board26);
        boolean boolean28 = game27.isLosing();
        ar.edu.unrc.game2048.model.Board board29 = game27.getBoard();
        int int30 = game27.getScore();
        boolean boolean31 = game27.hasEmptyCells();
        boolean boolean32 = cell20.equals((java.lang.Object) game27);
        ar.edu.unrc.game2048.model.Board board34 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board35 = new ar.edu.unrc.game2048.model.Board(board34);
        ar.edu.unrc.game2048.model.Board board36 = new ar.edu.unrc.game2048.model.Board(board34);
        ar.edu.unrc.game2048.model.Cell cell39 = board34.getCell(0, (int) ' ');
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean41 = cell40.isEmpty();
        java.lang.String str42 = cell40.toString();
        boolean boolean43 = cell40.isEmpty();
        java.lang.String str44 = cell40.toString();
        int int45 = cell40.getValue();
        java.lang.String str46 = cell40.toString();
        boolean boolean47 = cell39.canMergeWith(cell40);
        int int48 = cell40.getValue();
        java.lang.String str49 = cell40.toString();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell50 = cell20.mergeWith(cell40);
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
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(board26);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(board29);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + int45 + "' != '" + 0 + "'", int45 == 0);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + int48 + "' != '" + 0 + "'", int48 == 0);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
    }

    @Test
    public void test3029() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3029");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        boolean boolean4 = game2.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board8 = game6.getBoard();
        java.lang.String str9 = board8.toString();
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board8);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board8.getEmptyPositions();
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertNotNull(board8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str9, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet11);
    }

    @Test
    public void test3030() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3030");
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
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board11);
        int int14 = game13.getScore();
        int int15 = game13.getScore();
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
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
    }

    @Test
    public void test3031() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3031");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 100);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board((int) (byte) 10);
        boolean boolean4 = board1.equals((java.lang.Object) board3);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board3);
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board5);
        boolean boolean7 = game6.isFull();
        int int8 = game6.getScore();
        int int9 = game6.getScore();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
    }

    @Test
    public void test3032() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3032");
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
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet17 = board9.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board18 = new ar.edu.unrc.game2048.model.Board(board9);
        int int19 = board18.getSize();
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str21 = cell20.toString();
        boolean boolean23 = cell20.equals((java.lang.Object) (-1.0f));
        boolean boolean24 = cell20.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean26 = cell20.canMergeWith(cell25);
        int int27 = cell20.getValue();
        int int28 = cell20.getValue();
        boolean boolean29 = cell20.isEmpty();
        boolean boolean30 = cell20.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board33 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board34 = new ar.edu.unrc.game2048.model.Board(board33);
        boolean boolean35 = cell32.equals((java.lang.Object) board33);
        boolean boolean36 = cell31.canMergeWith(cell32);
        ar.edu.unrc.game2048.model.Cell cell37 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell38 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean39 = cell37.canMergeWith(cell38);
        boolean boolean40 = cell38.isEmpty();
        java.lang.String str41 = cell38.toString();
        int int42 = cell38.getValue();
        ar.edu.unrc.game2048.model.Board board43 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board44 = new ar.edu.unrc.game2048.model.Board(board43);
        ar.edu.unrc.game2048.model.Game game45 = new ar.edu.unrc.game2048.model.Game(board44);
        ar.edu.unrc.game2048.model.Board board46 = game45.getBoard();
        ar.edu.unrc.game2048.model.Cell cell47 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell48 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean49 = cell47.canMergeWith(cell48);
        boolean boolean50 = cell48.isEmpty();
        boolean boolean51 = cell48.isEmpty();
        boolean boolean53 = cell48.equals((java.lang.Object) (byte) 0);
        boolean boolean54 = board46.equals((java.lang.Object) cell48);
        boolean boolean55 = cell38.canMergeWith(cell48);
        int int56 = cell48.getValue();
        int int57 = cell48.getValue();
        boolean boolean58 = cell32.canMergeWith(cell48);
        boolean boolean59 = cell20.canMergeWith(cell32);
        boolean boolean60 = board18.equals((java.lang.Object) cell20);
        int int61 = cell20.getValue();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 4 + "'", int16 == 4);
        org.junit.Assert.assertNotNull(positionSet17);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 4 + "'", int19 == 4);
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertTrue("'" + int28 + "' != '" + 0 + "'", int28 == 0);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + true + "'", boolean29 == true);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "." + "'", str41, ".");
        org.junit.Assert.assertTrue("'" + int42 + "' != '" + 0 + "'", int42 == 0);
        org.junit.Assert.assertNotNull(board46);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + true + "'", boolean51 == true);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + int56 + "' != '" + 0 + "'", int56 == 0);
        org.junit.Assert.assertTrue("'" + int57 + "' != '" + 0 + "'", int57 == 0);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertTrue("'" + int61 + "' != '" + 0 + "'", int61 == 0);
    }

    @Test
    public void test3033() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3033");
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
        int int15 = cell11.getValue();
        boolean boolean16 = cell11.isEmpty();
        boolean boolean17 = cell11.isEmpty();
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 0 + "'", int15 == 0);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
    }

    @Test
    public void test3034() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3034");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        boolean boolean4 = cell1.isEmpty();
        boolean boolean5 = cell1.isEmpty();
        java.lang.String str6 = cell1.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
    }

    @Test
    public void test3035() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3035");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (short) 1);
        java.lang.String str2 = board1.toString();
        int int3 = board1.getSize();
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell4.canMergeWith(cell5);
        boolean boolean7 = cell5.isEmpty();
        boolean boolean8 = cell5.isEmpty();
        boolean boolean10 = cell5.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        boolean boolean13 = cell5.canMergeWith(cell11);
        java.lang.String str14 = cell5.toString();
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean17 = cell15.canMergeWith(cell16);
        boolean boolean18 = cell16.isEmpty();
        java.lang.String str19 = cell16.toString();
        boolean boolean20 = cell5.canMergeWith(cell16);
        java.lang.String str21 = cell5.toString();
        boolean boolean22 = cell5.isEmpty();
        boolean boolean23 = board1.equals((java.lang.Object) cell5);
        int int24 = cell5.getValue();
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+\n|     |\n+-----+\n" + "'", str2, "+-----+\n|     |\n+-----+\n");
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 1 + "'", int3 == 1);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertEquals("'" + str14 + "' != '" + "." + "'", str14, ".");
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertEquals("'" + str21 + "' != '" + "." + "'", str21, ".");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
    }

    @Test
    public void test3036() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3036");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        int int2 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell4.isEmpty();
        java.lang.String str7 = cell4.toString();
        int int8 = cell4.getValue();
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
        boolean boolean21 = cell4.canMergeWith(cell14);
        java.lang.String str22 = cell4.toString();
        boolean boolean23 = cell0.canMergeWith(cell4);
        java.lang.String str24 = cell0.toString();
        ar.edu.unrc.game2048.model.Game game25 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board26 = game25.getBoard();
        int int27 = game25.getScore();
        boolean boolean28 = game25.isWinning();
        ar.edu.unrc.game2048.model.Board board29 = game25.getBoard();
        ar.edu.unrc.game2048.model.Cell cell31 = new ar.edu.unrc.game2048.model.Cell(2048);
        boolean boolean32 = cell31.isEmpty();
        boolean boolean33 = board29.equals((java.lang.Object) cell31);
        int int34 = board29.getSize();
        boolean boolean35 = cell0.equals((java.lang.Object) board29);
        ar.edu.unrc.game2048.model.Cell cell36 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell37 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean38 = cell36.canMergeWith(cell37);
        boolean boolean39 = cell37.isEmpty();
        boolean boolean40 = cell37.isEmpty();
        boolean boolean42 = cell37.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell43 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str44 = cell43.toString();
        boolean boolean45 = cell37.canMergeWith(cell43);
        java.lang.String str46 = cell37.toString();
        ar.edu.unrc.game2048.model.Cell cell47 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell48 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean49 = cell47.canMergeWith(cell48);
        boolean boolean50 = cell48.isEmpty();
        java.lang.String str51 = cell48.toString();
        boolean boolean52 = cell37.canMergeWith(cell48);
        boolean boolean53 = cell48.isEmpty();
        boolean boolean54 = cell0.canMergeWith(cell48);
        int int55 = cell48.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertTrue("'" + int2 + "' != '" + 0 + "'", int2 == 0);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertEquals("'" + str7 + "' != '" + "." + "'", str7, ".");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertNotNull(board12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(board26);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(board29);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 4 + "'", int34 == 4);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + true + "'", boolean40 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(cell43);
        org.junit.Assert.assertEquals("'" + str44 + "' != '" + "." + "'", str44, ".");
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertEquals("'" + str51 + "' != '" + "." + "'", str51, ".");
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + int55 + "' != '" + 0 + "'", int55 == 0);
    }

    @Test
    public void test3037() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3037");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean6 = cell0.canMergeWith(cell5);
        int int7 = cell0.getValue();
        int int8 = cell0.getValue();
        java.lang.String str9 = cell0.toString();
        int int10 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + int7 + "' != '" + 0 + "'", int7 == 0);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3038() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3038");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        int int3 = board1.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean6 = game5.isWinning();
        boolean boolean7 = game5.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 52 + "'", int3 == 52);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test3039() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3039");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board2.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game9 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board11 = game10.getBoard();
        boolean boolean12 = game10.isLosing();
        boolean boolean13 = game10.isLosing();
        ar.edu.unrc.game2048.model.Board board14 = game10.getBoard();
        ar.edu.unrc.game2048.model.Board board15 = game10.getBoard();
        boolean boolean16 = board2.equals((java.lang.Object) game10);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(board14);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
    }

    @Test
    public void test3040() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3040");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 100);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board((int) (byte) 10);
        boolean boolean4 = board1.equals((java.lang.Object) board3);
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell10.canMergeWith(cell11);
        boolean boolean13 = cell7.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell14.canMergeWith(cell15);
        boolean boolean17 = cell15.isEmpty();
        java.lang.String str18 = cell15.toString();
        int int19 = cell15.getValue();
        boolean boolean20 = cell11.canMergeWith(cell15);
        boolean boolean21 = cell15.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell22 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean23 = cell22.isEmpty();
        java.lang.String str24 = cell22.toString();
        boolean boolean25 = cell22.isEmpty();
        boolean boolean26 = cell15.equals((java.lang.Object) boolean25);
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean29 = cell27.canMergeWith(cell28);
        boolean boolean31 = cell27.equals((java.lang.Object) ".");
        boolean boolean32 = cell15.canMergeWith(cell27);
        board1.setCell(0, 0, cell27);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet34 = board1.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(cell22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(positionSet34);
    }

    @Test
    public void test3041() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3041");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean6 = board4.equals((java.lang.Object) (byte) -1);
        java.lang.String str7 = board4.toString();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board4);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell11 = board8.getCell((int) '#', (int) (byte) 10);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (35, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
// flaky "4) test3041(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertEquals("'" + str7 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str7, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    2|\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test3042() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3042");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean4 = game3.hasEmptyCells();
        ar.edu.unrc.game2048.model.Direction direction5 = null;
        // The following exception was thrown during execution in test generation
        try {
            boolean boolean6 = game3.move(direction5);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
    }

    @Test
    public void test3043() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3043");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(4);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.isWinning();
        boolean boolean4 = game2.isWinning();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
    }

    @Test
    public void test3044() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3044");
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
        boolean boolean11 = game5.isFull();
        boolean boolean12 = game5.hasEmptyCells();
        int int13 = game5.getScore();
        ar.edu.unrc.game2048.view.GameView gameView14 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController15 = new ar.edu.unrc.game2048.controller.GameController(game5, gameView14);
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
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
    }

    @Test
    public void test3045() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3045");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        boolean boolean10 = cell8.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str12 = cell11.toString();
        boolean boolean14 = cell11.equals((java.lang.Object) (-1.0f));
        boolean boolean15 = cell11.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean17 = cell11.canMergeWith(cell16);
        int int18 = cell11.getValue();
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
        boolean boolean33 = cell11.canMergeWith(cell27);
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean36 = cell34.canMergeWith(cell35);
        boolean boolean37 = cell35.isEmpty();
        boolean boolean38 = cell35.isEmpty();
        boolean boolean40 = cell35.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell41 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str42 = cell41.toString();
        boolean boolean43 = cell35.canMergeWith(cell41);
        int int44 = cell35.getValue();
        java.lang.String str45 = cell35.toString();
        java.lang.Class<?> wildcardClass46 = cell35.getClass();
        boolean boolean47 = cell27.equals((java.lang.Object) wildcardClass46);
        boolean boolean48 = cell8.canMergeWith(cell27);
        // The following exception was thrown during execution in test generation
        try {
            board4.setCell((int) ' ', (int) (short) 0, cell27);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (32, 0) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertEquals("'" + str12 + "' != '" + "." + "'", str12, ".");
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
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
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + true + "'", boolean37 == true);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertEquals("'" + str42 + "' != '" + "." + "'", str42, ".");
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 0 + "'", int44 == 0);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertNotNull(wildcardClass46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
    }

    @Test
    public void test3046() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3046");
        ar.edu.unrc.game2048.model.Cell cell1 = new ar.edu.unrc.game2048.model.Cell(2048);
        boolean boolean2 = cell1.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell4.isEmpty();
        boolean boolean7 = cell4.isEmpty();
        boolean boolean9 = cell4.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str11 = cell10.toString();
        boolean boolean12 = cell4.canMergeWith(cell10);
        int int13 = cell10.getValue();
        boolean boolean14 = cell10.isEmpty();
        boolean boolean15 = cell1.canMergeWith(cell10);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + int13 + "' != '" + 0 + "'", int13 == 0);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
    }

    @Test
    public void test3047() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3047");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        boolean boolean4 = game0.isLosing();
        boolean boolean5 = game0.hasEmptyCells();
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
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
    }

    @Test
    public void test3048() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3048");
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
        ar.edu.unrc.game2048.model.Game game32 = new ar.edu.unrc.game2048.model.Game(board18);
        ar.edu.unrc.game2048.model.Board board33 = game32.getBoard();
        boolean boolean34 = game32.isLosing();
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
        org.junit.Assert.assertNotNull(board33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test3049() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3049");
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
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet11 = board10.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board10);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertNotNull(positionSet11);
    }

    @Test
    public void test3050() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3050");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isFull();
        ar.edu.unrc.game2048.model.Board board7 = game3.getBoard();
        int int8 = board7.getSize();
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str10 = cell9.toString();
        boolean boolean12 = cell9.equals((java.lang.Object) (-1.0f));
        boolean boolean13 = cell9.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell9.canMergeWith(cell14);
        int int16 = cell9.getValue();
        boolean boolean17 = board7.equals((java.lang.Object) cell9);
        java.lang.String str18 = cell9.toString();
        ar.edu.unrc.game2048.model.Board board19 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board20 = new ar.edu.unrc.game2048.model.Board(board19);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        boolean boolean26 = cell24.isEmpty();
        boolean boolean27 = cell24.isEmpty();
        boolean boolean29 = cell24.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell30 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        boolean boolean32 = cell24.canMergeWith(cell30);
        board20.setCell((int) (byte) 1, 0, cell30);
        int int34 = cell30.getValue();
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell36 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean37 = cell35.canMergeWith(cell36);
        boolean boolean39 = cell35.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell41 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean42 = cell40.canMergeWith(cell41);
        boolean boolean43 = cell41.isEmpty();
        boolean boolean44 = cell41.isEmpty();
        boolean boolean46 = cell41.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell47 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str48 = cell47.toString();
        boolean boolean49 = cell41.canMergeWith(cell47);
        java.lang.String str50 = cell41.toString();
        ar.edu.unrc.game2048.model.Cell cell51 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell52 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean53 = cell51.canMergeWith(cell52);
        boolean boolean54 = cell52.isEmpty();
        java.lang.String str55 = cell52.toString();
        boolean boolean56 = cell41.canMergeWith(cell52);
        boolean boolean57 = cell35.canMergeWith(cell41);
        boolean boolean58 = cell30.canMergeWith(cell35);
        ar.edu.unrc.game2048.model.Board board60 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board61 = new ar.edu.unrc.game2048.model.Board(board60);
        ar.edu.unrc.game2048.model.Game game62 = new ar.edu.unrc.game2048.model.Game(board61);
        ar.edu.unrc.game2048.model.Game game63 = new ar.edu.unrc.game2048.model.Game(board61);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet64 = board61.getEmptyPositions();
        boolean boolean65 = cell30.equals((java.lang.Object) board61);
        boolean boolean66 = cell9.canMergeWith(cell30);
        int int67 = cell9.getValue();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertEquals("'" + str18 + "' != '" + "." + "'", str18, ".");
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int34 + "' != '" + 0 + "'", int34 == 0);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertTrue("'" + boolean58 + "' != '" + false + "'", boolean58 == false);
        org.junit.Assert.assertNotNull(positionSet64);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + int67 + "' != '" + 0 + "'", int67 == 0);
    }

    @Test
    public void test3051() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3051");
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
        int int14 = cell1.getValue();
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board16 = game15.getBoard();
        boolean boolean17 = game15.isLosing();
        ar.edu.unrc.game2048.model.Board board18 = game15.getBoard();
        ar.edu.unrc.game2048.model.Game game19 = new ar.edu.unrc.game2048.model.Game(board18);
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game(board18);
        java.lang.String str21 = board18.toString();
        boolean boolean22 = cell1.equals((java.lang.Object) str21);
        java.lang.String str23 = cell1.toString();
        java.lang.String str24 = cell1.toString();
        ar.edu.unrc.game2048.model.Game game25 = new ar.edu.unrc.game2048.model.Game();
        int int26 = game25.getScore();
        ar.edu.unrc.game2048.model.Board board27 = game25.getBoard();
        ar.edu.unrc.game2048.model.Game game28 = new ar.edu.unrc.game2048.model.Game(board27);
        int int29 = board27.getSize();
        ar.edu.unrc.game2048.model.Cell cell30 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str31 = cell30.toString();
        boolean boolean33 = cell30.equals((java.lang.Object) (-1.0f));
        boolean boolean34 = cell30.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean36 = cell30.canMergeWith(cell35);
        int int37 = cell30.getValue();
        ar.edu.unrc.game2048.model.Cell cell38 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell39 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean40 = cell38.canMergeWith(cell39);
        ar.edu.unrc.game2048.model.Cell cell41 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell42 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean43 = cell41.canMergeWith(cell42);
        boolean boolean44 = cell38.canMergeWith(cell42);
        ar.edu.unrc.game2048.model.Cell cell45 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell46 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean47 = cell45.canMergeWith(cell46);
        boolean boolean48 = cell46.isEmpty();
        java.lang.String str49 = cell46.toString();
        int int50 = cell46.getValue();
        boolean boolean51 = cell42.canMergeWith(cell46);
        boolean boolean52 = cell30.canMergeWith(cell46);
        boolean boolean53 = board27.equals((java.lang.Object) cell46);
        boolean boolean54 = cell46.isEmpty();
        java.lang.String str55 = cell46.toString();
        boolean boolean56 = cell1.canMergeWith(cell46);
        java.lang.String str57 = cell46.toString();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 0 + "'", int14 == 0);
        org.junit.Assert.assertNotNull(board16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(board18);
// flaky "5) test3051(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertEquals("'" + str21 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|    4|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str21, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|    4|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertEquals("'" + str23 + "' != '" + "." + "'", str23, ".");
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertNotNull(board27);
        org.junit.Assert.assertTrue("'" + int29 + "' != '" + 4 + "'", int29 == 4);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertEquals("'" + str31 + "' != '" + "." + "'", str31, ".");
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + true + "'", boolean34 == true);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertEquals("'" + str49 + "' != '" + "." + "'", str49, ".");
        org.junit.Assert.assertTrue("'" + int50 + "' != '" + 0 + "'", int50 == 0);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
    }

    @Test
    public void test3052() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3052");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isFull();
        ar.edu.unrc.game2048.model.Board board8 = game5.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(1);
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board10);
        boolean boolean12 = board8.equals((java.lang.Object) game11);
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board8);
        ar.edu.unrc.game2048.model.Direction direction14 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult15 = board8.move(direction14);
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
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test3053() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3053");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isFull();
        ar.edu.unrc.game2048.model.Board board7 = game0.getBoard();
        int int8 = game0.getScore();
        boolean boolean9 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board10 = game0.getBoard();
        boolean boolean11 = game0.isFull();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
    }

    @Test
    public void test3054() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3054");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isWinning();
        boolean boolean7 = game0.isWinning();
        int int8 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board9 = game0.getBoard();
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
    public void test3055() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3055");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board0.toString();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board0);
        java.lang.String str5 = board0.toString();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board0.getEmptyPositions();
        int int8 = board0.getSize();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean16 = cell14.canMergeWith(cell15);
        boolean boolean17 = cell11.canMergeWith(cell15);
        int int18 = cell15.getValue();
        java.lang.String str19 = cell15.toString();
        // The following exception was thrown during execution in test generation
        try {
            board0.setCell((int) (byte) -1, 2048, cell15);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 2048) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str5, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
    }

    @Test
    public void test3056() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3056");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isWinning();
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
    public void test3057() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3057");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        java.lang.String str2 = board0.toString();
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
        board0.setCell((int) (byte) 0, (int) (byte) 1, cell41);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str2, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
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
    public void test3058() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3058");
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
        ar.edu.unrc.game2048.model.Game game17 = new ar.edu.unrc.game2048.model.Game();
        int int18 = game17.getScore();
        ar.edu.unrc.game2048.model.Board board19 = game17.getBoard();
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game(board19);
        boolean boolean21 = game20.isLosing();
        ar.edu.unrc.game2048.model.Board board22 = game20.getBoard();
        boolean boolean23 = game20.isFull();
        ar.edu.unrc.game2048.model.Board board24 = game20.getBoard();
        boolean boolean25 = game20.isLosing();
        boolean boolean26 = game20.hasEmptyCells();
        boolean boolean27 = board9.equals((java.lang.Object) boolean26);
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean30 = cell28.canMergeWith(cell29);
        boolean boolean31 = cell29.isEmpty();
        int int32 = cell29.getValue();
        ar.edu.unrc.game2048.model.Cell cell33 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean35 = cell33.canMergeWith(cell34);
        boolean boolean36 = cell34.isEmpty();
        java.lang.String str37 = cell34.toString();
        int int38 = cell34.getValue();
        ar.edu.unrc.game2048.model.Board board39 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board40 = new ar.edu.unrc.game2048.model.Board(board39);
        java.lang.String str41 = board39.toString();
        boolean boolean42 = cell34.equals((java.lang.Object) str41);
        boolean boolean43 = cell29.canMergeWith(cell34);
        int int44 = cell29.getValue();
        boolean boolean45 = board9.equals((java.lang.Object) cell29);
        ar.edu.unrc.game2048.model.Game game46 = new ar.edu.unrc.game2048.model.Game(board9);
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(positionSet16);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertNotNull(board19);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertNotNull(board22);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(board24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + true + "'", boolean36 == true);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertEquals("'" + str41 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str41, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 0 + "'", int44 == 0);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
    }

    @Test
    public void test3059() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3059");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        int int5 = game3.getScore();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board6.getEmptyPositions();
        int int8 = board6.getSize();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test3060() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3060");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        java.lang.Class<?> wildcardClass2 = board1.getClass();
        org.junit.Assert.assertNotNull(wildcardClass2);
    }

    @Test
    public void test3061() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3061");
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
        ar.edu.unrc.game2048.model.Game game18 = new ar.edu.unrc.game2048.model.Game(board10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet19 = board10.getEmptyPositions();
        java.lang.String str20 = board10.toString();
        java.lang.Class<?> wildcardClass21 = board10.getClass();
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
        org.junit.Assert.assertNotNull(positionSet19);
        org.junit.Assert.assertEquals("'" + str20 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str20, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(wildcardClass21);
    }

    @Test
    public void test3062() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3062");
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
        ar.edu.unrc.game2048.model.Game game39 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board40 = game39.getBoard();
        boolean boolean41 = game39.isLosing();
        boolean boolean42 = game39.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board43 = game39.getBoard();
        boolean boolean45 = board43.equals((java.lang.Object) (byte) -1);
        ar.edu.unrc.game2048.model.Game game46 = new ar.edu.unrc.game2048.model.Game(board43);
        ar.edu.unrc.game2048.model.Game game47 = new ar.edu.unrc.game2048.model.Game(board43);
        boolean boolean48 = game47.hasEmptyCells();
        boolean boolean49 = cell16.equals((java.lang.Object) game47);
        ar.edu.unrc.game2048.model.Cell cell50 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell51 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean52 = cell50.canMergeWith(cell51);
        boolean boolean53 = cell51.isEmpty();
        boolean boolean54 = cell51.isEmpty();
        boolean boolean56 = cell51.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell57 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str58 = cell57.toString();
        boolean boolean59 = cell51.canMergeWith(cell57);
        ar.edu.unrc.game2048.model.Cell cell60 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell61 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean62 = cell60.canMergeWith(cell61);
        ar.edu.unrc.game2048.model.Cell cell63 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell64 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean65 = cell63.canMergeWith(cell64);
        boolean boolean66 = cell60.canMergeWith(cell64);
        ar.edu.unrc.game2048.model.Cell cell67 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell68 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean69 = cell67.canMergeWith(cell68);
        boolean boolean70 = cell68.isEmpty();
        boolean boolean71 = cell68.isEmpty();
        boolean boolean73 = cell68.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell74 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str75 = cell74.toString();
        boolean boolean76 = cell68.canMergeWith(cell74);
        boolean boolean77 = cell64.canMergeWith(cell68);
        boolean boolean78 = cell64.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell79 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell80 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean81 = cell79.canMergeWith(cell80);
        boolean boolean82 = cell80.isEmpty();
        boolean boolean83 = cell64.canMergeWith(cell80);
        boolean boolean84 = cell57.canMergeWith(cell64);
        int int85 = cell64.getValue();
        boolean boolean86 = cell16.canMergeWith(cell64);
        ar.edu.unrc.game2048.model.Cell cell87 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell88 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean89 = cell87.canMergeWith(cell88);
        boolean boolean90 = cell88.isEmpty();
        boolean boolean91 = cell88.isEmpty();
        boolean boolean93 = cell88.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell94 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str95 = cell94.toString();
        boolean boolean96 = cell88.canMergeWith(cell94);
        int int97 = cell94.getValue();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell98 = cell64.mergeWith(cell94);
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
        org.junit.Assert.assertNotNull(board40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertNotNull(board43);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertEquals("'" + str58 + "' != '" + "." + "'", str58, ".");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertNotNull(cell63);
        org.junit.Assert.assertNotNull(cell64);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertNotNull(cell74);
        org.junit.Assert.assertEquals("'" + str75 + "' != '" + "." + "'", str75, ".");
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + boolean77 + "' != '" + false + "'", boolean77 == false);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + true + "'", boolean78 == true);
        org.junit.Assert.assertNotNull(cell79);
        org.junit.Assert.assertNotNull(cell80);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + true + "'", boolean82 == true);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + false + "'", boolean83 == false);
        org.junit.Assert.assertTrue("'" + boolean84 + "' != '" + false + "'", boolean84 == false);
        org.junit.Assert.assertTrue("'" + int85 + "' != '" + 0 + "'", int85 == 0);
        org.junit.Assert.assertTrue("'" + boolean86 + "' != '" + false + "'", boolean86 == false);
        org.junit.Assert.assertNotNull(cell87);
        org.junit.Assert.assertNotNull(cell88);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + false + "'", boolean89 == false);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + true + "'", boolean90 == true);
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + true + "'", boolean91 == true);
        org.junit.Assert.assertTrue("'" + boolean93 + "' != '" + false + "'", boolean93 == false);
        org.junit.Assert.assertNotNull(cell94);
        org.junit.Assert.assertEquals("'" + str95 + "' != '" + "." + "'", str95, ".");
        org.junit.Assert.assertTrue("'" + boolean96 + "' != '" + false + "'", boolean96 == false);
        org.junit.Assert.assertTrue("'" + int97 + "' != '" + 0 + "'", int97 == 0);
    }

    @Test
    public void test3063() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3063");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.hasEmptyCells();
        boolean boolean8 = game0.hasEmptyCells();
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
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
    }

    @Test
    public void test3064() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3064");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean3 = game2.isLosing();
        boolean boolean4 = game2.isFull();
        ar.edu.unrc.game2048.model.Board board5 = game2.getBoard();
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test3065() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3065");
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
        boolean boolean11 = game10.isLosing();
        boolean boolean12 = game10.isLosing();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
    }

    @Test
    public void test3066() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3066");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        boolean boolean4 = game2.isLosing();
        boolean boolean5 = game2.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board6 = game2.getBoard();
        boolean boolean8 = board6.equals((java.lang.Object) (byte) -1);
        boolean boolean9 = board1.equals((java.lang.Object) boolean8);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game();
        int int11 = game10.getScore();
        ar.edu.unrc.game2048.model.Board board12 = game10.getBoard();
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board12);
        int int14 = board12.getSize();
        int int15 = board12.getSize();
        boolean boolean16 = board1.equals((java.lang.Object) board12);
        ar.edu.unrc.game2048.model.Board board17 = new ar.edu.unrc.game2048.model.Board(board12);
        ar.edu.unrc.game2048.model.Game game18 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board19 = game18.getBoard();
        boolean boolean20 = game18.isLosing();
        boolean boolean21 = game18.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board22 = game18.getBoard();
        ar.edu.unrc.game2048.model.Board board23 = new ar.edu.unrc.game2048.model.Board(board22);
        int int24 = board22.getSize();
        ar.edu.unrc.game2048.model.Game game25 = new ar.edu.unrc.game2048.model.Game();
        int int26 = game25.getScore();
        boolean boolean27 = game25.hasEmptyCells();
        boolean boolean28 = game25.isWinning();
        ar.edu.unrc.game2048.model.Board board29 = game25.getBoard();
        boolean boolean30 = board22.equals((java.lang.Object) board29);
        ar.edu.unrc.game2048.model.Game game31 = new ar.edu.unrc.game2048.model.Game(board29);
        boolean boolean32 = board17.equals((java.lang.Object) game31);
        ar.edu.unrc.game2048.model.Board board33 = new ar.edu.unrc.game2048.model.Board(board17);
        ar.edu.unrc.game2048.model.Board board37 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell41 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean42 = cell40.canMergeWith(cell41);
        boolean boolean43 = cell41.isEmpty();
        boolean boolean44 = cell41.isEmpty();
        boolean boolean46 = cell41.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell47 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str48 = cell47.toString();
        boolean boolean49 = cell41.canMergeWith(cell47);
        java.lang.String str50 = cell41.toString();
        ar.edu.unrc.game2048.model.Cell cell51 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell52 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean53 = cell51.canMergeWith(cell52);
        boolean boolean54 = cell52.isEmpty();
        java.lang.String str55 = cell52.toString();
        boolean boolean56 = cell41.canMergeWith(cell52);
        ar.edu.unrc.game2048.model.Board board58 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board59 = new ar.edu.unrc.game2048.model.Board(board58);
        ar.edu.unrc.game2048.model.Board board60 = new ar.edu.unrc.game2048.model.Board(board58);
        ar.edu.unrc.game2048.model.Game game61 = new ar.edu.unrc.game2048.model.Game(board58);
        ar.edu.unrc.game2048.model.Board board62 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean64 = board62.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet65 = board62.getEmptyPositions();
        int int66 = board62.getSize();
        ar.edu.unrc.game2048.model.Game game67 = new ar.edu.unrc.game2048.model.Game(board62);
        ar.edu.unrc.game2048.model.Board board68 = new ar.edu.unrc.game2048.model.Board(board62);
        ar.edu.unrc.game2048.model.Game game69 = new ar.edu.unrc.game2048.model.Game(board62);
        boolean boolean70 = board58.equals((java.lang.Object) game69);
        boolean boolean71 = cell52.equals((java.lang.Object) board58);
        boolean boolean72 = cell52.isEmpty();
        board37.setCell(35, (int) (short) 1, cell52);
        boolean boolean74 = cell52.isEmpty();
        // The following exception was thrown during execution in test generation
        try {
            board17.setCell((int) (byte) 1, (int) (short) 10, cell52);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (1, 10) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertNotNull(board12);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
        org.junit.Assert.assertTrue("'" + int15 + "' != '" + 4 + "'", int15 == 4);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + false + "'", boolean16 == false);
        org.junit.Assert.assertNotNull(board19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertNotNull(board22);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 4 + "'", int24 == 4);
        org.junit.Assert.assertTrue("'" + int26 + "' != '" + 0 + "'", int26 == 0);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(board29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertEquals("'" + str50 + "' != '" + "." + "'", str50, ".");
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + true + "'", boolean54 == true);
        org.junit.Assert.assertEquals("'" + str55 + "' != '" + "." + "'", str55, ".");
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertNotNull(positionSet65);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 4 + "'", int66 == 4);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + true + "'", boolean74 == true);
    }

    @Test
    public void test3067() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3067");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board4 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board5);
        java.lang.Class<?> wildcardClass8 = board5.getClass();
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertNotNull(wildcardClass8);
    }

    @Test
    public void test3068() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3068");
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
        ar.edu.unrc.game2048.model.Board board33 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board34 = new ar.edu.unrc.game2048.model.Board(board33);
        ar.edu.unrc.game2048.model.Game game35 = new ar.edu.unrc.game2048.model.Game(board34);
        ar.edu.unrc.game2048.model.Board board36 = game35.getBoard();
        boolean boolean37 = game35.isFull();
        boolean boolean38 = game35.isWinning();
        boolean boolean39 = cell5.equals((java.lang.Object) game35);
        int int40 = game35.getScore();
        boolean boolean41 = game35.hasEmptyCells();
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
        org.junit.Assert.assertNotNull(board36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
    }

    @Test
    public void test3069() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3069");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 100);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board((int) (byte) 10);
        boolean boolean4 = board1.equals((java.lang.Object) board3);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board3);
        int int6 = board3.getSize();
        ar.edu.unrc.game2048.model.Direction direction7 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.MoveResult moveResult8 = board3.move(direction7);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: direction no puede ser null");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 10 + "'", int6 == 10);
    }

    @Test
    public void test3070() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3070");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        boolean boolean3 = board1.equals((java.lang.Object) 100L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Score score5 = null;
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board1, score5, tileSpawner6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: score must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(positionSet4);
    }

    @Test
    public void test3071() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3071");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean3 = cell0.equals((java.lang.Object) board1);
        java.lang.String str4 = board1.toString();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        int int8 = game7.getScore();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str4, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
    }

    @Test
    public void test3072() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3072");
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
        boolean boolean23 = cell0.isEmpty();
        boolean boolean24 = cell0.isEmpty();
        int int25 = cell0.getValue();
        ar.edu.unrc.game2048.model.Cell cell26 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str27 = cell26.toString();
        boolean boolean29 = cell26.equals((java.lang.Object) (-1.0f));
        boolean boolean30 = cell26.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean32 = cell26.canMergeWith(cell31);
        int int33 = cell26.getValue();
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean36 = cell34.canMergeWith(cell35);
        ar.edu.unrc.game2048.model.Cell cell37 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell38 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean39 = cell37.canMergeWith(cell38);
        boolean boolean40 = cell34.canMergeWith(cell38);
        ar.edu.unrc.game2048.model.Cell cell41 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell42 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean43 = cell41.canMergeWith(cell42);
        boolean boolean44 = cell42.isEmpty();
        java.lang.String str45 = cell42.toString();
        int int46 = cell42.getValue();
        boolean boolean47 = cell38.canMergeWith(cell42);
        boolean boolean48 = cell26.canMergeWith(cell42);
        ar.edu.unrc.game2048.model.Cell cell49 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell50 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean51 = cell49.canMergeWith(cell50);
        ar.edu.unrc.game2048.model.Cell cell52 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell53 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean54 = cell52.canMergeWith(cell53);
        boolean boolean55 = cell49.canMergeWith(cell53);
        java.lang.String str56 = cell53.toString();
        boolean boolean57 = cell42.canMergeWith(cell53);
        ar.edu.unrc.game2048.model.Cell cell58 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str59 = cell58.toString();
        boolean boolean61 = cell58.equals((java.lang.Object) (-1.0f));
        boolean boolean62 = cell58.isEmpty();
        boolean boolean63 = cell58.isEmpty();
        boolean boolean64 = cell42.canMergeWith(cell58);
        boolean boolean65 = cell0.canMergeWith(cell58);
        boolean boolean66 = cell58.isEmpty();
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
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + int25 + "' != '" + 0 + "'", int25 == 0);
        org.junit.Assert.assertNotNull(cell26);
        org.junit.Assert.assertEquals("'" + str27 + "' != '" + "." + "'", str27, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertTrue("'" + int33 + "' != '" + 0 + "'", int33 == 0);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertNotNull(cell37);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertNotNull(cell41);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + true + "'", boolean44 == true);
        org.junit.Assert.assertEquals("'" + str45 + "' != '" + "." + "'", str45, ".");
        org.junit.Assert.assertTrue("'" + int46 + "' != '" + 0 + "'", int46 == 0);
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertNotNull(cell52);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertEquals("'" + str56 + "' != '" + "." + "'", str56, ".");
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertEquals("'" + str59 + "' != '" + "." + "'", str59, ".");
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + false + "'", boolean61 == false);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + true + "'", boolean62 == true);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + true + "'", boolean63 == true);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + true + "'", boolean66 == true);
    }

    @Test
    public void test3073() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3073");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        int int5 = game3.getScore();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        boolean boolean7 = game3.isLosing();
        boolean boolean8 = game3.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board9 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = game3.getBoard();
        boolean boolean11 = game3.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test3074() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3074");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) ' ');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
    }

    @Test
    public void test3075() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3075");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean3 = cell0.equals((java.lang.Object) board1);
        boolean boolean4 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell6 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean7 = cell5.canMergeWith(cell6);
        boolean boolean8 = cell6.isEmpty();
        java.lang.String str9 = cell6.toString();
        java.lang.String str10 = cell6.toString();
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean12 = cell11.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean15 = cell13.canMergeWith(cell14);
        boolean boolean16 = cell14.isEmpty();
        boolean boolean17 = cell14.isEmpty();
        boolean boolean18 = cell14.isEmpty();
        boolean boolean19 = cell11.canMergeWith(cell14);
        int int20 = cell11.getValue();
        boolean boolean22 = cell11.equals((java.lang.Object) 0);
        boolean boolean23 = cell6.canMergeWith(cell11);
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean26 = cell24.canMergeWith(cell25);
        boolean boolean27 = cell25.isEmpty();
        java.lang.String str28 = cell25.toString();
        java.lang.String str29 = cell25.toString();
        ar.edu.unrc.game2048.model.Board board31 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board32 = new ar.edu.unrc.game2048.model.Board(board31);
        ar.edu.unrc.game2048.model.Game game33 = new ar.edu.unrc.game2048.model.Game(board32);
        ar.edu.unrc.game2048.model.Cell cell36 = board32.getCell((int) 'a', 0);
        int int37 = cell36.getValue();
        boolean boolean38 = cell25.canMergeWith(cell36);
        ar.edu.unrc.game2048.model.Game game39 = new ar.edu.unrc.game2048.model.Game();
        int int40 = game39.getScore();
        boolean boolean41 = game39.hasEmptyCells();
        boolean boolean42 = game39.isWinning();
        ar.edu.unrc.game2048.model.Board board43 = game39.getBoard();
        ar.edu.unrc.game2048.model.Game game44 = new ar.edu.unrc.game2048.model.Game(board43);
        boolean boolean45 = cell36.equals((java.lang.Object) board43);
        boolean boolean46 = cell36.isEmpty();
        int int47 = cell36.getValue();
        boolean boolean48 = cell11.equals((java.lang.Object) cell36);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell49 = cell0.mergeWith(cell11);
            org.junit.Assert.fail("Expected exception of type java.lang.IllegalArgumentException; message: Cannot merge cells: . and .");
        } catch (java.lang.IllegalArgumentException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + true + "'", boolean4 == true);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertNotNull(cell6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "." + "'", str10, ".");
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + true + "'", boolean18 == true);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + true + "'", boolean27 == true);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertEquals("'" + str29 + "' != '" + "." + "'", str29, ".");
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + int37 + "' != '" + 0 + "'", int37 == 0);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertTrue("'" + int40 + "' != '" + 0 + "'", int40 == 0);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + false + "'", boolean42 == false);
        org.junit.Assert.assertNotNull(board43);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertTrue("'" + int47 + "' != '" + 0 + "'", int47 == 0);
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + true + "'", boolean48 == true);
    }

    @Test
    public void test3076() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3076");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.isLosing();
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
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
    }

    @Test
    public void test3077() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3077");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        ar.edu.unrc.game2048.model.Board board5 = game4.getBoard();
        boolean boolean6 = game4.isLosing();
        boolean boolean7 = game4.isLosing();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test3078() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3078");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        boolean boolean6 = game5.isLosing();
        boolean boolean7 = game5.isFull();
        boolean boolean8 = game5.hasEmptyCells();
        boolean boolean9 = game5.isWinning();
        int int10 = game5.getScore();
        boolean boolean11 = game5.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
    }

    @Test
    public void test3079() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3079");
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
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board(board14);
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board14);
        boolean boolean18 = board16.equals((java.lang.Object) (-1));
        ar.edu.unrc.game2048.model.Cell cell21 = board16.getCell((int) ' ', (int) ' ');
        java.lang.String str22 = cell21.toString();
        int int23 = cell21.getValue();
        boolean boolean24 = cell5.equals((java.lang.Object) cell21);
        java.lang.Object obj25 = null;
        boolean boolean26 = cell21.equals(obj25);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertEquals("'" + str22 + "' != '" + "." + "'", str22, ".");
        org.junit.Assert.assertTrue("'" + int23 + "' != '" + 0 + "'", int23 == 0);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
    }

    @Test
    public void test3080() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3080");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board5 = game4.getBoard();
        boolean boolean6 = game4.isLosing();
        boolean boolean7 = game4.isLosing();
        ar.edu.unrc.game2048.model.Board board8 = game4.getBoard();
        int int9 = game4.getScore();
        ar.edu.unrc.game2048.model.Board board10 = game4.getBoard();
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game(board10);
        ar.edu.unrc.game2048.model.Board board12 = game11.getBoard();
        boolean boolean13 = board1.equals((java.lang.Object) board12);
        int int14 = board1.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet15 = board1.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board1.getEmptyPositions();
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertNotNull(board12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 10 + "'", int14 == 10);
        org.junit.Assert.assertNotNull(positionSet15);
        org.junit.Assert.assertNotNull(positionSet16);
    }

    @Test
    public void test3081() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3081");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board5);
        ar.edu.unrc.game2048.model.Cell cell9 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell9.canMergeWith(cell10);
        boolean boolean12 = cell10.isEmpty();
        boolean boolean13 = cell10.isEmpty();
        boolean boolean15 = cell10.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str17 = cell16.toString();
        boolean boolean18 = cell10.canMergeWith(cell16);
        board6.setCell((int) (byte) 1, 0, cell16);
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board21 = game20.getBoard();
        boolean boolean22 = game20.isLosing();
        boolean boolean23 = game20.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board24 = game20.getBoard();
        boolean boolean25 = game20.isWinning();
        boolean boolean26 = cell16.equals((java.lang.Object) boolean25);
        int int27 = cell16.getValue();
        board2.setCell((int) (byte) 10, 35, cell16);
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell30 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean31 = cell29.canMergeWith(cell30);
        boolean boolean32 = cell30.isEmpty();
        boolean boolean33 = cell30.isEmpty();
        boolean boolean35 = cell30.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell36 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str37 = cell36.toString();
        boolean boolean38 = cell30.canMergeWith(cell36);
        ar.edu.unrc.game2048.model.Cell cell39 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean41 = cell39.canMergeWith(cell40);
        boolean boolean42 = cell40.isEmpty();
        int int43 = cell40.getValue();
        boolean boolean44 = cell30.canMergeWith(cell40);
        boolean boolean45 = board2.equals((java.lang.Object) cell30);
        ar.edu.unrc.game2048.model.Game game46 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.TileSpawner tileSpawner47 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Game game48 = new ar.edu.unrc.game2048.model.Game(board2, tileSpawner47);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: tileSpawner must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertNotNull(cell9);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + true + "'", boolean12 == true);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertEquals("'" + str17 + "' != '" + "." + "'", str17, ".");
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertNotNull(board21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(board24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 0 + "'", int27 == 0);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + true + "'", boolean33 == true);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertEquals("'" + str37 + "' != '" + "." + "'", str37, ".");
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + int43 + "' != '" + 0 + "'", int43 == 0);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
    }

    @Test
    public void test3082() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3082");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str1 = cell0.toString();
        boolean boolean3 = cell0.equals((java.lang.Object) (-1.0f));
        int int4 = cell0.getValue();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game();
        int int6 = game5.getScore();
        boolean boolean7 = game5.isLosing();
        boolean boolean8 = cell0.equals((java.lang.Object) boolean7);
        java.lang.String str9 = cell0.toString();
        int int10 = cell0.getValue();
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertEquals("'" + str1 + "' != '" + "." + "'", str1, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "." + "'", str9, ".");
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 0 + "'", int10 == 0);
    }

    @Test
    public void test3083() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3083");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.isFull();
        boolean boolean3 = game0.hasEmptyCells();
        int int4 = game0.getScore();
        int int5 = game0.getScore();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 0 + "'", int4 == 0);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
    }

    @Test
    public void test3084() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3084");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell10.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean14 = cell12.canMergeWith(cell13);
        boolean boolean15 = cell13.isEmpty();
        boolean boolean16 = cell13.isEmpty();
        boolean boolean17 = cell13.isEmpty();
        boolean boolean18 = cell10.canMergeWith(cell13);
        int int19 = cell10.getValue();
        int int20 = cell10.getValue();
        boolean boolean21 = board9.equals((java.lang.Object) cell10);
        ar.edu.unrc.game2048.model.Board board22 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board23 = new ar.edu.unrc.game2048.model.Board(board22);
        ar.edu.unrc.game2048.model.Game game24 = new ar.edu.unrc.game2048.model.Game(board23);
        ar.edu.unrc.game2048.model.Game game25 = new ar.edu.unrc.game2048.model.Game(board23);
        boolean boolean26 = board9.equals((java.lang.Object) board23);
        int int27 = board9.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell30 = board9.getCell(100, 100);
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
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + true + "'", boolean11 == true);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean16 + "' != '" + true + "'", boolean16 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + true + "'", boolean17 == true);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertTrue("'" + int27 + "' != '" + 4 + "'", int27 == 4);
    }

    @Test
    public void test3085() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3085");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isWinning();
        boolean boolean5 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board6);
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board6);
        ar.edu.unrc.game2048.model.Game game10 = new ar.edu.unrc.game2048.model.Game(board6);
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game();
        int int12 = game11.getScore();
        ar.edu.unrc.game2048.model.Board board13 = game11.getBoard();
        ar.edu.unrc.game2048.model.Game game14 = new ar.edu.unrc.game2048.model.Game(board13);
        boolean boolean15 = game14.isLosing();
        ar.edu.unrc.game2048.model.Board board16 = game14.getBoard();
        boolean boolean17 = game14.isLosing();
        int int18 = game14.getScore();
        boolean boolean19 = game14.isLosing();
        int int20 = game14.getScore();
        boolean boolean21 = game14.hasEmptyCells();
        boolean boolean22 = board6.equals((java.lang.Object) boolean21);
        ar.edu.unrc.game2048.model.Board board23 = new ar.edu.unrc.game2048.model.Board(board6);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet24 = board23.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(board13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(board16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 0 + "'", int18 == 0);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + int20 + "' != '" + 0 + "'", int20 == 0);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(positionSet24);
    }

    @Test
    public void test3086() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3086");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board3 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board3);
        boolean boolean5 = game4.hasEmptyCells();
        int int6 = game4.getScore();
        boolean boolean7 = game4.isFull();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
    }

    @Test
    public void test3087() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3087");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(10);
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
    public void test3088() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3088");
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
        ar.edu.unrc.game2048.model.Game game13 = new ar.edu.unrc.game2048.model.Game(board11);
        ar.edu.unrc.game2048.model.Board board14 = game13.getBoard();
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board(board14);
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell18 = board15.getCell((int) (short) 10, 35);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (10, 35) is outside the 4x4 board");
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
        org.junit.Assert.assertNotNull(board14);
    }

    @Test
    public void test3089() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3089");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board5 = new ar.edu.unrc.game2048.model.Board(board4);
        int int6 = board4.getSize();
        java.lang.String str7 = board4.toString();
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board9);
        ar.edu.unrc.game2048.model.Board board11 = new ar.edu.unrc.game2048.model.Board(board9);
        ar.edu.unrc.game2048.model.Cell cell14 = board9.getCell(0, (int) ' ');
        ar.edu.unrc.game2048.model.Cell cell15 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell16 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean17 = cell15.canMergeWith(cell16);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell19 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean20 = cell18.canMergeWith(cell19);
        boolean boolean21 = cell15.canMergeWith(cell19);
        int int22 = cell19.getValue();
        boolean boolean23 = cell14.canMergeWith(cell19);
        java.lang.String str24 = cell14.toString();
        ar.edu.unrc.game2048.model.Cell cell25 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean26 = cell25.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean29 = cell27.canMergeWith(cell28);
        boolean boolean30 = cell28.isEmpty();
        boolean boolean31 = cell28.isEmpty();
        boolean boolean32 = cell28.isEmpty();
        boolean boolean33 = cell25.canMergeWith(cell28);
        boolean boolean34 = cell14.canMergeWith(cell28);
        ar.edu.unrc.game2048.model.Board board35 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board36 = new ar.edu.unrc.game2048.model.Board(board35);
        ar.edu.unrc.game2048.model.Cell cell39 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean41 = cell39.canMergeWith(cell40);
        boolean boolean42 = cell40.isEmpty();
        boolean boolean43 = cell40.isEmpty();
        boolean boolean45 = cell40.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell46 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str47 = cell46.toString();
        boolean boolean48 = cell40.canMergeWith(cell46);
        board36.setCell((int) (byte) 1, 0, cell46);
        ar.edu.unrc.game2048.model.Game game50 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board51 = game50.getBoard();
        boolean boolean52 = game50.isLosing();
        boolean boolean53 = game50.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board54 = game50.getBoard();
        boolean boolean55 = game50.isWinning();
        boolean boolean56 = cell46.equals((java.lang.Object) boolean55);
        ar.edu.unrc.game2048.model.Cell cell57 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell58 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean59 = cell57.canMergeWith(cell58);
        boolean boolean60 = cell58.isEmpty();
        boolean boolean61 = cell58.isEmpty();
        boolean boolean63 = cell58.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell64 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str65 = cell64.toString();
        boolean boolean66 = cell58.canMergeWith(cell64);
        java.lang.String str67 = cell58.toString();
        ar.edu.unrc.game2048.model.Cell cell68 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell69 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean70 = cell68.canMergeWith(cell69);
        boolean boolean71 = cell69.isEmpty();
        java.lang.String str72 = cell69.toString();
        boolean boolean73 = cell58.canMergeWith(cell69);
        ar.edu.unrc.game2048.model.Game game74 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board75 = game74.getBoard();
        boolean boolean76 = cell58.equals((java.lang.Object) game74);
        int int77 = cell58.getValue();
        boolean boolean78 = cell46.canMergeWith(cell58);
        boolean boolean79 = cell28.canMergeWith(cell46);
        boolean boolean80 = board4.equals((java.lang.Object) cell46);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet81 = board4.getEmptyPositions();
        int int82 = board4.getSize();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
// flaky "6) test3089(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertEquals("'" + str7 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n" + "'", str7, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertNotNull(cell15);
        org.junit.Assert.assertNotNull(cell16);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertNotNull(cell19);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + false + "'", boolean21 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertEquals("'" + str24 + "' != '" + "." + "'", str24, ".");
        org.junit.Assert.assertNotNull(cell25);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + true + "'", boolean26 == true);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(board51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + true + "'", boolean53 == true);
        org.junit.Assert.assertNotNull(board54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertNotNull(cell64);
        org.junit.Assert.assertEquals("'" + str65 + "' != '" + "." + "'", str65, ".");
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertEquals("'" + str67 + "' != '" + "." + "'", str67, ".");
        org.junit.Assert.assertNotNull(cell68);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + false + "'", boolean70 == false);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + true + "'", boolean71 == true);
        org.junit.Assert.assertEquals("'" + str72 + "' != '" + "." + "'", str72, ".");
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + false + "'", boolean73 == false);
        org.junit.Assert.assertNotNull(board75);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + false + "'", boolean76 == false);
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + 0 + "'", int77 == 0);
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertNotNull(positionSet81);
        org.junit.Assert.assertTrue("'" + int82 + "' != '" + 4 + "'", int82 == 4);
    }

    @Test
    public void test3090() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3090");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isWinning();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        boolean boolean7 = game0.isLosing();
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
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
    }

    @Test
    public void test3091() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3091");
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
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game();
        int int12 = game11.getScore();
        boolean boolean13 = game11.hasEmptyCells();
        boolean boolean14 = game11.isLosing();
        ar.edu.unrc.game2048.model.Board board15 = game11.getBoard();
        int int16 = game11.getScore();
        boolean boolean17 = game11.isWinning();
        boolean boolean18 = game11.isLosing();
        int int19 = game11.getScore();
        ar.edu.unrc.game2048.model.Board board20 = game11.getBoard();
        ar.edu.unrc.game2048.model.Game game21 = new ar.edu.unrc.game2048.model.Game(board20);
        boolean boolean22 = board4.equals((java.lang.Object) board20);
        ar.edu.unrc.game2048.model.Board board23 = new ar.edu.unrc.game2048.model.Board(board20);
        ar.edu.unrc.game2048.model.Game game24 = new ar.edu.unrc.game2048.model.Game(board23);
        boolean boolean25 = game24.hasEmptyCells();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertNotNull(positionSet9);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertNotNull(board20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + true + "'", boolean25 == true);
    }

    @Test
    public void test3092() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3092");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        boolean boolean3 = cell0.equals((java.lang.Object) board1);
        java.lang.String str4 = board1.toString();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet7 = board6.getEmptyPositions();
        java.lang.Object obj8 = null;
        boolean boolean9 = board6.equals(obj8);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str4, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(positionSet7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
    }

    @Test
    public void test3093() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3093");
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
        boolean boolean23 = cell16.isEmpty();
        ar.edu.unrc.game2048.model.Board board25 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board26 = new ar.edu.unrc.game2048.model.Board(board25);
        ar.edu.unrc.game2048.model.Board board27 = new ar.edu.unrc.game2048.model.Board(board25);
        ar.edu.unrc.game2048.model.Cell cell30 = board25.getCell(0, (int) ' ');
        java.lang.Object obj31 = null;
        boolean boolean32 = cell30.equals(obj31);
        ar.edu.unrc.game2048.model.Cell cell33 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean35 = cell33.canMergeWith(cell34);
        boolean boolean37 = cell33.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Cell cell38 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell39 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean40 = cell38.canMergeWith(cell39);
        boolean boolean41 = cell39.isEmpty();
        boolean boolean42 = cell39.isEmpty();
        boolean boolean44 = cell39.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell45 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str46 = cell45.toString();
        boolean boolean47 = cell39.canMergeWith(cell45);
        java.lang.String str48 = cell39.toString();
        ar.edu.unrc.game2048.model.Cell cell49 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell50 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean51 = cell49.canMergeWith(cell50);
        boolean boolean52 = cell50.isEmpty();
        java.lang.String str53 = cell50.toString();
        boolean boolean54 = cell39.canMergeWith(cell50);
        boolean boolean55 = cell33.canMergeWith(cell39);
        boolean boolean56 = cell30.canMergeWith(cell33);
        boolean boolean57 = cell16.canMergeWith(cell30);
        ar.edu.unrc.game2048.model.Cell cell58 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean59 = cell58.isEmpty();
        java.lang.String str60 = cell58.toString();
        ar.edu.unrc.game2048.model.Game game61 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board62 = game61.getBoard();
        boolean boolean63 = game61.isLosing();
        boolean boolean64 = game61.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board65 = game61.getBoard();
        boolean boolean66 = game61.isWinning();
        boolean boolean67 = cell58.equals((java.lang.Object) game61);
        boolean boolean68 = game61.isLosing();
        boolean boolean69 = cell30.equals((java.lang.Object) game61);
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
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertNotNull(cell30);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + false + "'", boolean32 == false);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertNotNull(cell38);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertTrue("'" + boolean40 + "' != '" + false + "'", boolean40 == false);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + true + "'", boolean41 == true);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertNotNull(cell45);
        org.junit.Assert.assertEquals("'" + str46 + "' != '" + "." + "'", str46, ".");
        org.junit.Assert.assertTrue("'" + boolean47 + "' != '" + false + "'", boolean47 == false);
        org.junit.Assert.assertEquals("'" + str48 + "' != '" + "." + "'", str48, ".");
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertEquals("'" + str53 + "' != '" + "." + "'", str53, ".");
        org.junit.Assert.assertTrue("'" + boolean54 + "' != '" + false + "'", boolean54 == false);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertTrue("'" + boolean57 + "' != '" + false + "'", boolean57 == false);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertEquals("'" + str60 + "' != '" + "." + "'", str60, ".");
        org.junit.Assert.assertNotNull(board62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + true + "'", boolean64 == true);
        org.junit.Assert.assertNotNull(board65);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + false + "'", boolean69 == false);
    }

    @Test
    public void test3094() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3094");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        boolean boolean6 = game3.isFull();
        ar.edu.unrc.game2048.model.Board board7 = game3.getBoard();
        boolean boolean8 = game3.isLosing();
        boolean boolean9 = game3.isLosing();
        boolean boolean10 = game3.isWinning();
        ar.edu.unrc.game2048.model.Board board11 = game3.getBoard();
        ar.edu.unrc.game2048.model.Game game12 = new ar.edu.unrc.game2048.model.Game(board11);
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertNotNull(board11);
    }

    @Test
    public void test3095() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3095");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board3 = game2.getBoard();
        int int4 = board3.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board6 = game5.getBoard();
        boolean boolean7 = game5.isLosing();
        boolean boolean8 = game5.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board9 = game5.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = new ar.edu.unrc.game2048.model.Board(board9);
        int int11 = board9.getSize();
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board(board9);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet13 = board9.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board9);
        boolean boolean15 = board3.equals((java.lang.Object) board9);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet16 = board9.getEmptyPositions();
        java.lang.String str17 = board9.toString();
        org.junit.Assert.assertNotNull(board3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 4 + "'", int11 == 4);
        org.junit.Assert.assertNotNull(positionSet13);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + false + "'", boolean15 == false);
        org.junit.Assert.assertNotNull(positionSet16);
// flaky "7) test3095(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertEquals("'" + str17 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str17, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test3096() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3096");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        boolean boolean5 = game3.isLosing();
        boolean boolean6 = game3.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board7 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        ar.edu.unrc.game2048.model.Board board9 = new ar.edu.unrc.game2048.model.Board(board7);
        java.lang.String str10 = board9.toString();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(board7);
// flaky "8) test3096(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertEquals("'" + str10 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    4|\n+-----+-----+-----+-----+\n" + "'", str10, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |    4|\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test3097() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3097");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board1 = game0.getBoard();
        boolean boolean2 = game0.isLosing();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        int int5 = game0.getScore();
        boolean boolean6 = game0.isFull();
        ar.edu.unrc.game2048.model.Board board7 = game0.getBoard();
        int int8 = game0.getScore();
        boolean boolean9 = game0.isWinning();
        boolean boolean10 = game0.isWinning();
        int int11 = game0.getScore();
        int int12 = game0.getScore();
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 0 + "'", int8 == 0);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
        org.junit.Assert.assertTrue("'" + int11 + "' != '" + 0 + "'", int11 == 0);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
    }

    @Test
    public void test3098() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3098");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        int int5 = game0.getScore();
        boolean boolean6 = game0.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board7 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board7);
        boolean boolean9 = game8.isFull();
        boolean boolean10 = game8.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board11 = game8.getBoard();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(board11);
    }

    @Test
    public void test3099() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3099");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell4 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean5 = cell3.canMergeWith(cell4);
        boolean boolean6 = cell0.canMergeWith(cell4);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board8 = new ar.edu.unrc.game2048.model.Board(board7);
        ar.edu.unrc.game2048.model.Cell cell11 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell12 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean13 = cell11.canMergeWith(cell12);
        boolean boolean14 = cell12.isEmpty();
        boolean boolean15 = cell12.isEmpty();
        boolean boolean17 = cell12.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str19 = cell18.toString();
        boolean boolean20 = cell12.canMergeWith(cell18);
        board8.setCell((int) (byte) 1, 0, cell18);
        int int22 = cell18.getValue();
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        boolean boolean27 = cell23.equals((java.lang.Object) ".");
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean30 = cell28.canMergeWith(cell29);
        boolean boolean31 = cell29.isEmpty();
        boolean boolean32 = cell29.isEmpty();
        boolean boolean34 = cell29.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str36 = cell35.toString();
        boolean boolean37 = cell29.canMergeWith(cell35);
        java.lang.String str38 = cell29.toString();
        ar.edu.unrc.game2048.model.Cell cell39 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean41 = cell39.canMergeWith(cell40);
        boolean boolean42 = cell40.isEmpty();
        java.lang.String str43 = cell40.toString();
        boolean boolean44 = cell29.canMergeWith(cell40);
        boolean boolean45 = cell23.canMergeWith(cell29);
        boolean boolean46 = cell18.canMergeWith(cell23);
        ar.edu.unrc.game2048.model.Board board48 = new ar.edu.unrc.game2048.model.Board(100);
        ar.edu.unrc.game2048.model.Board board49 = new ar.edu.unrc.game2048.model.Board(board48);
        ar.edu.unrc.game2048.model.Game game50 = new ar.edu.unrc.game2048.model.Game(board49);
        ar.edu.unrc.game2048.model.Game game51 = new ar.edu.unrc.game2048.model.Game(board49);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet52 = board49.getEmptyPositions();
        boolean boolean53 = cell18.equals((java.lang.Object) board49);
        int int54 = cell18.getValue();
        java.lang.Class<?> wildcardClass55 = cell18.getClass();
        boolean boolean56 = cell0.equals((java.lang.Object) wildcardClass55);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertNotNull(cell4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(cell11);
        org.junit.Assert.assertNotNull(cell12);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + false + "'", boolean13 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + true + "'", boolean14 == true);
        org.junit.Assert.assertTrue("'" + boolean15 + "' != '" + true + "'", boolean15 == true);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + false + "'", boolean20 == false);
        org.junit.Assert.assertTrue("'" + int22 + "' != '" + 0 + "'", int22 == 0);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean32 + "' != '" + true + "'", boolean32 == true);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertEquals("'" + str36 + "' != '" + "." + "'", str36, ".");
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertEquals("'" + str38 + "' != '" + "." + "'", str38, ".");
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(positionSet52);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertTrue("'" + int54 + "' != '" + 0 + "'", int54 == 0);
        org.junit.Assert.assertNotNull(wildcardClass55);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
    }

    @Test
    public void test3100() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3100");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.model.Cell cell7 = board0.getCell((int) (byte) -1, (int) (short) 100);
            org.junit.Assert.fail("Expected exception of type java.lang.ArrayIndexOutOfBoundsException; message: Position (-1, 100) is outside the 4x4 board");
        } catch (java.lang.ArrayIndexOutOfBoundsException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
    }

    @Test
    public void test3101() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3101");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        boolean boolean3 = game0.isLosing();
        ar.edu.unrc.game2048.model.Board board4 = game0.getBoard();
        boolean boolean5 = game0.isLosing();
        boolean boolean6 = game0.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + false + "'", boolean3 == false);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
    }

    @Test
    public void test3102() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3102");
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
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet12 = board7.getEmptyPositions();
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + int10 + "' != '" + 4 + "'", int10 == 4);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertNotNull(positionSet12);
    }

    @Test
    public void test3103() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3103");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '#');
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet2 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board3.getEmptyPositions();
        java.lang.Object obj5 = null;
        boolean boolean6 = board3.equals(obj5);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board3);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board3.getEmptyPositions();
        int int9 = board3.getSize();
        ar.edu.unrc.game2048.model.Cell cell12 = board3.getCell((int) (short) 10, 2);
        org.junit.Assert.assertNotNull(positionSet2);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 35 + "'", int9 == 35);
        org.junit.Assert.assertNotNull(cell12);
    }

    @Test
    public void test3104() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3104");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell1 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean2 = cell0.canMergeWith(cell1);
        boolean boolean3 = cell1.isEmpty();
        java.lang.String str4 = cell1.toString();
        java.lang.String str5 = cell1.toString();
        int int6 = cell1.getValue();
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        boolean boolean10 = cell8.isEmpty();
        java.lang.Class<?> wildcardClass11 = cell8.getClass();
        boolean boolean12 = cell1.equals((java.lang.Object) wildcardClass11);
        ar.edu.unrc.game2048.model.Cell cell13 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell14 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board16 = new ar.edu.unrc.game2048.model.Board(board15);
        boolean boolean17 = cell14.equals((java.lang.Object) board15);
        boolean boolean18 = cell13.canMergeWith(cell14);
        java.lang.String str19 = cell14.toString();
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        boolean boolean23 = cell21.isEmpty();
        boolean boolean24 = cell21.isEmpty();
        boolean boolean26 = cell21.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str28 = cell27.toString();
        boolean boolean29 = cell21.canMergeWith(cell27);
        int int30 = cell21.getValue();
        boolean boolean31 = cell14.canMergeWith(cell21);
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell33 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean34 = cell32.canMergeWith(cell33);
        int int35 = cell32.getValue();
        boolean boolean36 = cell21.canMergeWith(cell32);
        boolean boolean37 = cell1.canMergeWith(cell32);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertNotNull(cell1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertEquals("'" + str5 + "' != '" + "." + "'", str5, ".");
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(wildcardClass11);
        org.junit.Assert.assertTrue("'" + boolean12 + "' != '" + false + "'", boolean12 == false);
        org.junit.Assert.assertNotNull(cell13);
        org.junit.Assert.assertNotNull(cell14);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "." + "'", str19, ".");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + true + "'", boolean23 == true);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + true + "'", boolean24 == true);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertEquals("'" + str28 + "' != '" + "." + "'", str28, ".");
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertTrue("'" + int35 + "' != '" + 0 + "'", int35 == 0);
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
    }

    @Test
    public void test3105() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3105");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        java.lang.String str2 = cell0.toString();
        boolean boolean3 = cell0.isEmpty();
        java.lang.String str4 = cell0.toString();
        int int5 = cell0.getValue();
        java.lang.String str6 = cell0.toString();
        ar.edu.unrc.game2048.model.Cell cell7 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell8 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean9 = cell7.canMergeWith(cell8);
        boolean boolean10 = cell8.isEmpty();
        java.lang.String str11 = cell8.toString();
        int int12 = cell8.getValue();
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board14 = new ar.edu.unrc.game2048.model.Board(board13);
        ar.edu.unrc.game2048.model.Game game15 = new ar.edu.unrc.game2048.model.Game(board14);
        ar.edu.unrc.game2048.model.Board board16 = game15.getBoard();
        ar.edu.unrc.game2048.model.Cell cell17 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell18 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean19 = cell17.canMergeWith(cell18);
        boolean boolean20 = cell18.isEmpty();
        boolean boolean21 = cell18.isEmpty();
        boolean boolean23 = cell18.equals((java.lang.Object) (byte) 0);
        boolean boolean24 = board16.equals((java.lang.Object) cell18);
        boolean boolean25 = cell8.canMergeWith(cell18);
        java.lang.String str26 = cell8.toString();
        boolean boolean27 = cell0.canMergeWith(cell8);
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean30 = cell28.canMergeWith(cell29);
        ar.edu.unrc.game2048.model.Cell cell31 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean33 = cell31.canMergeWith(cell32);
        boolean boolean34 = cell28.canMergeWith(cell32);
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell36 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean37 = cell35.canMergeWith(cell36);
        boolean boolean38 = cell36.isEmpty();
        boolean boolean39 = cell36.isEmpty();
        boolean boolean41 = cell36.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell42 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str43 = cell42.toString();
        boolean boolean44 = cell36.canMergeWith(cell42);
        boolean boolean45 = cell32.canMergeWith(cell36);
        boolean boolean46 = cell32.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell47 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell48 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean49 = cell47.canMergeWith(cell48);
        boolean boolean50 = cell48.isEmpty();
        boolean boolean51 = cell32.canMergeWith(cell48);
        ar.edu.unrc.game2048.model.Game game52 = new ar.edu.unrc.game2048.model.Game();
        int int53 = game52.getScore();
        ar.edu.unrc.game2048.model.Board board54 = game52.getBoard();
        ar.edu.unrc.game2048.model.Game game55 = new ar.edu.unrc.game2048.model.Game(board54);
        boolean boolean56 = game55.isLosing();
        ar.edu.unrc.game2048.model.Board board57 = game55.getBoard();
        int int58 = game55.getScore();
        boolean boolean59 = game55.hasEmptyCells();
        boolean boolean60 = cell48.equals((java.lang.Object) game55);
        ar.edu.unrc.game2048.model.Cell cell61 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell62 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean63 = cell61.canMergeWith(cell62);
        ar.edu.unrc.game2048.model.Cell cell64 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell65 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean66 = cell64.canMergeWith(cell65);
        boolean boolean67 = cell61.canMergeWith(cell65);
        boolean boolean68 = cell61.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell69 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell70 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean71 = cell69.canMergeWith(cell70);
        boolean boolean72 = cell70.isEmpty();
        boolean boolean73 = cell70.isEmpty();
        boolean boolean75 = cell70.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell76 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str77 = cell76.toString();
        boolean boolean78 = cell70.canMergeWith(cell76);
        java.lang.String str79 = cell70.toString();
        ar.edu.unrc.game2048.model.Cell cell80 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell81 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean82 = cell80.canMergeWith(cell81);
        boolean boolean83 = cell81.isEmpty();
        java.lang.String str84 = cell81.toString();
        boolean boolean85 = cell70.canMergeWith(cell81);
        java.lang.String str86 = cell70.toString();
        java.lang.String str87 = cell70.toString();
        java.lang.String str88 = cell70.toString();
        boolean boolean89 = cell61.canMergeWith(cell70);
        boolean boolean90 = cell48.canMergeWith(cell70);
        boolean boolean91 = cell8.canMergeWith(cell70);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertEquals("'" + str2 + "' != '" + "." + "'", str2, ".");
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertEquals("'" + str4 + "' != '" + "." + "'", str4, ".");
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertNotNull(cell7);
        org.junit.Assert.assertNotNull(cell8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertEquals("'" + str11 + "' != '" + "." + "'", str11, ".");
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertNotNull(board16);
        org.junit.Assert.assertNotNull(cell17);
        org.junit.Assert.assertNotNull(cell18);
        org.junit.Assert.assertTrue("'" + boolean19 + "' != '" + false + "'", boolean19 == false);
        org.junit.Assert.assertTrue("'" + boolean20 + "' != '" + true + "'", boolean20 == true);
        org.junit.Assert.assertTrue("'" + boolean21 + "' != '" + true + "'", boolean21 == true);
        org.junit.Assert.assertTrue("'" + boolean23 + "' != '" + false + "'", boolean23 == false);
        org.junit.Assert.assertTrue("'" + boolean24 + "' != '" + false + "'", boolean24 == false);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertEquals("'" + str26 + "' != '" + "." + "'", str26, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(cell31);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + true + "'", boolean38 == true);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + true + "'", boolean39 == true);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertNotNull(cell42);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertTrue("'" + boolean44 + "' != '" + false + "'", boolean44 == false);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + true + "'", boolean46 == true);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + int53 + "' != '" + 0 + "'", int53 == 0);
        org.junit.Assert.assertNotNull(board54);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + false + "'", boolean56 == false);
        org.junit.Assert.assertNotNull(board57);
        org.junit.Assert.assertTrue("'" + int58 + "' != '" + 0 + "'", int58 == 0);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + true + "'", boolean59 == true);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + false + "'", boolean60 == false);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertNotNull(cell62);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertNotNull(cell64);
        org.junit.Assert.assertNotNull(cell65);
        org.junit.Assert.assertTrue("'" + boolean66 + "' != '" + false + "'", boolean66 == false);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + true + "'", boolean68 == true);
        org.junit.Assert.assertNotNull(cell69);
        org.junit.Assert.assertNotNull(cell70);
        org.junit.Assert.assertTrue("'" + boolean71 + "' != '" + false + "'", boolean71 == false);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + true + "'", boolean72 == true);
        org.junit.Assert.assertTrue("'" + boolean73 + "' != '" + true + "'", boolean73 == true);
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertNotNull(cell76);
        org.junit.Assert.assertEquals("'" + str77 + "' != '" + "." + "'", str77, ".");
        org.junit.Assert.assertTrue("'" + boolean78 + "' != '" + false + "'", boolean78 == false);
        org.junit.Assert.assertEquals("'" + str79 + "' != '" + "." + "'", str79, ".");
        org.junit.Assert.assertNotNull(cell80);
        org.junit.Assert.assertNotNull(cell81);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + false + "'", boolean82 == false);
        org.junit.Assert.assertTrue("'" + boolean83 + "' != '" + true + "'", boolean83 == true);
        org.junit.Assert.assertEquals("'" + str84 + "' != '" + "." + "'", str84, ".");
        org.junit.Assert.assertTrue("'" + boolean85 + "' != '" + false + "'", boolean85 == false);
        org.junit.Assert.assertEquals("'" + str86 + "' != '" + "." + "'", str86, ".");
        org.junit.Assert.assertEquals("'" + str87 + "' != '" + "." + "'", str87, ".");
        org.junit.Assert.assertEquals("'" + str88 + "' != '" + "." + "'", str88, ".");
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + false + "'", boolean89 == false);
        org.junit.Assert.assertTrue("'" + boolean90 + "' != '" + false + "'", boolean90 == false);
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + false + "'", boolean91 == false);
    }

    @Test
    public void test3106() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3106");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board0.getEmptyPositions();
        ar.edu.unrc.game2048.model.Game game6 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board7 = new ar.edu.unrc.game2048.model.Board(board0);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet8 = board7.getEmptyPositions();
        java.lang.String str9 = board7.toString();
        java.lang.String str10 = board7.toString();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(positionSet5);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertEquals("'" + str9 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str9, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertEquals("'" + str10 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str10, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test3107() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3107");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) (byte) 100);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board((int) (byte) 10);
        boolean boolean4 = board1.equals((java.lang.Object) board3);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet5 = board3.getEmptyPositions();
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(positionSet5);
    }

    @Test
    public void test3108() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3108");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game2 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board1);
        ar.edu.unrc.game2048.model.Board board4 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board4);
        boolean boolean6 = game5.isWinning();
        ar.edu.unrc.game2048.model.Board board7 = game5.getBoard();
        int int8 = board7.getSize();
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + false + "'", boolean6 == false);
        org.junit.Assert.assertNotNull(board7);
        org.junit.Assert.assertTrue("'" + int8 + "' != '" + 4 + "'", int8 == 4);
    }

    @Test
    public void test3109() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3109");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        boolean boolean2 = game0.hasEmptyCells();
        int int3 = game0.getScore();
        boolean boolean4 = game0.isFull();
        boolean boolean5 = game0.isFull();
        boolean boolean6 = game0.hasEmptyCells();
        java.lang.Class<?> wildcardClass7 = game0.getClass();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + true + "'", boolean2 == true);
        org.junit.Assert.assertTrue("'" + int3 + "' != '" + 0 + "'", int3 == 0);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertNotNull(wildcardClass7);
    }

    @Test
    public void test3110() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3110");
        ar.edu.unrc.game2048.model.Cell cell0 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean1 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell2 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell3 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean4 = cell2.canMergeWith(cell3);
        boolean boolean5 = cell3.isEmpty();
        boolean boolean6 = cell3.isEmpty();
        boolean boolean7 = cell3.isEmpty();
        boolean boolean8 = cell0.canMergeWith(cell3);
        int int9 = cell0.getValue();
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
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str25 = cell24.toString();
        boolean boolean27 = cell24.equals((java.lang.Object) (-1.0f));
        boolean boolean28 = cell24.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell29 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean30 = cell24.canMergeWith(cell29);
        int int31 = cell24.getValue();
        ar.edu.unrc.game2048.model.Cell cell32 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell33 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean34 = cell32.canMergeWith(cell33);
        ar.edu.unrc.game2048.model.Cell cell35 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell36 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean37 = cell35.canMergeWith(cell36);
        boolean boolean38 = cell32.canMergeWith(cell36);
        ar.edu.unrc.game2048.model.Cell cell39 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean41 = cell39.canMergeWith(cell40);
        boolean boolean42 = cell40.isEmpty();
        java.lang.String str43 = cell40.toString();
        int int44 = cell40.getValue();
        boolean boolean45 = cell36.canMergeWith(cell40);
        boolean boolean46 = cell24.canMergeWith(cell40);
        ar.edu.unrc.game2048.model.Cell cell47 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell48 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean49 = cell47.canMergeWith(cell48);
        ar.edu.unrc.game2048.model.Cell cell50 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell51 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean52 = cell50.canMergeWith(cell51);
        boolean boolean53 = cell47.canMergeWith(cell51);
        java.lang.String str54 = cell51.toString();
        boolean boolean55 = cell40.canMergeWith(cell51);
        ar.edu.unrc.game2048.model.Cell cell56 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str57 = cell56.toString();
        boolean boolean59 = cell56.equals((java.lang.Object) (-1.0f));
        boolean boolean60 = cell56.isEmpty();
        boolean boolean61 = cell56.isEmpty();
        boolean boolean62 = cell40.canMergeWith(cell56);
        boolean boolean63 = cell14.canMergeWith(cell40);
        boolean boolean64 = cell0.canMergeWith(cell14);
        boolean boolean65 = cell0.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell66 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell67 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean68 = cell66.canMergeWith(cell67);
        boolean boolean69 = cell67.isEmpty();
        boolean boolean70 = cell67.isEmpty();
        boolean boolean72 = cell67.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell73 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str74 = cell73.toString();
        boolean boolean75 = cell67.canMergeWith(cell73);
        java.lang.String str76 = cell67.toString();
        int int77 = cell67.getValue();
        int int78 = cell67.getValue();
        ar.edu.unrc.game2048.model.Game game79 = new ar.edu.unrc.game2048.model.Game();
        ar.edu.unrc.game2048.model.Board board80 = game79.getBoard();
        boolean boolean81 = game79.isLosing();
        boolean boolean82 = game79.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board83 = game79.getBoard();
        ar.edu.unrc.game2048.model.Board board84 = new ar.edu.unrc.game2048.model.Board(board83);
        int int85 = board83.getSize();
        ar.edu.unrc.game2048.model.Board board86 = new ar.edu.unrc.game2048.model.Board(board83);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet87 = board83.getEmptyPositions();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet88 = board83.getEmptyPositions();
        boolean boolean89 = cell67.equals((java.lang.Object) board83);
        java.lang.String str90 = cell67.toString();
        boolean boolean91 = cell0.canMergeWith(cell67);
        org.junit.Assert.assertNotNull(cell0);
        org.junit.Assert.assertTrue("'" + boolean1 + "' != '" + true + "'", boolean1 == true);
        org.junit.Assert.assertNotNull(cell2);
        org.junit.Assert.assertNotNull(cell3);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + boolean6 + "' != '" + true + "'", boolean6 == true);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + int9 + "' != '" + 0 + "'", int9 == 0);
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
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertEquals("'" + str25 + "' != '" + "." + "'", str25, ".");
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + true + "'", boolean28 == true);
        org.junit.Assert.assertNotNull(cell29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertTrue("'" + int31 + "' != '" + 0 + "'", int31 == 0);
        org.junit.Assert.assertNotNull(cell32);
        org.junit.Assert.assertNotNull(cell33);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
        org.junit.Assert.assertNotNull(cell35);
        org.junit.Assert.assertNotNull(cell36);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + boolean38 + "' != '" + false + "'", boolean38 == false);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertEquals("'" + str43 + "' != '" + "." + "'", str43, ".");
        org.junit.Assert.assertTrue("'" + int44 + "' != '" + 0 + "'", int44 == 0);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertTrue("'" + boolean46 + "' != '" + false + "'", boolean46 == false);
        org.junit.Assert.assertNotNull(cell47);
        org.junit.Assert.assertNotNull(cell48);
        org.junit.Assert.assertTrue("'" + boolean49 + "' != '" + false + "'", boolean49 == false);
        org.junit.Assert.assertNotNull(cell50);
        org.junit.Assert.assertNotNull(cell51);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + false + "'", boolean52 == false);
        org.junit.Assert.assertTrue("'" + boolean53 + "' != '" + false + "'", boolean53 == false);
        org.junit.Assert.assertEquals("'" + str54 + "' != '" + "." + "'", str54, ".");
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertNotNull(cell56);
        org.junit.Assert.assertEquals("'" + str57 + "' != '" + "." + "'", str57, ".");
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertTrue("'" + boolean60 + "' != '" + true + "'", boolean60 == true);
        org.junit.Assert.assertTrue("'" + boolean61 + "' != '" + true + "'", boolean61 == true);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + true + "'", boolean65 == true);
        org.junit.Assert.assertNotNull(cell66);
        org.junit.Assert.assertNotNull(cell67);
        org.junit.Assert.assertTrue("'" + boolean68 + "' != '" + false + "'", boolean68 == false);
        org.junit.Assert.assertTrue("'" + boolean69 + "' != '" + true + "'", boolean69 == true);
        org.junit.Assert.assertTrue("'" + boolean70 + "' != '" + true + "'", boolean70 == true);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertNotNull(cell73);
        org.junit.Assert.assertEquals("'" + str74 + "' != '" + "." + "'", str74, ".");
        org.junit.Assert.assertTrue("'" + boolean75 + "' != '" + false + "'", boolean75 == false);
        org.junit.Assert.assertEquals("'" + str76 + "' != '" + "." + "'", str76, ".");
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + 0 + "'", int77 == 0);
        org.junit.Assert.assertTrue("'" + int78 + "' != '" + 0 + "'", int78 == 0);
        org.junit.Assert.assertNotNull(board80);
        org.junit.Assert.assertTrue("'" + boolean81 + "' != '" + false + "'", boolean81 == false);
        org.junit.Assert.assertTrue("'" + boolean82 + "' != '" + true + "'", boolean82 == true);
        org.junit.Assert.assertNotNull(board83);
        org.junit.Assert.assertTrue("'" + int85 + "' != '" + 4 + "'", int85 == 4);
        org.junit.Assert.assertNotNull(positionSet87);
        org.junit.Assert.assertNotNull(positionSet88);
        org.junit.Assert.assertTrue("'" + boolean89 + "' != '" + false + "'", boolean89 == false);
        org.junit.Assert.assertEquals("'" + str90 + "' != '" + "." + "'", str90, ".");
        org.junit.Assert.assertTrue("'" + boolean91 + "' != '" + false + "'", boolean91 == false);
    }

    @Test
    public void test3111() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3111");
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
        int int18 = board8.getSize();
        java.lang.String str19 = board8.toString();
        ar.edu.unrc.game2048.model.Cell cell20 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell21 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean22 = cell20.canMergeWith(cell21);
        ar.edu.unrc.game2048.model.Cell cell23 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell24 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean25 = cell23.canMergeWith(cell24);
        boolean boolean26 = cell20.canMergeWith(cell24);
        ar.edu.unrc.game2048.model.Cell cell27 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell28 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean29 = cell27.canMergeWith(cell28);
        boolean boolean30 = cell28.isEmpty();
        boolean boolean31 = cell28.isEmpty();
        boolean boolean33 = cell28.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell34 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str35 = cell34.toString();
        boolean boolean36 = cell28.canMergeWith(cell34);
        boolean boolean37 = cell24.canMergeWith(cell28);
        int int38 = cell24.getValue();
        ar.edu.unrc.game2048.model.Cell cell39 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell40 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean41 = cell39.canMergeWith(cell40);
        boolean boolean42 = cell40.isEmpty();
        boolean boolean43 = cell40.isEmpty();
        boolean boolean45 = cell40.equals((java.lang.Object) (byte) 0);
        ar.edu.unrc.game2048.model.Cell cell46 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str47 = cell46.toString();
        boolean boolean48 = cell40.canMergeWith(cell46);
        ar.edu.unrc.game2048.model.Cell cell49 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean50 = cell49.isEmpty();
        boolean boolean51 = cell46.canMergeWith(cell49);
        boolean boolean52 = cell46.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell53 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell54 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean55 = cell53.canMergeWith(cell54);
        boolean boolean56 = cell54.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell57 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell58 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean59 = cell57.canMergeWith(cell58);
        ar.edu.unrc.game2048.model.Cell cell60 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        ar.edu.unrc.game2048.model.Cell cell61 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean62 = cell60.canMergeWith(cell61);
        boolean boolean63 = cell57.canMergeWith(cell61);
        boolean boolean64 = cell54.canMergeWith(cell61);
        boolean boolean65 = cell46.canMergeWith(cell61);
        int int66 = cell46.getValue();
        boolean boolean67 = cell24.canMergeWith(cell46);
        ar.edu.unrc.game2048.model.Game game68 = new ar.edu.unrc.game2048.model.Game();
        int int69 = game68.getScore();
        ar.edu.unrc.game2048.model.Board board70 = game68.getBoard();
        ar.edu.unrc.game2048.model.Game game71 = new ar.edu.unrc.game2048.model.Game(board70);
        boolean boolean72 = game71.isWinning();
        ar.edu.unrc.game2048.model.Board board73 = game71.getBoard();
        boolean boolean74 = cell46.equals((java.lang.Object) game71);
        ar.edu.unrc.game2048.model.Cell cell75 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean76 = cell75.isEmpty();
        int int77 = cell75.getValue();
        java.lang.String str78 = cell75.toString();
        boolean boolean79 = cell46.canMergeWith(cell75);
        boolean boolean80 = board8.equals((java.lang.Object) cell46);
        java.lang.String str81 = board8.toString();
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
        org.junit.Assert.assertTrue("'" + int18 + "' != '" + 4 + "'", int18 == 4);
        org.junit.Assert.assertEquals("'" + str19 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str19, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertNotNull(cell20);
        org.junit.Assert.assertNotNull(cell21);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertNotNull(cell23);
        org.junit.Assert.assertNotNull(cell24);
        org.junit.Assert.assertTrue("'" + boolean25 + "' != '" + false + "'", boolean25 == false);
        org.junit.Assert.assertTrue("'" + boolean26 + "' != '" + false + "'", boolean26 == false);
        org.junit.Assert.assertNotNull(cell27);
        org.junit.Assert.assertNotNull(cell28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + true + "'", boolean30 == true);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + true + "'", boolean31 == true);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertNotNull(cell34);
        org.junit.Assert.assertEquals("'" + str35 + "' != '" + "." + "'", str35, ".");
        org.junit.Assert.assertTrue("'" + boolean36 + "' != '" + false + "'", boolean36 == false);
        org.junit.Assert.assertTrue("'" + boolean37 + "' != '" + false + "'", boolean37 == false);
        org.junit.Assert.assertTrue("'" + int38 + "' != '" + 0 + "'", int38 == 0);
        org.junit.Assert.assertNotNull(cell39);
        org.junit.Assert.assertNotNull(cell40);
        org.junit.Assert.assertTrue("'" + boolean41 + "' != '" + false + "'", boolean41 == false);
        org.junit.Assert.assertTrue("'" + boolean42 + "' != '" + true + "'", boolean42 == true);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + true + "'", boolean43 == true);
        org.junit.Assert.assertTrue("'" + boolean45 + "' != '" + false + "'", boolean45 == false);
        org.junit.Assert.assertNotNull(cell46);
        org.junit.Assert.assertEquals("'" + str47 + "' != '" + "." + "'", str47, ".");
        org.junit.Assert.assertTrue("'" + boolean48 + "' != '" + false + "'", boolean48 == false);
        org.junit.Assert.assertNotNull(cell49);
        org.junit.Assert.assertTrue("'" + boolean50 + "' != '" + true + "'", boolean50 == true);
        org.junit.Assert.assertTrue("'" + boolean51 + "' != '" + false + "'", boolean51 == false);
        org.junit.Assert.assertTrue("'" + boolean52 + "' != '" + true + "'", boolean52 == true);
        org.junit.Assert.assertNotNull(cell53);
        org.junit.Assert.assertNotNull(cell54);
        org.junit.Assert.assertTrue("'" + boolean55 + "' != '" + false + "'", boolean55 == false);
        org.junit.Assert.assertTrue("'" + boolean56 + "' != '" + true + "'", boolean56 == true);
        org.junit.Assert.assertNotNull(cell57);
        org.junit.Assert.assertNotNull(cell58);
        org.junit.Assert.assertTrue("'" + boolean59 + "' != '" + false + "'", boolean59 == false);
        org.junit.Assert.assertNotNull(cell60);
        org.junit.Assert.assertNotNull(cell61);
        org.junit.Assert.assertTrue("'" + boolean62 + "' != '" + false + "'", boolean62 == false);
        org.junit.Assert.assertTrue("'" + boolean63 + "' != '" + false + "'", boolean63 == false);
        org.junit.Assert.assertTrue("'" + boolean64 + "' != '" + false + "'", boolean64 == false);
        org.junit.Assert.assertTrue("'" + boolean65 + "' != '" + false + "'", boolean65 == false);
        org.junit.Assert.assertTrue("'" + int66 + "' != '" + 0 + "'", int66 == 0);
        org.junit.Assert.assertTrue("'" + boolean67 + "' != '" + false + "'", boolean67 == false);
        org.junit.Assert.assertTrue("'" + int69 + "' != '" + 0 + "'", int69 == 0);
        org.junit.Assert.assertNotNull(board70);
        org.junit.Assert.assertTrue("'" + boolean72 + "' != '" + false + "'", boolean72 == false);
        org.junit.Assert.assertNotNull(board73);
        org.junit.Assert.assertTrue("'" + boolean74 + "' != '" + false + "'", boolean74 == false);
        org.junit.Assert.assertNotNull(cell75);
        org.junit.Assert.assertTrue("'" + boolean76 + "' != '" + true + "'", boolean76 == true);
        org.junit.Assert.assertTrue("'" + int77 + "' != '" + 0 + "'", int77 == 0);
        org.junit.Assert.assertEquals("'" + str78 + "' != '" + "." + "'", str78, ".");
        org.junit.Assert.assertTrue("'" + boolean79 + "' != '" + false + "'", boolean79 == false);
        org.junit.Assert.assertTrue("'" + boolean80 + "' != '" + false + "'", boolean80 == false);
        org.junit.Assert.assertEquals("'" + str81 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str81, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
    }

    @Test
    public void test3112() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3112");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isLosing();
        int int5 = game3.getScore();
        ar.edu.unrc.game2048.model.Board board6 = game3.getBoard();
        boolean boolean7 = game3.isLosing();
        boolean boolean8 = game3.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board9 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board10 = game3.getBoard();
        ar.edu.unrc.game2048.model.Board board11 = game3.getBoard();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertTrue("'" + int5 + "' != '" + 0 + "'", int5 == 0);
        org.junit.Assert.assertNotNull(board6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + true + "'", boolean8 == true);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertNotNull(board10);
        org.junit.Assert.assertNotNull(board11);
    }

    @Test
    public void test3113() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3113");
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
        ar.edu.unrc.game2048.model.Game game11 = new ar.edu.unrc.game2048.model.Game();
        int int12 = game11.getScore();
        boolean boolean13 = game11.hasEmptyCells();
        boolean boolean14 = game11.isLosing();
        ar.edu.unrc.game2048.model.Board board15 = game11.getBoard();
        int int16 = game11.getScore();
        boolean boolean17 = game11.isWinning();
        boolean boolean18 = game11.isLosing();
        int int19 = game11.getScore();
        ar.edu.unrc.game2048.model.Board board20 = game11.getBoard();
        ar.edu.unrc.game2048.model.Game game21 = new ar.edu.unrc.game2048.model.Game(board20);
        boolean boolean22 = board4.equals((java.lang.Object) board20);
        ar.edu.unrc.game2048.model.Game game23 = new ar.edu.unrc.game2048.model.Game();
        int int24 = game23.getScore();
        ar.edu.unrc.game2048.model.Board board25 = game23.getBoard();
        ar.edu.unrc.game2048.model.Board board26 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean28 = board26.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet29 = board26.getEmptyPositions();
        boolean boolean30 = board25.equals((java.lang.Object) positionSet29);
        ar.edu.unrc.game2048.model.Game game31 = new ar.edu.unrc.game2048.model.Game(board25);
        ar.edu.unrc.game2048.model.Board board32 = game31.getBoard();
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet33 = board32.getEmptyPositions();
        java.lang.String str34 = board32.toString();
        boolean boolean35 = board20.equals((java.lang.Object) str34);
        ar.edu.unrc.game2048.model.Board board36 = new ar.edu.unrc.game2048.model.Board(board20);
        ar.edu.unrc.game2048.model.Board board37 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean39 = board37.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet40 = board37.getEmptyPositions();
        int int41 = board37.getSize();
        ar.edu.unrc.game2048.model.Game game42 = new ar.edu.unrc.game2048.model.Game(board37);
        boolean boolean43 = board20.equals((java.lang.Object) board37);
        org.junit.Assert.assertNotNull(board1);
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertTrue("'" + boolean3 + "' != '" + true + "'", boolean3 == true);
        org.junit.Assert.assertNotNull(board4);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 4 + "'", int6 == 4);
        org.junit.Assert.assertNotNull(positionSet8);
        org.junit.Assert.assertNotNull(positionSet9);
        org.junit.Assert.assertTrue("'" + int12 + "' != '" + 0 + "'", int12 == 0);
        org.junit.Assert.assertTrue("'" + boolean13 + "' != '" + true + "'", boolean13 == true);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertNotNull(board15);
        org.junit.Assert.assertTrue("'" + int16 + "' != '" + 0 + "'", int16 == 0);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertTrue("'" + boolean18 + "' != '" + false + "'", boolean18 == false);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 0 + "'", int19 == 0);
        org.junit.Assert.assertNotNull(board20);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + false + "'", boolean22 == false);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(board25);
        org.junit.Assert.assertTrue("'" + boolean28 + "' != '" + false + "'", boolean28 == false);
        org.junit.Assert.assertNotNull(positionSet29);
        org.junit.Assert.assertTrue("'" + boolean30 + "' != '" + false + "'", boolean30 == false);
        org.junit.Assert.assertNotNull(board32);
        org.junit.Assert.assertNotNull(positionSet33);
// flaky "9) test3113(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertEquals("'" + str34 + "' != '" + "+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str34, "+-----+-----+-----+-----+\n|     |     |    2|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|    2|     |     |     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + boolean35 + "' != '" + false + "'", boolean35 == false);
        org.junit.Assert.assertTrue("'" + boolean39 + "' != '" + false + "'", boolean39 == false);
        org.junit.Assert.assertNotNull(positionSet40);
        org.junit.Assert.assertTrue("'" + int41 + "' != '" + 4 + "'", int41 == 4);
        org.junit.Assert.assertTrue("'" + boolean43 + "' != '" + false + "'", boolean43 == false);
    }

    @Test
    public void test3114() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3114");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet4 = board1.getEmptyPositions();
        ar.edu.unrc.game2048.model.Cell cell5 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        java.lang.String str6 = cell5.toString();
        boolean boolean8 = cell5.equals((java.lang.Object) (-1.0f));
        boolean boolean9 = cell5.isEmpty();
        ar.edu.unrc.game2048.model.Cell cell10 = ar.edu.unrc.game2048.model.Cell.EMPTY;
        boolean boolean11 = cell5.canMergeWith(cell10);
        ar.edu.unrc.game2048.model.Board board12 = new ar.edu.unrc.game2048.model.Board();
        ar.edu.unrc.game2048.model.Board board13 = new ar.edu.unrc.game2048.model.Board(board12);
        boolean boolean14 = cell5.equals((java.lang.Object) board13);
        ar.edu.unrc.game2048.model.Board board15 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean17 = board15.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet18 = board15.getEmptyPositions();
        int int19 = board15.getSize();
        ar.edu.unrc.game2048.model.Game game20 = new ar.edu.unrc.game2048.model.Game(board15);
        ar.edu.unrc.game2048.model.Board board21 = new ar.edu.unrc.game2048.model.Board(board15);
        boolean boolean22 = board13.equals((java.lang.Object) board15);
        ar.edu.unrc.game2048.model.Game game23 = new ar.edu.unrc.game2048.model.Game();
        int int24 = game23.getScore();
        ar.edu.unrc.game2048.model.Board board25 = game23.getBoard();
        ar.edu.unrc.game2048.model.Game game26 = new ar.edu.unrc.game2048.model.Game(board25);
        boolean boolean27 = game26.isLosing();
        ar.edu.unrc.game2048.model.Board board28 = game26.getBoard();
        boolean boolean29 = game26.isLosing();
        int int30 = game26.getScore();
        boolean boolean31 = game26.isLosing();
        int int32 = game26.getScore();
        boolean boolean33 = board15.equals((java.lang.Object) game26);
        boolean boolean34 = board1.equals((java.lang.Object) game26);
        org.junit.Assert.assertNotNull(positionSet4);
        org.junit.Assert.assertNotNull(cell5);
        org.junit.Assert.assertEquals("'" + str6 + "' != '" + "." + "'", str6, ".");
        org.junit.Assert.assertTrue("'" + boolean8 + "' != '" + false + "'", boolean8 == false);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + true + "'", boolean9 == true);
        org.junit.Assert.assertNotNull(cell10);
        org.junit.Assert.assertTrue("'" + boolean11 + "' != '" + false + "'", boolean11 == false);
        org.junit.Assert.assertTrue("'" + boolean14 + "' != '" + false + "'", boolean14 == false);
        org.junit.Assert.assertTrue("'" + boolean17 + "' != '" + false + "'", boolean17 == false);
        org.junit.Assert.assertNotNull(positionSet18);
        org.junit.Assert.assertTrue("'" + int19 + "' != '" + 4 + "'", int19 == 4);
        org.junit.Assert.assertTrue("'" + boolean22 + "' != '" + true + "'", boolean22 == true);
        org.junit.Assert.assertTrue("'" + int24 + "' != '" + 0 + "'", int24 == 0);
        org.junit.Assert.assertNotNull(board25);
        org.junit.Assert.assertTrue("'" + boolean27 + "' != '" + false + "'", boolean27 == false);
        org.junit.Assert.assertNotNull(board28);
        org.junit.Assert.assertTrue("'" + boolean29 + "' != '" + false + "'", boolean29 == false);
        org.junit.Assert.assertTrue("'" + int30 + "' != '" + 0 + "'", int30 == 0);
        org.junit.Assert.assertTrue("'" + boolean31 + "' != '" + false + "'", boolean31 == false);
        org.junit.Assert.assertTrue("'" + int32 + "' != '" + 0 + "'", int32 == 0);
        org.junit.Assert.assertTrue("'" + boolean33 + "' != '" + false + "'", boolean33 == false);
        org.junit.Assert.assertTrue("'" + boolean34 + "' != '" + false + "'", boolean34 == false);
    }

    @Test
    public void test3115() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3115");
        ar.edu.unrc.game2048.model.Board board1 = new ar.edu.unrc.game2048.model.Board((int) '4');
        ar.edu.unrc.game2048.model.Board board2 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board(board1);
        ar.edu.unrc.game2048.model.Game game4 = new ar.edu.unrc.game2048.model.Game(board1);
        boolean boolean5 = game4.hasEmptyCells();
        int int6 = game4.getScore();
        boolean boolean7 = game4.hasEmptyCells();
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + true + "'", boolean5 == true);
        org.junit.Assert.assertTrue("'" + int6 + "' != '" + 0 + "'", int6 == 0);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + true + "'", boolean7 == true);
    }

    @Test
    public void test3116() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3116");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Game game3 = new ar.edu.unrc.game2048.model.Game(board2);
        boolean boolean4 = game3.isWinning();
        ar.edu.unrc.game2048.model.Board board5 = game3.getBoard();
        ar.edu.unrc.game2048.view.GameView gameView6 = null;
        // The following exception was thrown during execution in test generation
        try {
            ar.edu.unrc.game2048.controller.GameController gameController7 = new ar.edu.unrc.game2048.controller.GameController(game3, gameView6);
            org.junit.Assert.fail("Expected exception of type java.lang.NullPointerException; message: view must not be null");
        } catch (java.lang.NullPointerException e) {
            // Expected exception.
        }
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean4 + "' != '" + false + "'", boolean4 == false);
        org.junit.Assert.assertNotNull(board5);
    }

    @Test
    public void test3117() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3117");
        ar.edu.unrc.game2048.model.Game game0 = new ar.edu.unrc.game2048.model.Game();
        int int1 = game0.getScore();
        ar.edu.unrc.game2048.model.Board board2 = game0.getBoard();
        ar.edu.unrc.game2048.model.Board board3 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean5 = board3.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet6 = board3.getEmptyPositions();
        boolean boolean7 = board2.equals((java.lang.Object) positionSet6);
        ar.edu.unrc.game2048.model.Game game8 = new ar.edu.unrc.game2048.model.Game(board2);
        ar.edu.unrc.game2048.model.Board board9 = game8.getBoard();
        boolean boolean10 = game8.hasEmptyCells();
        ar.edu.unrc.game2048.model.Board board11 = game8.getBoard();
        ar.edu.unrc.game2048.model.Board board12 = game8.getBoard();
        java.lang.String str13 = board12.toString();
        int int14 = board12.getSize();
        org.junit.Assert.assertTrue("'" + int1 + "' != '" + 0 + "'", int1 == 0);
        org.junit.Assert.assertNotNull(board2);
        org.junit.Assert.assertTrue("'" + boolean5 + "' != '" + false + "'", boolean5 == false);
        org.junit.Assert.assertNotNull(positionSet6);
        org.junit.Assert.assertTrue("'" + boolean7 + "' != '" + false + "'", boolean7 == false);
        org.junit.Assert.assertNotNull(board9);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + true + "'", boolean10 == true);
        org.junit.Assert.assertNotNull(board11);
        org.junit.Assert.assertNotNull(board12);
// flaky "10) test3117(ar.edu.unrc.game2048.randoop.generated.RegressionTest6)":         org.junit.Assert.assertEquals("'" + str13 + "' != '" + "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |    4|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n" + "'", str13, "+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n|     |    2|     |     |\n+-----+-----+-----+-----+\n|     |     |    4|     |\n+-----+-----+-----+-----+\n|     |     |     |     |\n+-----+-----+-----+-----+\n");
        org.junit.Assert.assertTrue("'" + int14 + "' != '" + 4 + "'", int14 == 4);
    }

    @Test
    public void test3118() throws Throwable {
        if (debug)
            System.out.format("%n%s%n", "RegressionTest6.test3118");
        ar.edu.unrc.game2048.model.Board board0 = new ar.edu.unrc.game2048.model.Board();
        boolean boolean2 = board0.equals((java.lang.Object) 0L);
        java.util.Set<ar.edu.unrc.game2048.model.Position> positionSet3 = board0.getEmptyPositions();
        int int4 = board0.getSize();
        ar.edu.unrc.game2048.model.Game game5 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board6 = new ar.edu.unrc.game2048.model.Board(board0);
        ar.edu.unrc.game2048.model.Game game7 = new ar.edu.unrc.game2048.model.Game(board0);
        ar.edu.unrc.game2048.model.Board board8 = game7.getBoard();
        boolean boolean9 = game7.isWinning();
        boolean boolean10 = game7.isLosing();
        org.junit.Assert.assertTrue("'" + boolean2 + "' != '" + false + "'", boolean2 == false);
        org.junit.Assert.assertNotNull(positionSet3);
        org.junit.Assert.assertTrue("'" + int4 + "' != '" + 4 + "'", int4 == 4);
        org.junit.Assert.assertNotNull(board8);
        org.junit.Assert.assertTrue("'" + boolean9 + "' != '" + false + "'", boolean9 == false);
        org.junit.Assert.assertTrue("'" + boolean10 + "' != '" + false + "'", boolean10 == false);
    }
}
