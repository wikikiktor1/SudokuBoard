package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CloneTest {
    @Test
    @DisplayName("clone board test")
    public void cloneTesterV1() throws CloneNotSupportedException {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard original = new SudokuBoard(solver);
        original.solveGame();
        SudokuBoard cloned = (SudokuBoard) original.clone();

        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        System.out.println(bs.printBoard(original));
        System.out.println(bs.printBoard(cloned));

        assertNotSame(original, cloned);
        assertTrue(original.equals(cloned));
    }

    @Test
    @DisplayName("clone columns test")
    public void cloneTesterV2() throws CloneNotSupportedException {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(1);
        }

        SudokuColumn original = new SudokuColumn(test);
        SudokuColumn cloned = (SudokuColumn) original.clone();

        assertNotSame(original, cloned);
        assertTrue(original.equals(cloned));
    }

    @Test
    @DisplayName("clone rows test")
    public void cloneTesterV3() throws CloneNotSupportedException {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(1);
        }

        SudokuRow original = new SudokuRow(test);
        SudokuRow cloned = (SudokuRow) original.clone();

        assertNotSame(original, cloned);
        assertTrue(original.equals(cloned));
    }

    @Test
    @DisplayName("clone box test")
    public void cloneTesterV4() throws CloneNotSupportedException {
        SudokuField[] test = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test[i] = new SudokuField();
            test[i].setFieldValue(1);
        }

        SudokuBox original = new SudokuBox(test);
        SudokuBox cloned = (SudokuBox) original.clone();

        assertNotSame(original, cloned);
        assertTrue(original.equals(cloned));
    }

    @Test
    @DisplayName("testing nullptr")
    public void compareFieldsV1() throws CloneNotSupportedException {
        SudokuField[] test1 = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test1[i] = new SudokuField();
            test1[i].setFieldValue(1);
        }
        SudokuField[] test2 = new SudokuField[1];

        assertThrows(NullPointerException.class, () -> test2[0].compareTo(null));
    }

    @Test
    @DisplayName("testing equal fields")
    public void compareFieldsV2() throws CloneNotSupportedException {
        SudokuField[] test1 = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test1[i] = new SudokuField();
            test1[i].setFieldValue(1);
        }

        SudokuField[] test2 = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            test2[i] = new SudokuField();
            test2[i].setFieldValue(1);
        }

        for (int j = 0; j < 9; j++) {
            assertTrue(test1[j].compareTo(test2[j]) == 0);
        }
    }

    @Test
    @DisplayName("testing > field")
    public void compareFieldsV3() throws CloneNotSupportedException {
        SudokuField[] test1 = new SudokuField[1];
        SudokuField[] test2 = new SudokuField[1];

        test1[0] = new SudokuField();
        test2[0] = new SudokuField();

        test1[0].setFieldValue(3);
        test2[0].setFieldValue(1);

        assertTrue(test1[0].compareTo(test2[0]) > 0);
    }

    @Test
    @DisplayName("testing < field")
    public void compareFieldsV4() throws CloneNotSupportedException {
        SudokuField[] test1 = new SudokuField[1];
        SudokuField[] test2 = new SudokuField[1];

        test1[0] = new SudokuField();
        test2[0] = new SudokuField();

        test1[0].setFieldValue(3);
        test2[0].setFieldValue(7);

        assertTrue(test1[0].compareTo(test2[0]) < 0);
    }

}
