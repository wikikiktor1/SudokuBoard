package org.example;

import java.util.Arrays;
import java.util.Objects;

public class SudokuRow {
    private SudokuField[] row = new SudokuField[9];

    public SudokuRow(SudokuField[] row) {
        this.row = row;
    }

    public boolean verify() {
        boolean[] tab = new boolean[9];
        for (SudokuField field : row) {
            int value = field.getFieldValue();
            if (value != 0) {
                if (tab[value - 1]) {
                    return false;
                } else {
                    tab[value - 1] = true;
                }
            }
        }
        return true;
    }
}