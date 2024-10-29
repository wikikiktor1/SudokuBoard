package org.example;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Arrays;
import java.util.Objects;

public class SudokuColumn implements PropertyChangeListener {
    private SudokuField[] column = new SudokuField[9];

    public SudokuColumn(SudokuField[] column) {
        this.column = column;
    }

    public boolean verify() {
        boolean[] tab = new boolean[9];
        for (SudokuField field : column) {
            int value = field.getFieldValue();
            if (value != 0) {
                if (tab[value - 1]) {
                    return false;
                } else {
                    tab[value - 1] = true;
                }
            } else {
                return false;
            }
        }
        return true;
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
