package org.example;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.util.Objects;

public class SudokuField {
    private int value;
    private PropertyChangeSupport support = new PropertyChangeSupport(this);

    public int getFieldValue() {
        return value;
    }

    public void setFieldValue(int value) {
        int oldValue = this.value;
        this.value = value;
        notifyObservers(oldValue, value);
        /*
        if (!validate()) {
            this.value = oldValue;
            notifyObservers(value, oldValue); // Notify that we reverted
        }
        */

    }

    private void notifyObservers(int oldValue, int newValue) {
        support.firePropertyChange("fieldValue", oldValue, newValue);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        this.support.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        this.support.removePropertyChangeListener(listener);
    }
    /*
    private boolean validate() {
        for (PropertyChangeListener listener : support.getPropertyChangeListeners()) {
            if (listener instanceof SudokuRow) {
                if (!((SudokuRow) listener).verify()) {
                    return false;
                }
            } else if (listener instanceof SudokuColumn) {
                if (!((SudokuColumn) listener).verify()) {
                    return false;
                }
            } else if (listener instanceof SudokuBox) {
                if (!((SudokuBox) listener).verify()) {
                    return false;
                }
            }
        }
        return true;
    }
    */

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SudokuField that = (SudokuField) o;
        return value == that.value;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }
}
