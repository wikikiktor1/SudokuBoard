package org.example.model;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.io.Serializable;

public class SudokuBox implements PropertyChangeListener, Serializable, Cloneable {
    public SudokuField[] box = new SudokuField[9];
    private SudokuVerifier verifier = new SudokuVerifier();

    public SudokuBox(SudokuField[] box) {
        this.box = box;
    }

    public boolean verify() {
        return verifier.verify(box);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof SudokuBox sudokuBox)) {
            return false;
        }

        return new EqualsBuilder().append(box, sudokuBox.box).isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(box).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("box", box)
                .toString();
    }

    @Override
    public void propertyChange(PropertyChangeEvent evt) {
        verify();
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        SudokuBox newBox = (SudokuBox) super.clone();
        SudokuField[] newFields = new SudokuField[box.length];

        for (int i = 0; i < box.length; i++) {
            newFields[i] = (SudokuField) box[i].clone();
        }

        newBox.box = newFields;

        return newBox;
    }
}
