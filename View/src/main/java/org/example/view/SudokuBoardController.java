package org.example.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import org.example.model.SudokuBoard;

public class SudokuBoardController {
    @FXML private GridPane sudokuGrid;

    private TextField[][] fields = new TextField[9][9];

    public static void showSudokuBoard(SudokuBoard board, Stage stage) {
        try {
            FXMLLoader loader = new FXMLLoader(SudokuBoardController.class.getResource("/org/example/SudokuBoard.fxml"));
            Parent root = loader.load();

            SudokuBoardController controller = loader.getController();
            controller.initializeBoard(board);

            stage.setScene(new Scene(root));
            stage.setTitle("Sudoku Game");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                TextField field = new TextField();
                field.setMaxWidth(50);
                field.setMaxHeight(50);
                fields[i][j] = field;
                sudokuGrid.add(field, j, i);
            }
        }
    }

    public void initializeBoard(SudokuBoard board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int value = board.getCoordinate(i, j);
                fields[i][j].setText(value == 0 ? "" : String.valueOf(value));
                fields[i][j].setEditable(value == 0); // Only editable for empty cells
            }
        }
    }
}
