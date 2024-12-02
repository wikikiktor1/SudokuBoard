package org.example.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
class DifficultyTest {
    @Test
    @DisplayName("Difficulty Test")
    void test() {
        BacktrackingSudokuSolver solver = new BacktrackingSudokuSolver();
        SudokuBoard board = new SudokuBoard(solver);
        Difficulty difficulty = Difficulty.HARD;
        board.solveGame();
        difficulty.prepareBoard(board);
        int k = 0;
        for(int i = 0; i < 9; i++)
        {
            for (int j = 0; j < 9; j++)
            {
                if(board.getCoordinate(i,j) == 0) {
                    k++;
                }
            }
        }
        assertTrue(k == 60);
    }
  
}