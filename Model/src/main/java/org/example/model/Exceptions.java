package org.example.model;

import java.util.ResourceBundle;

public class Exceptions extends Exception {
    private static final ResourceBundle exceptionInfo = ResourceBundle.getBundle("exceptionInfo");

    public Exceptions(String message) {
        super(exceptionInfo.getString(message));
    }

    public Exceptions(String message, Throwable cause) {
        super(exceptionInfo.getString(message), cause);
    }

    public Exceptions() {

    }
}
