package org.example.model;

import java.sql.Connection;
import java.sql.SQLException;

public class SudokuBoardDaoFactory {
    public Dao<SudokuBoard> getFileDao(String fileName) {
        return new FileSudokuBoardDao(fileName);
    }

    public Dao<SudokuBoard> getDBDao(String fileName) {
        try {
            return new DBSudokuBoardDao(fileName);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
