package org.example.model;

import org.apache.commons.lang3.builder.ToStringBuilder;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serializable;

public class SudokuRow implements PropertyChangeListener, Serializable, Cloneable {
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

        if (!(o instanceof SudokuRow sudokuRow)) {
            return false;
        }

        return new org.apache.commons.lang3.builder.EqualsBuilder().append(row, sudokuRow.row).isEquals();
    }

    @Override
    public int hashCode() {
        return new org.apache.commons.lang3.builder.HashCodeBuilder(17, 37).append(row).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("row", row)
                .toString();
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        verify();
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        SudokuRow newRows = (SudokuRow) super.clone();
        SudokuField[] newFields = new SudokuField[row.length];

        for (int i = 0; i < row.length; i++) {
            newFields[i] = (SudokuField) row[i].clone();
        }
        newRows.row = newFields;

        return newRows;
    }
}