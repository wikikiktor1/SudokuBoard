package org.example.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class FileSudokuBoardDaoTest {
    private SudokuBoardDaoFactory factory;
    private SudokuSolver solver;
    private SudokuBoard sudokuBoard;
    private SudokuBoard checkerSudokuBoard;
    private Dao<SudokuBoard> file;
    private BacktrackingSudokuSolver bs;
    private FileSudokuBoardDao dao;
    private static final Logger logger = LoggerFactory.getLogger(FileSudokuBoardDaoTest.class);

    @BeforeEach
    void setUp() {
        factory = new SudokuBoardDaoFactory();
        solver = new BacktrackingSudokuSolver();
        sudokuBoard = new SudokuBoard(solver);
        sudokuBoard.solveGame();
        bs = new BacktrackingSudokuSolver();

        file = factory.getFileDao("test1");
        try {
            file.write("test1", sudokuBoard);
        } catch (WrongInputException e) {
            throw new RuntimeException(e);
        }
        try {
            checkerSudokuBoard = file.read("test1");
        } catch (WrongInputException e) {
            throw new RuntimeException(e);
        }

    }

    @Test
    void writeAndReadSudokuBoard() {
        bs.printBoard(sudokuBoard);
        bs.printBoard(checkerSudokuBoard);

        assertEquals(sudokuBoard, checkerSudokuBoard);
    }

    @Test
    void namesv1() {
        File folder = new File("boards");
        dao = new FileSudokuBoardDao("boards");
        assertTrue(dao.names().isEmpty());
    }

    @Test
    void namesv2() throws IOException {
        File folder = new File("boards");

        dao = new FileSudokuBoardDao("boards");

        File testFile = new File(folder, "board1.sudoku");
        File testFilev2 = new File(folder, "board2.sudoku");

        if (!testFile.exists()) {
            testFile.createNewFile();
        }
        if (!testFilev2.exists()) {
            testFilev2.createNewFile();
        }

        List<String> names = dao.names();

        logger.info("Zawartość listy: " + names);

        assertTrue(names.contains("board1.sudoku"));
        assertTrue(names.contains("board2.sudoku"));
        assertEquals(names.size(), 2);
    }

    @Test
    void resttestv1() {
        Path notExisting = Paths.get("abcd");
        try {
            Files.createFile(notExisting);
            dao = new FileSudokuBoardDao("boards");
            SudokuBoard test = dao.read(notExisting.toString());
            assertNull(test);
            Files.deleteIfExists(notExisting);
        } catch (IOException | WrongInputException e) {
            try {
                Files.deleteIfExists(notExisting);
            } catch (IOException ex) {
                logger.info(ex.getMessage());
            }

        }
    }

    @AfterEach
    void tearDown() {
        try {
            if (dao != null) {
                dao.close();
            }

            File directory = new File("boards");
            if (directory.exists() && directory.isDirectory()) {
                File[] files = directory.listFiles();
                if (files != null) {
                    for (File file : files) {
                        if (file.isFile()) {
                            file.delete();
                        }
                    }
                }
            }
        } catch (Exception e) {
            logger.error("Teardown function error: ", e);
        }
    }


}