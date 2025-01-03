package org.example.model;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.file.Files;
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
        file.write("test1", sudokuBoard);
        checkerSudokuBoard = file.read("test1");
    }

    @Test
    void writeAndReadSudokuBoard() {
        bs.printBoard(sudokuBoard);
        bs.printBoard(checkerSudokuBoard);

        assertEquals(sudokuBoard, checkerSudokuBoard);
    }

    @Test
    void names() {
        try {
            Files.createFile(Paths.get("boards", "file1.txt"));
            Files.createFile(Paths.get("boards", "file2.txt"));
            Files.createFile(Paths.get("boards", "file3.txt"));
            dao = new FileSudokuBoardDao("testy");

            List<String> namesL = dao.names();
            assertEquals(4, namesL.size());
            assertTrue(namesL.contains("file1"));
            assertTrue(namesL.contains("file2"));
            assertTrue(namesL.contains("file3"));
            assertTrue(namesL.contains("test1"));

            System.out.println(namesL);

        } catch (IOException e) {
            logger.error("IOException error: ", e);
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