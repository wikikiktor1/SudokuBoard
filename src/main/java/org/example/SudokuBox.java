package org.example;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.Arrays;
import java.util.Objects;

public class SudokuBox implements PropertyChangeListener {
    public SudokuField[] box = new SudokuField[9];

    public SudokuBox(SudokuField[] box) {
        this.box = box;
    }

    public boolean verify() {
        boolean[] tab = new boolean[9];
        for (SudokuField field : box) {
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
        SudokuBox sudokuBox = (SudokuBox) o;
        return Objects.deepEquals(box, sudokuBox.box);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(box);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        verify();
    }
}
