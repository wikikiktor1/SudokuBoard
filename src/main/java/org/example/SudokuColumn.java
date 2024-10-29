package org.example;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Arrays;
import java.util.Objects;

public class SudokuColumn implements PropertyChangeListener {
    private SudokuField[] column = new SudokuField[9];
    private SudokuVerifier verifier = new SudokuVerifier();

    public SudokuColumn(SudokuField[] column) {
        this.column = column;
    }

    public boolean verify() {
        return verifier.verify(column);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SudokuColumn column1 = (SudokuColumn) o;
        return Objects.deepEquals(column, column1.column);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(column);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        verify();
    }
}
