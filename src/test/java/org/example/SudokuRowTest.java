package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuRowTest {

    @Test
    @DisplayName("test sudoku row verification")
    public void verify() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(i+1);
        }
        SudokuRow row = new SudokuRow(test);
        assertTrue(row.verify());
    }

    @Test
    @DisplayName("test sudoku row verification (expected false)")
    public void expectedWrongVerify() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(1);
        }
        SudokuRow row = new SudokuRow(test);
        assertFalse(row.verify());
    }
}