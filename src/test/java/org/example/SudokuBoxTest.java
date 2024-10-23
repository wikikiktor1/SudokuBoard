package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuBoxTest {

    @Test
    @DisplayName("test sudoku box verification")
    void verify() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(i+1);
        }
        SudokuBox box = new SudokuBox(test);
        assertTrue(box.verify());
    }
    @Test
    @DisplayName("test sudoku box verification (expected false)")
    void expectedWrongVerify() {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(1);
        }
        SudokuBox box = new SudokuBox(test);
        assertFalse(box.verify());
    }
}