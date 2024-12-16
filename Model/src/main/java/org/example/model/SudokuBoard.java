package org.example.model;

import org.apache.commons.lang3.builder.EqualsBuilder;
import org.apache.commons.lang3.builder.HashCodeBuilder;
import org.apache.commons.lang3.builder.ToStringBuilder;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class SudokuBoard implements Serializable, Cloneable {
    public SudokuField[][] board = new SudokuField[9][9];
    private SudokuSolver solver;
    private List<SudokuRow> rows = Arrays.asList(new SudokuRow[9]);
    private List<SudokuColumn> columns = Arrays.asList(new SudokuColumn[9]);
    private List<SudokuBox> boxes = Arrays.asList(new SudokuBox[9]);

    public SudokuBoard(SudokuSolver solver) {
        Objects.requireNonNull(solver);
        this.solver = solver;
        initializeBoard();
        initializeRows();
        initializeColumns();
        initializeBoxes();
    }

    private void initializeBoard() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                this.board[i][j] = new SudokuField();
            }
        }
    }

    private void initializeRows() {
        for (int i = 0; i < 9; i++) {
            SudokuField[] rowFields = new SudokuField[9];
            for (int j = 0; j < 9; j++) {
                rowFields[j] = board[i][j];
                board[i][j].addPropertyChangeListener(new SudokuRow(rowFields)); // Dodajemy listener do każdego pola
            }
            SudokuRow row = new SudokuRow(rowFields);
            rows.set(i, row);
        }
    }

    private void initializeColumns() {
        for (int i = 0; i < 9; i++) {
            SudokuField[] columnFields = new SudokuField[9];
            for (int j = 0; j < 9; j++) {
                columnFields[j] = board[j][i];
                board[j][i].addPropertyChangeListener(new SudokuColumn(columnFields));
            }
            SudokuColumn column = new SudokuColumn(columnFields);
            columns.set(i, column);
        }
    }

    private void initializeBoxes() {
        int pom = 0;
        for (int boxRow = 0; boxRow < 3; boxRow++) {
            for (int boxCol = 0; boxCol < 3; boxCol++) {
                SudokuField[] boxFields = new SudokuField[9];
                int index = 0;

                // Pobieranie pól dla boxa 3x3
                for (int i = boxRow * 3; i < boxRow * 3 + 3; i++) {
                    for (int j = boxCol * 3; j < boxCol * 3 + 3; j++) {
                        boxFields[index++] = board[i][j];
                    }
                }

                SudokuBox box = new SudokuBox(boxFields);
                boxes.set(pom++, box);

                // Dodajemy listener do pól boxFields
                for (SudokuField field : boxFields) {
                    field.addPropertyChangeListener(box);
                }
            }
        }
    }

    public boolean solveGame() {
        return solver.solve(this);
    }

    public boolean checkBoard() {
        for (int i = 0; i < 9; i++) {
            if (!getRow(i).verify()) {
                return false;
            }
            if (!getColumn(i).verify()) {
                return false;
            }
            if (!getBox(i - i % 3, i - i % 3).verify()) {
                return false;
            }
        }
        return true;
    }

    public SudokuField getField(int x, int y) {
        return board[x][y];
    }

    public int getCoordinate(int x, int y) {
        return board[x][y].getFieldValue();
    }

    public void setCoordinate(int x, int y, int value) {
        board[x][y].setFieldValue(value);
    }

    public SudokuField[][] getBoard() {
        return board;
    }

    public SudokuRow getRow(int y) {
        SudokuField[] row = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            row[i] = board[y][i];
        }
        return new SudokuRow(row);
    }

    public SudokuColumn getColumn(int x) {
        SudokuField[] column = new SudokuField[9];
        for (int i = 0; i < 9; i++) {
            column[i] = board[i][x];
        }
        return new SudokuColumn(column);
    }

    public SudokuBox getBox(int x, int y) {
        SudokuField[] box = new SudokuField[9];
        int localBoxRow = x - x % 3;
        int localBoxColumn = y - y % 3;
        for (int i = localBoxRow; i < localBoxRow + 3; i++) {
            for (int j = localBoxColumn; j < localBoxColumn + 3; j++) {
                box[(i - localBoxRow) * 3 + j - localBoxColumn] = board[i][j];
            }
        }
        return new SudokuBox(box);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }

        if (!(o instanceof SudokuBoard that)) {
            return false;
        }

        return new EqualsBuilder()
                .append(getBoard(), that.getBoard())
                .append(rows, that.rows)
                .append(columns, that.columns)
                .append(boxes, that.boxes)
                .isEquals();
    }

    @Override
    public int hashCode() {
        return new HashCodeBuilder(17, 37).append(getBoard()).append(rows).append(columns).append(boxes).toHashCode();
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this)
                .append("board", board)
                .append("rows", rows)
                .append("columns", columns)
                .append("boxes", boxes)
                .toString();
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        SudokuBoard newBoard = (SudokuBoard) super.clone();
        newBoard.board = new SudokuField[9][9];
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                newBoard.board[i][j] = (SudokuField) board[i][j].clone();
            }
        }

        newBoard.rows = Arrays.asList(new SudokuRow[9]);
        newBoard.columns = Arrays.asList(new SudokuColumn[9]);
        newBoard.boxes = Arrays.asList(new SudokuBox[9]);

        for (int i = 0; i < 9; i++) {
            newBoard.rows.set(i, (SudokuRow) rows.get(i).clone());
            newBoard.columns.set(i, (SudokuColumn) columns.get(i).clone());
            newBoard.boxes.set(i, (SudokuBox) boxes.get(i).clone());
        }

        return newBoard;
    }
}
