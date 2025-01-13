package org.example.model;

import java.sql.SQLException;

public class DataBaseExceptions extends Exceptions {
    public DataBaseExceptions(String message) {
        super(message);
    }

    public DataBaseExceptions(SQLException ex) {
        super(ex.getMessage());
    }

    public DataBaseExceptions(String message, Throwable cause) {
        super(message, cause);
    }
}
