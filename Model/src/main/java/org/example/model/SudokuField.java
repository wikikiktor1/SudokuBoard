package org.example.model;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.awt.*;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;

public class SudokuField implements Serializable, Cloneable, Comparable<SudokuField> {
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
    public void bindToTextField(javafx.scene.control.TextField textField) {
        // Aktualizuj TextField, gdy zmienia się wartość SudokuField
        this.addPropertyChangeListener(evt -> {
            if ("fieldValue".equals(evt.getPropertyName())) {
                String newValue = evt.getNewValue().toString();
                textField.setText("0".equals(newValue) ? "" : newValue);
            }
        });

        // Aktualizuj SudokuField, gdy zmienia się wartość TextField
        textField.textProperty().addListener((observable, oldValue, newValue) -> {
            try {
                this.setFieldValue(newValue.isEmpty() ? 0 : Integer.parseInt(newValue));
            } catch (NumberFormatException e) {
                textField.setText(oldValue); // Przywracanie starej wartości w przypadku nieprawidłowego wejścia
            }
        });
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof SudokuField that)) {
            return false;
        }

        return new EqualsBuilder().append(value, that.value).isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(value).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("value", value)
                .toString();
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public int compareTo(SudokuField o) {
        if (o == null) {
            throw new NullPointerException("NULL POINTER EXCEPTION!!!!");
        }

        return Integer.compare(this.value, o.value);
    }


}
