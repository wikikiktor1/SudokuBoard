package org.example.model;

import java.sql.SQLException;

public class DataBaseExceptions extends Exceptions {
    public DataBaseExceptions(String message) {
        super(message);
    }

    public DataBaseExceptions(SQLException e) {
        super();
    }
}
