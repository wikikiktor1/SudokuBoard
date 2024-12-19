package org.example.model;

import java.io.Serializable;

public class SudokuVerifier implements Serializable {

    public boolean verify(SudokuField[] fields) {
        boolean[] tab = new boolean[9];
        for (SudokuField field : fields) {
            int value = field.getFieldValue();
            if (value != 0) {
                if (tab[value - 1]) {
                    return false;
                }
                tab[value - 1] = true;
            }
        }
        for (int i = 0; i < 9; i++) {
            if (!tab[i]) {
                return false;
            }
        }
        return true;
    }

}
