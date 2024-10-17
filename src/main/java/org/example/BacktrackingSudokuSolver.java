package org.example;

import java.util.Random;

public class BacktrackingSudokuSolver implements SudokuSolver {
    @Override
    public boolean solve(SudokuBoard board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board.getCoordinate(i,j) == 0) {
                    int[] tab = new int [9];
                    for (int z = 0; z < 9; z++) {
                        tab[z] = z + 1;
                    }
                    Random rnd = new Random();
                    for (int z = tab.length - 1; z >= 0; z--) {
                        int index = rnd.nextInt(z + 1);
                        int a = tab[index];
                        tab[index] = tab[z];
                        tab[z] = a;
                    }
                    for (int k = 0; k < 9; k++) {
                        if (isNumberInSquare(board.getBoard(),i,j,tab,k)) {
                            board.setCoordinate(i,j,tab[k]);

                            if (solve(board)) {
                                return true;
                            } else {
                                board.setCoordinate(i,j,0);
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    private static boolean isNumberInRow(int[][] board, int row, int[] number, int k) {
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == number[k]) {
                return true;
            }
        }
        return false;
    }

    private static boolean isNumberInColumn(int[][] board, int column, int[] number, int k) {
        for (int i = 0; i < 9; i++) {
            if (board[i][column] == number[k]) {
                return true;
            }
        }
        return false;
    }

    private static boolean isNumberInBox(int[][] board, int row, int column, int[] number, int k) {
        int localBoxRow = row - row % 3;
        int localBoxColumn = column - column % 3;

        for (int i = localBoxRow; i < localBoxRow + 3; i++) {
            for (int j = localBoxColumn; j < localBoxColumn + 3; j++) {
                if (board[i][j] == number[k]) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isNumberInSquare(int[][] board, int row, int column, int[] number, int k) {
        return !isNumberInBox(board,row,column,number,k)
                && !isNumberInRow(board,row,number,k)
                && !isNumberInColumn(board,column,number,k);
    }
}
