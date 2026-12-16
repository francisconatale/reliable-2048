package ar.edu.unrc.game2048.manual;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ar.edu.unrc.game2048.model.Cell;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

public class CellTest {

    @ParameterizedTest(name = "merge {0} + {0} = {1}")
    @CsvSource({
        "2, 4",
        "4, 8",
        "8, 16",
        "16, 32",
        "32, 64",
        "64, 128",
        "128, 256",
        "256, 512",
        "512, 1024",
        "1024, 2048"
    })
    void mergesEqualCellsIntoSum(int value, int expectedValue) {
        Cell cell = new Cell(value);
        Cell sameValueCell = new Cell(value);

        Cell mergedCell = cell.mergeWith(sameValueCell);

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
    void emptyCellIsEmpty() {
        assertTrue(Cell.EMPTY.isEmpty());
    }

    @Test
    void emptyCellValueIsZero() {
        assertEquals(0, Cell.EMPTY.getValue());
    }

    @Test
    void emptyCellSatisfiesRepresentationInvariant() {
        assertTrue(Cell.EMPTY.repOK());
    }

    @Test
    void emptyCellCannotMergeWithEmptyCell() {
        assertFalse(Cell.EMPTY.canMergeWith(Cell.EMPTY));
    }

    @Test
    void tileCannotMergeWithEmptyCell() {
        Cell tile = new Cell(2);

        assertFalse(tile.canMergeWith(Cell.EMPTY));
    }

    @Test
    void cellsWithSameValueAreEqual() {
        Cell cell = new Cell(2);
        Cell sameValueCell = new Cell(2);

        assertEquals(sameValueCell, cell);
    }

    @Test
    void cellsWithSameValueHaveSameHashCode() {
        Cell cell = new Cell(2);
        Cell sameValueCell = new Cell(2);

        assertEquals(cell.hashCode(), sameValueCell.hashCode());
    }

    @Test
    void cellsWithDifferentValuesAreNotEqual() {
        Cell cell = new Cell(2);
        Cell differentValueCell = new Cell(4);

        assertNotEquals(differentValueCell, cell);
    }

    @Test
    void cellIsNotEqualToNull() {
        Cell cell = new Cell(2);

        assertFalse(cell.equals(null));
    }

    @Test
    void cellIsNotEqualToDifferentType() {
        Cell cell = new Cell(2);
        String otherTypeValue = "2";

        assertFalse(cell.equals(otherTypeValue));
    }

    @Test
    void tileCellSatisfiesRepresentationInvariant() {
        Cell tile = new Cell(2);

        assertTrue(tile.repOK());
    }

    @Test
    void tileHashCodeIsNonZero() {
        Cell tile = new Cell(2);

        assertNotEquals(0, tile.hashCode());
    }

    @ParameterizedTest(name = "toString for value {0} is \"{1}\"")
    @CsvSource({
        "0, .",
        "4, 4"
    })
    void toStringFormatsEmptyAndTileCells(int value, String expectedText) {
        Cell cell = value == 0 ? Cell.EMPTY : new Cell(value);

        assertEquals(expectedText, cell.toString());
    }
}
