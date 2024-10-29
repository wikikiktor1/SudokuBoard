package org.example;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Arrays;
import java.util.Objects;

public class SudokuRow implements PropertyChangeListener {
    private SudokuField[] row = new SudokuField[9];
    private SudokuVerifier verifier = new SudokuVerifier();

    public SudokuRow(SudokuField[] row) {
        this.row = row;
    }

    public boolean verify() {
        return verifier.verify(row);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SudokuRow sudokuRow = (SudokuRow) o;
        return Objects.deepEquals(row, sudokuRow.row);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(row);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        verify();
    }
}