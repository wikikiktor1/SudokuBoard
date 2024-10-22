package org.example;

public class SudokuBox {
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
            }
        }
        return true;
    }
}
