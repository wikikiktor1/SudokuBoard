package org.example.model;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import static org.junit.jupiter.api.Assertions.*;

class JdbcSudokuBoardDaoTest {
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/admindb";
    private static final String DB_USER = "admin";
    private static final String DB_PASSWORD = "admin";
    private static final Logger logger = LoggerFactory.getLogger(JdbcSudokuBoardDaoTest.class);

    private static SudokuSolver solver;
    private static SudokuBoard sudokuBoard1;

    @BeforeAll
    static void setUp() {
        try {
            solver = new BacktrackingSudokuSolver();
            sudokuBoard1 = new SudokuBoard(solver);
            sudokuBoard1.solveGame();

            try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                 Statement stmt = connection.createStatement()) {

                stmt.execute("CREATE TABLE IF NOT EXISTS sudokuBoards (" +
                        "id SERIAL PRIMARY KEY, name VARCHAR(255) UNIQUE)");
                stmt.execute("CREATE TABLE IF NOT EXISTS sudokuFields (" +
                        "id SERIAL PRIMARY KEY, boardNum INTEGER, row INTEGER, col INTEGER, value INTEGER," +
                        "FOREIGN KEY (boardNum) REFERENCES sudokuBoards (id))");
            }
        } catch (SQLException e) {
            logger.error("Error while setting up database for tests", e);
            throw new RuntimeException("Database setup failed", e);
        }
    }

    @AfterEach
    void tearDown() {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = connection.createStatement()) {

            stmt.execute("DELETE FROM sudokuFields");
            stmt.execute("DELETE FROM sudokuBoards");
        } catch (SQLException e) {
            logger.warn("Error while cleaning up the database: ", e);
        }
    }

    @Test
    void testv1() {
        assertDoesNotThrow(() -> {
            try (JdbcSudokuBoardDao dao = new JdbcSudokuBoardDao(DB_URL)) {
                dao.write("TestBoard123", sudokuBoard1);

                SudokuBoard readBoard = dao.read("TestBoard123");

                assertNotSame(sudokuBoard1, readBoard);
                assertEquals(sudokuBoard1, readBoard);
                logger.info("Test is correct- object is different but equal to the original one.");
            }
        });
    }


    @Test
    void testv2() throws Exception {
        try (JdbcSudokuBoardDao dao = new JdbcSudokuBoardDao(DB_URL)) {
            String boardName = "TransactionTest";
            SudokuBoard invalidBoard = null;

            dao.write("CorrectBoard", sudokuBoard1);

            assertThrows(Exception.class, () -> {
                try {
                    dao.write(boardName, invalidBoard);
                } catch (Exception e) {
                    logger.warn("Transaction failed");
                    throw e;
                }
            });

            assertThrows(Exception.class, () -> dao.read(boardName));
        }
    }

    @AfterAll
    static void tearDownDB() {
        try (Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
             Statement stmt = connection.createStatement()) {

            stmt.execute("DROP TABLE IF EXISTS sudokuFields");
            stmt.execute("DROP TABLE IF EXISTS sudokuBoards");
        } catch (SQLException e) {
            logger.warn("Error while deleting the database: ", e);
        }
    }
}
