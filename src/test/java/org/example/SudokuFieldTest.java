package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SudokuFieldTest {

    @Test
    @DisplayName("check if field getter works")
    void getFieldValue() {
        SudokuField field = new SudokuField();
        field.setFieldValue(1);
        assertEquals(1, field.getFieldValue());
    }

    @Test
    @DisplayName("check if field setter works")
    void setFieldValue() {
        SudokuField field = new SudokuField();
        field.setFieldValue(1);
        assertEquals(1, field.getFieldValue());
        field.setFieldValue(2);
        assertEquals(2, field.getFieldValue());
    }
}