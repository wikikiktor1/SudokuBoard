package org.example.model;

public enum Difficulty {
    EASY(20),
    MEDIUM(40),
    HARD(60);

    private int fieldsToRemove;

    Difficulty(int fieldsToRemove) {
        this.fieldsToRemove = fieldsToRemove;
    }

    public void prepareBoard(SudokuBoard board) {
        java.util.Random random = new java.util.Random();
        for (int i = 0; i < fieldsToRemove; i++) {
            int x;
            int y;
            do {
                x = random.nextInt(9);
                y = random.nextInt(9);
            } while (board.getCoordinate(x, y) == 0);
            board.setCoordinate(x, y, 0);
        }
    }
}