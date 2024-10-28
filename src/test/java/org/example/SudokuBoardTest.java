package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SudokuBoardTest {
    @Test
    @DisplayName("equals override test v1 - comparing the same object")
    public void equalsTest1() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        assertTrue(board.equals(board));
    }

    @Test
    @DisplayName("equals override test v2 - comparing with null")
    public void equalsTest2() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        assertFalse(board.equals(null));
    }

    @Test
    @DisplayName("equals override test v3 - comparing two different object types")
    public void equalsTest3() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        int wrongObject = 3;
        assertFalse(board.equals(wrongObject));
    }

    @Test
    @DisplayName("hash code test - two different boards = we expect different hash codes")
    public void hashCodeTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);

        board1.solveGame();
        board2.solveGame();

        assertFalse(board1.hashCode() == board2.hashCode());
    }

    @Test
    @DisplayName("getter test rows")
    void getRowTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);

        for(int i = 0; i < 9 ; i++){
            board1.setCoordinate(i,0,i+1);
            board2.setCoordinate(i,0,i+1);
        }
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        System.out.println(bs.printBoard(board1));
        System.out.println(bs.printBoard(board2));

        equals(board1.getRow(0) == board2.getRow(0));
    }


    @Test
    @DisplayName("getter test columns")
    void getColumnTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);

        for(int i = 0; i < 9 ; i++){
            board1.setCoordinate(0,i,i+1);
            board2.setCoordinate(0,i,i+1);
        }
    BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        System.out.println(bs.printBoard(board1));
        System.out.println(bs.printBoard(board2));

        equals(board1.getColumn(0) == board2.getColumn(0));
    }

    @Test
    @DisplayName("getter test box")
    void getBoxTest() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board1 = new SudokuBoard(solver);
        SudokuBoard board2 = new SudokuBoard(solver);

        int pom = 1;

        for(int i = 0; i < 3 ; i++){
            for(int j = 0; j < 3; j++){
                    board1.setCoordinate(i,j,pom);
                    board2.setCoordinate(i,j,pom);
                    pom++;
                }
            }

        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();
        System.out.println(bs.printBoard(board1));
        System.out.println(bs.printBoard(board2));

        equals(board1.getBox(0,0) == board2.getBox(0,0));
    }
    @Test
    @DisplayName("testing checkBoard function")
    void boxChecker() {
        SudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard sudokuBoard = new SudokuBoard(solver);
        sudokuBoard.solveGame();
        BacktrackingSudokuSolver bs = new BacktrackingSudokuSolver();

        boolean result = true;
        if(!sudokuBoard.checkBoard()) {
            result = false;
        }
        else {
            result = true;
        }
        assertTrue(result);
    }
}