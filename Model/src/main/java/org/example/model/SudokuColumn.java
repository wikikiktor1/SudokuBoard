package org.example.model;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serializable;

public class SudokuColumn implements PropertyChangeListener, Serializable, Cloneable {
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

        if (!(o instanceof SudokuColumn that)) {
            return false;
        }

        return new EqualsBuilder().append(column, that.column).isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(column).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("column", column)
                .toString();
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        verify();
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        SudokuColumn newCol = (SudokuColumn) super.clone();
        SudokuField[] newFields = new SudokuField[column.length];

        for (int i = 0; i < column.length; i++) {
            newFields[i] = (SudokuField) column[i].clone();
        }

        newCol.column = newFields;

        return newCol;
    }
}
