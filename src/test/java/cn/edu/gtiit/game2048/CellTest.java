package cn.edu.gtiit.game2048;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sample tests for {@link Cell}. Extend this class with your own tests (Phase 2).
 */
@DisplayName("Cell")
class CellTest {

    @Test
    @DisplayName("a cell with value 0 is empty and equals Cell.EMPTY")
    void cellWithValueZeroIsEmpty() {
        Cell cell = new Cell(0);
        assertTrue(cell.isEmpty());
        assertEquals(0, cell.getValue());
        assertEquals(Cell.EMPTY, cell);
    }

    @Test
    @DisplayName("a cell with value 2 is not empty")
    void cellWithValueTwoIsNotEmpty() {
        Cell cell = new Cell(2);
        assertFalse(cell.isEmpty());
        assertEquals(2, cell.getValue());
    }

    @Test
    @DisplayName("an empty cell cannot merge with a non-empty cell")
    void emptyCellCannotMergeWithNonEmptyCell() {
        Cell cell = new Cell(2);
        boolean canMerge = Cell.EMPTY.canMergeWith(cell);
        boolean canMerge2 = cell.canMergeWith(Cell.EMPTY);
        assertFalse(canMerge);
        assertFalse(canMerge2);
    }

    @Test
    @DisplayName("two empty cells cannot merge")
    void twoEmptyCellsCannotMerge() {
        boolean canMerge = Cell.EMPTY.canMergeWith(Cell.EMPTY);
        assertFalse(canMerge);
    }

    @Test
    @DisplayName("two non-empty cells with the same value can merge")
    void nonEmptyCellsWithSameValueCanMerge() {
        Cell cell = new Cell(2);
        Cell anothercell = new Cell(2);
        boolean canMerge = cell.canMergeWith(anothercell);
        assertTrue(canMerge);
    }

    @Test
    @DisplayName("two non-empty cells with different values cannot merge")
    void nonEmptyCellsWithDifferentValuesCannotMerge() {
        Cell cell = new Cell(2);
        Cell anothercell = new Cell(4);
        boolean canMerge = cell.canMergeWith(anothercell);
        assertFalse(canMerge);
    }

    @Test
    @DisplayName("merging two equal cells returns a cell with twice the value")
    void mergeWithReturnsDoubledValue() {
        Cell cell1 = new Cell(4);
        Cell cell2 = new Cell(4);
        Cell mergecell = cell1.mergeWith(cell2);
        assertTrue(mergecell.getValue() == 8);
    }

    @Test
    @DisplayName("two cells with the same value are equal")
    void cellsWithSameValueAreEqual() {
        Cell cell1 = new Cell(4);
        Cell cell2 = new Cell(4);
        assertTrue(cell1.equals(cell2));
    }

    @Test
    @DisplayName("a cell equals itself")
    void cellEqualsItself() {
        Cell cell1 = new Cell(4);
        assertTrue(cell1.equals(cell1));
    }

    @Test
    @DisplayName("equal cells have the same hash code")
    void equalCellsHaveSameHashCode() {
        Cell cell1 = new Cell(4);
        Cell cell2 = new Cell(4);
        assertTrue(cell1.hashCode() == cell2.hashCode());
    }

    @Test
    @DisplayName("toString returns the tile value for a non-empty cell")
    void toStringReturnsValueForNonEmptyCell() {
        Cell cell1 = new Cell(4);
        assertTrue(cell1.toString().equals("4"));
    }

    @Test
    @DisplayName("toString returns a dot for an empty cell")
    void toStringReturnsDotForEmptyCell() {
        Cell cell1 = new Cell(0);
        assertTrue(cell1.toString().equals("."));
    }

    @Test
    @DisplayName("value of cell must not be negative")
    void cellValueMustNotNegative() {
        assertThrows(IllegalArgumentException.class, () -> new Cell(-1));
    }

    @Test
    @DisplayName("value of cell is a power of 2")
    void cellValueBePowerOfTwo() {
        assertThrows(IllegalArgumentException.class, () -> new Cell(3));
        assertThrows(IllegalArgumentException.class, () -> new Cell(6));
    }

    @Test 
    @DisplayName("cannot merge with null")
    void cannotMergeWithNull() {
        Cell cell = new Cell(4);
        assertThrows(NullPointerException.class, () -> cell.canMergeWith(null));
    }

    @Test 
    @DisplayName("merge with null throws error")
    void MergeWithNullError() {
        Cell cell = new Cell(4);
        assertThrows(NullPointerException.class, () -> cell.mergeWith(null));
    }

    @Test 
    @DisplayName("merge with null throws error")
    void cannotMergeWithTooLargeOrZero() {
        Cell cell = new Cell(4);
        assertThrows(IllegalArgumentException.class, () -> cell.mergeWith(new Cell(0)));
        Cell cell2 = new Cell(1073741824);
        assertThrows(IllegalArgumentException.class, () -> cell2.mergeWith(new Cell(1073741824)));
    }

    @Test 
    @DisplayName("different cells have different hash codes")
    void differentCellDifferentHashCode() {
        Cell cell = new Cell(4);
        Cell cell2 = new Cell(8);
        assertNotEquals(cell.hashCode(), cell2.hashCode());
    }

    @Test 
    @DisplayName("different cells are not equal.")
    void differentCellAreNotEqual() {
        Cell cell = new Cell(4);
        Cell cell2 = new Cell(8);
        assertFalse(cell.equals(cell2));
    }

    @Test 
    @DisplayName("cell is different to null.")
    void cellIsDifferentToNull() {
        Cell cell = new Cell(4);
        assertFalse(cell.equals(null));
    }

}
