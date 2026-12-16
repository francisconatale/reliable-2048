package ar.edu.unrc.game2048.manual;

import ar.edu.unrc.game2048.*;
import ar.edu.unrc.game2048.move.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

public class CellTest {

    @ParameterizedTest(name = "{index}: cell({0}) + cell({1}) -> {2}")
    @CsvSource({
        "2, 2, 4",
        "4, 4, 8",
        "8, 8, 16",
        "16, 16, 32",
        "32, 32, 64",
        "64, 64, 128",
        "128, 128, 256",
        "256, 256, 512",
        "512, 512, 1024",
        "1024, 1024, 2048"
    })
    public void testMergeWithParameterized(int firstValue, int secondValue, int expectedResult) {
        Cell origin = new Cell(firstValue);
        Cell target = new Cell(secondValue);
        Cell result = origin.mergeWith(target);
        assertEquals(expectedResult, result.getValue());
        assertEquals(new Cell(expectedResult), result);
    }

    @Test
    public void differentCellsCannotMerge() {
        Cell origin = new Cell(2);
        Cell target = new Cell(4);
        assertFalse(origin.canMergeWith(target));
    }

    @Test
    public void canMergeWithNullThrowsException() {
        Cell cell = new Cell(2);
        assertThrows(IllegalArgumentException.class, () -> cell.canMergeWith(null));
    }

    @Test
    public void mergeCellDifferentValuesThrowsArgumentException() {
        Cell origin = new Cell(2);
        Cell target = new Cell(4);
        assertThrows(IllegalArgumentException.class, () -> origin.mergeWith(target));
    }

    @Test
    public void mergeWithNullThrowsException() {
        Cell cell = new Cell(2);
        assertThrows(IllegalArgumentException.class, () -> cell.mergeWith(null));
    }

    @ParameterizedTest(name = "new Cell({0}) lanza IllegalArgumentException")
    @ValueSource(ints = {0, 1, -1, 3, 5, 6, 10, 100})
    public void invalidCellValueThrowsException(int invalidValue) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Cell(invalidValue));
        assertEquals("Cell value must be a power of 2 greater than 1: " + invalidValue, ex.getMessage());
    }

    @Test
    public void emptyCellIsSingletonAndSatisfiesRepOk() {
        assertTrue(Cell.EMPTY.isEmpty());
        assertEquals(0, Cell.EMPTY.getValue());
        assertTrue(Cell.EMPTY.repOK());
    }

    @Test
    public void testEmptyCellCannotMerge() {
        Cell cell = Cell.EMPTY;
        Cell otherCell = Cell.EMPTY;
        assertFalse(cell.canMergeWith(otherCell));
    }

    @Test
    public void equalsContract() {
        Cell a = new Cell(2);
        assertEquals(a, a);
        assertEquals(new Cell(2), a);
        assertNotEquals(new Cell(4), a);
        assertNotEquals(null, a);
        assertNotEquals("2", a);
    }
}
