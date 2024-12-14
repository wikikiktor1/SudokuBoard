package org.example.view;

import javafx.util.converter.IntegerStringConverter;

public class CustomIntegerStringConverter extends IntegerStringConverter {

    @Override
    public Integer fromString(String s) {
        if(s == null || s.isBlank()) return 0;
        return super.fromString(s);
    }

    @Override
    public String toString(Integer integer) {
        if (integer == null || integer.intValue() == 0) return "";
        return super.toString(integer);
    }
}
