package org.example.model;

public class DataAccessExceptions extends Exceptions {
    public DataAccessExceptions(String message) {
        super(message);
    }

    public DataAccessExceptions(String message, Throwable cause) {
        super(message, cause);
    }
}
