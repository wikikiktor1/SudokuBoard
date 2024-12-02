package org.example.view;

import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import org.example.model.Difficulty;
import org.example.model.SudokuBoard;
import org.example.model.BacktrackingSudokuSolver;

import java.io.IOException;

public class MainViewController {

    @FXML
    private ComboBox<Difficulty> difficultyComboBox;

    @FXML
    public void initialize() {
        difficultyComboBox.getItems().setAll(Difficulty.values());
        difficultyComboBox.setValue(Difficulty.EASY);
    }

    @FXML
    private void startGame() {
        Difficulty selectedDifficulty = difficultyComboBox.getValue();

        SudokuBoard sudokuBoard = new SudokuBoard(new BacktrackingSudokuSolver());
        sudokuBoard.solveGame();
        selectedDifficulty.prepareBoard(sudokuBoard);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/SudokuBoardView.fxml"));
            Stage stage = new Stage();
            stage.setTitle("Sudoku - Gra");
            stage.setScene(new Scene(loader.load()));

            SudokuBoardController controller = loader.getController();
            controller.setSudokuBoard(sudokuBoard);

            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}