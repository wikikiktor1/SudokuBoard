package org.example.model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcSudokuBoardDao implements Dao<SudokuBoard>, AutoCloseable {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/admindb";
    private static final String DB_USER = "admin";
    private static final String DB_PASSWORD = "admin";
    private String fileName;

    public JdbcSudokuBoardDao(String fileName) throws SQLException {
        this.fileName = fileName;
    }

    private Connection makeConnection(String URL) throws DataBaseExceptions {
        Connection connection;
        try {
            connection = DriverManager.getConnection(URL);
        } catch (SQLException e) {
            throw new DataBaseExceptions(e);
        }
        return connection;
    }

    @Override
    public SudokuBoard read(String name) throws WrongInputException {
        SudokuBoard sudokuBoard;
        String URL = DB_URL + "/" + fileName;
        Connection connection = null;
        try {
            connection = makeConnection(URL);
        } catch (DataBaseExceptions e) {
            throw new RuntimeException(e);
        }
        String loadBoard = "SELECT id FROM sudokuBoards WHERE name = ?";
        String loadFields = "SELECT row, col, value FROM sudokuFields WHERE boardNum = ? ORDER BY row, col";

        try (PreparedStatement loadStat = connection.prepareStatement(loadBoard)) {
            loadStat.setString(1, name);

            try (ResultSet resultSetBoard = loadStat.executeQuery()) {
                if (resultSetBoard.next()) {
                    int boardId = resultSetBoard.getInt("id");

                    sudokuBoard = new SudokuBoard(new BacktrackingSudokuSolver());

                    try (PreparedStatement pstmtFields = connection.prepareStatement(loadFields)) {
                        pstmtFields.setInt(1, boardId);
                        try (ResultSet resultSetFields = pstmtFields.executeQuery()) {
                            while (resultSetFields.next()) {
                                int row = resultSetFields.getInt("row");
                                int column = resultSetFields.getInt("col");
                                int value = resultSetFields.getInt("value");
                                sudokuBoard.setCoordinate(row, column, value);
                            }
                        }
                    }
                } else {
                    throw new WrongInputException("Board: " + name + " not found.");
                }
            }
        } catch (SQLException e) {
            throw new WrongInputException("Read error:", e);
        }
        return sudokuBoard;
    }

    @Override
    public void write(String name, SudokuBoard board) throws WrongInputException {
        String URL = DB_URL + "/" + fileName;
        Connection connection = null;
        try {
            connection = makeConnection(URL);
        } catch (DataBaseExceptions e) {
            throw new RuntimeException(e);
        }
        String insertBoard = "INSERT INTO sudokuBoards (name) VALUES (?) RETURNING id";
        String insertField = "INSERT INTO sudokuFields (boardNum, row, col, value) VALUES (?, ?, ?, ?)";

        try {
            connection.setAutoCommit(false);

            int boardId;
            try (PreparedStatement stat = connection.prepareStatement(insertBoard)) {
                stat.setString(1, name);

                try (ResultSet key = stat.executeQuery()) {
                    if (key.next()) {
                        boardId = key.getInt(1);
                    } else {
                        throw new WrongInputException("Board not created");
                    }
                }
            }

            for (int row = 0; row < 9; row++) {
                for (int col = 0; col < 9; col++) {
                    int value = board.getBoard()[row][col].getFieldValue();

                    try (PreparedStatement fieldCreator = connection.prepareStatement(insertField)) {
                        fieldCreator.setInt(1, boardId);
                        fieldCreator.setInt(2, row);
                        fieldCreator.setInt(3, col);
                        fieldCreator.setInt(4, value);
                        fieldCreator.executeUpdate();
                    }
                }
            }

            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException rollbackEx) {
                rollbackEx.printStackTrace();
            }
            throw new WrongInputException("Board not created: ", e);
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException autoCommitEx) {
                autoCommitEx.printStackTrace();
            }
        }
    }

    @Override
    public List<String> names() {
        return List.of();
    }

    @Override
    public void close() throws SQLException {

    }
}
