package org.example;

import java.util.ArrayList;
import java.util.List;

public class SudokuField {
    private int value;
    private List<Observer> observers = new ArrayList<>();

    public int getFieldValue() {
        return value;
    }

    public void setFieldValue(int value) {
        this.value = value;
    }

    private void notifyObservers() {

    }
}
