package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.unrc.game2048.Position;
import org.junit.jupiter.api.Test;

public class PositionTest {

    @Test
    void equalsUsesRowAndColumnAndHashCodeMatches() {
        Position position = new Position(1, 2);
        Position samePosition = new Position(1, 2);
        Position differentRow = new Position(0, 2);
        Position differentColumn = new Position(1, 0);

        assertTrue(position.equals(position));
        assertTrue(position.equals(samePosition));
        assertEquals(position.hashCode(), samePosition.hashCode());
        assertFalse(position.equals(differentRow));
        assertFalse(position.equals(differentColumn));
        assertFalse(position.equals(null));
        assertFalse(position.equals("pos"));
        assertEquals("(1, 2)", position.toString());
    }
}
