package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.concurrent.atomic.AtomicBoolean;

import static org.junit.jupiter.api.Assertions.*;

class SudokuFieldTest {
    private static final Logger logger = LoggerFactory.getLogger(SudokuFieldTest.class);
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

    @Test
    @DisplayName("check if observer pattern works correctly")
    void observerChecker() {
        SudokuField field = new SudokuField();
        AtomicBoolean listenerSignal = new AtomicBoolean(false);

        PropertyChangeListener listener = (PropertyChangeEvent evt) -> {
            logger.info("Listener: {}", evt);
            listenerSignal.set(true);
        };

        field.addPropertyChangeListener(listener);
        field.setFieldValue(1);
        assertEquals(1, field.getFieldValue());
        assertTrue(listenerSignal.get());

        listenerSignal.set(false);

        field.setFieldValue(2);
        assertEquals(2, field.getFieldValue());
        assertTrue(listenerSignal.get());

        listenerSignal.set(false);

        field.removePropertyChangeListener(listener);
        field.setFieldValue(3);
        assertEquals(3, field.getFieldValue());
        assertFalse(listenerSignal.get());
    }

    @Test
    @DisplayName("equals override test v1 - comparing the same object")
    public void equalsTest1() {
        SudokuField field = new SudokuField();
        field.setFieldValue(1);
        assertTrue(field.equals(field));
    }

    @Test
    @DisplayName("equals override test v2 - comparing with null")
    public void equalsTest2() {
        SudokuField field = new SudokuField();
        field.setFieldValue(1);
        assertFalse(field.equals(null));
    }

    @Test
    @DisplayName("equals override test v3 - comparing two different object types")
    public void equalsTest3() {
        SudokuField field = new SudokuField();
        field.setFieldValue(1);
        int wrongObject = 3;
        assertFalse(field.equals(wrongObject));
    }

    @Test
    @DisplayName("string maker tester")
    void stringMaker() {
        SudokuField[] test1 = new SudokuField[1];
        SudokuField[] test2 = new SudokuField[1];

        test1[0] = new SudokuField();
        test2[0] = new SudokuField();
        test1[0].setFieldValue(1);
        test2[0].setFieldValue(1);

        logger.info("Test1 toString: {}", test1[0].toString());
        logger.info("Test2 toString: {}", test2[0].toString());
    }

    @Test
    public void comparetester() {
        SudokuField field = new SudokuField();
        assertThrows(NullPointerException.class, () -> field.compareTo(null), "NULL POINTER EXCEPTION!!!!");
    }
}