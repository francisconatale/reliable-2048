package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.unrc.game2048.model.Position;
import org.junit.jupiter.api.Test;

public class PositionTest {

    @Test
    void positionIsEqualToItself() {
        Position position = new Position(1, 2);

        boolean areEqual = position.equals(position);

        assertTrue(areEqual);
    }

    @Test
    void positionsWithSameRowAndColumnAreEqual() {
        Position position = new Position(1, 2);
        Position samePosition = new Position(1, 2);

        boolean areEqual = position.equals(samePosition);

        assertTrue(areEqual);
    }

    @Test
    void equalPositionsHaveSameHashCode() {
        Position position = new Position(1, 2);
        Position samePosition = new Position(1, 2);

        int hashCode = position.hashCode();
        int sameHashCode = samePosition.hashCode();

        assertEquals(sameHashCode, hashCode);
    }

    @Test
    void positionsWithDifferentRowAreNotEqual() {
        Position position = new Position(1, 2);
        Position differentRow = new Position(0, 2);

        boolean areEqual = position.equals(differentRow);

        assertFalse(areEqual);
    }

    @Test
    void positionsWithDifferentColumnAreNotEqual() {
        Position position = new Position(1, 2);
        Position differentColumn = new Position(1, 0);

        boolean areEqual = position.equals(differentColumn);

        assertFalse(areEqual);
    }

    @Test
    void positionIsNotEqualToNull() {
        Position position = new Position(1, 2);
        Object other = null;

        boolean areEqual = position.equals(other);

        assertFalse(areEqual);
    }

    @Test
    void positionIsNotEqualToDifferentType() {
        Position position = new Position(1, 2);
        Object other = "pos";

        boolean areEqual = position.equals(other);

        assertFalse(areEqual);
    }

    @Test
    void toStringShowsRowAndColumn() {
        Position position = new Position(1, 2);
        String expectedText = "(1, 2)";

        String text = position.toString();

        assertEquals(expectedText, text);
    }
}
