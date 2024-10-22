package org.example;

public class SudokuColumn {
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
            }
        }
        return true;
    }
}
