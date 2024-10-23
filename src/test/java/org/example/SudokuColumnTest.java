package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuColumnTest {
    @Test
    @DisplayName("test sudoku column verification")
    void verify() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(i+1);
        }
        SudokuColumn col = new SudokuColumn(test);
        assertTrue(col.verify());
    }
}