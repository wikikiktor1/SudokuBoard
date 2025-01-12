package org.example.model;

import java.sql.Connection;
import java.sql.SQLException;

public class SudokuBoardDaoFactory {
    public Dao<SudokuBoard> getFileDao(String fileName) {
        return new FileSudokuBoardDao(fileName);
    }

    public Dao<SudokuBoard> getDbDao(String filename) {
        try {
            return new JdbcSudokuBoardDao(filename);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
