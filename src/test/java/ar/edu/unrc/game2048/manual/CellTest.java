package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.unrc.game2048.Cell;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class CellTest {

    @ParameterizedTest(name = "merge {0} + {1} = {2}")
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
    void mergesEqualCellsIntoSum(int firstValue, int secondValue, int expectedValue) {
        Cell firstCell = new Cell(firstValue);
        Cell secondCell = new Cell(secondValue);

        Cell mergedCell = firstCell.mergeWith(secondCell);

        assertEquals(expectedValue, mergedCell.getValue());
        assertEquals(new Cell(expectedValue), mergedCell);
    }

    @Test
    void cellsWithDifferentValuesCannotMerge() {
        Cell cell = new Cell(2);
        Cell otherCell = new Cell(4);

        assertFalse(cell.canMergeWith(otherCell));
    }

    @Test
    void canMergeWithRejectsNull() {
        Cell cell = new Cell(2);

        assertThrows(IllegalArgumentException.class, () -> cell.canMergeWith(null));
    }

    @Test
    void mergeWithRejectsDifferentValues() {
        Cell cell = new Cell(2);
        Cell otherCell = new Cell(4);

        assertThrows(IllegalArgumentException.class, () -> cell.mergeWith(otherCell));
    }

    @Test
    void mergeWithRejectsNull() {
        Cell cell = new Cell(2);

        assertThrows(IllegalArgumentException.class, () -> cell.mergeWith(null));
    }

    @ParameterizedTest(name = "invalid value: {0}")
    @ValueSource(ints = {0, 1, -1, 3, 5, 6, 10, 100})
    void rejectsInvalidCellValue(int invalidValue) {
        IllegalArgumentException error =
            assertThrows(IllegalArgumentException.class, () -> new Cell(invalidValue));

        assertEquals(
            "Cell value must be a power of 2 greater than 1: " + invalidValue,
            error.getMessage());
    }

    @Test
    void emptyCellIsSingletonState() {
        assertTrue(Cell.EMPTY.isEmpty());
        assertEquals(0, Cell.EMPTY.getValue());
        assertTrue(Cell.EMPTY.repOK());
    }

    @Test
    void emptyCellsCannotMerge() {
        Cell emptyCell = Cell.EMPTY;
        Cell anotherEmptyCell = Cell.EMPTY;

        assertFalse(emptyCell.canMergeWith(anotherEmptyCell));
    }

    @Test
    void equalsFollowsValueEqualityContract() {
        Cell cell = new Cell(2);
        Cell sameValueCell = new Cell(2);
        Cell differentValueCell = new Cell(4);

        assertEquals(cell, cell);
        assertEquals(sameValueCell, cell);
        assertNotEquals(differentValueCell, cell);
        assertFalse(cell.equals(null));
        assertFalse(cell.equals("2"));
    }
}
