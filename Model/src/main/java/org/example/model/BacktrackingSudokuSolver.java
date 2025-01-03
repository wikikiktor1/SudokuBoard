package org.example.model;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BacktrackingSudokuSolver implements SudokuSolver, Serializable {
    private static final Logger logger = LoggerFactory.getLogger(BacktrackingSudokuSolver.class);

    @Override
    public boolean solve(SudokuBoard board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board.getCoordinate(i, j) == 0) {
                    List<Integer> boardNew = new ArrayList<>();
                    for (int k = 1; k <= 9; k++) {
                        boardNew.add(k);
                    }
                    Collections.shuffle(boardNew);

                    int[] boardInt = boardNew.stream().mapToInt(k -> k).toArray();

                    for (int z = 0; z < 9; z++) {
                        int number = boardInt[z];

                        if (isNumberInSquare(board.getBoard(), i, j, boardInt, z)) {
                            board.board[i][j].setFieldValue(number);

                            if (solve(board)) {
                                return true;
                            }

                            board.board[i][j].setFieldValue(0);
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isNumberInRow(SudokuField[][] board, int row, int[] number, int k) {
        for (int i = 0; i < 9; i++) {
            if (board[row][i].getFieldValue() == number[k]) {
                return true;
            }
        }
        return false;
    }

    private boolean isNumberInColumn(SudokuField[][] board, int column, int[] number, int k) {
        for (int i = 0; i < 9; i++) {
            if (board[i][column].getFieldValue() == number[k]) {
                return true;
            }
        }
        return false;
    }

    private boolean isNumberInBox(SudokuField[][] board, int row, int column, int[] number, int k) {
        int localBoxRow = row - row % 3;
        int localBoxColumn = column - column % 3;

        for (int i = localBoxRow; i < localBoxRow + 3; i++) {
            for (int j = localBoxColumn; j < localBoxColumn + 3; j++) {
                if (board[i][j].getFieldValue() == number[k]) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean isNumberInSquare(SudokuField[][] board, int row, int column, int[] number, int k) {
        return !isNumberInBox(board, row, column, number, k)
                && !isNumberInRow(board, row, number, k)
                && !isNumberInColumn(board, column, number, k);
    }

    public static String printBoard(SudokuBoard board) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                builder.append(board.getCoordinate(i, j) + " ");
            }
            builder.append("\n");
        }

        String table = builder.toString();
        logger.info("Board looks like that right now:\n{}", table);
        return table;
    }

    public boolean isBoardCorrect(SudokuBoard board) {
        SudokuField[][] wholeBoard = board.getBoard();
        int[] wholeNumbers = new int[9];

        for (int i = 0; i < 9; i++) {
            wholeNumbers[i] = i + 1;
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (!isNumberInRow(wholeBoard, i, wholeNumbers, j)
                        || !isNumberInColumn(wholeBoard, i, wholeNumbers, j)
                        || !isNumberInBox(wholeBoard, i - i % 3, j - j % 3, wholeNumbers, j)) {
                    return false;
                }
            }
        }
        return true;
    }
}