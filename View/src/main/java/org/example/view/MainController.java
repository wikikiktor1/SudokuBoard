package org.example.view;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.model.*;

public class MainController {
    @FXML private Button easyButton;
    @FXML private Button mediumButton;
    @FXML private Button hardButton;
    @FXML private Button startGameButton;
    @FXML private Label infoLabel;

    private Difficulty selectedDifficulty;

    @FXML
    public void initialize() {
        selectedDifficulty = null; // Default: no difficulty selected
        startGameButton.setDisable(true);
    }

    @FXML
    private void onEasySelected() {
        selectedDifficulty = Difficulty.EASY;
        infoLabel.setText("Easy mode selected!");
        startGameButton.setDisable(false);
    }

    @FXML
    private void onMediumSelected() {
        selectedDifficulty = Difficulty.MEDIUM;
        infoLabel.setText("Medium mode selected!");
        startGameButton.setDisable(false);
    }

    @FXML
    private void onHardSelected() {
        selectedDifficulty = Difficulty.HARD;
        infoLabel.setText("Hard mode selected!");
        startGameButton.setDisable(false);
    }

    @FXML
    private void onStartGame() {
        if (selectedDifficulty != null) {
            SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
            board.solveGame();
            selectedDifficulty.prepareBoard(board);

            // Open Sudoku Board window
            Stage sudokuStage = new Stage();
            SudokuBoardController.showSudokuBoard(board, sudokuStage);
        } else {
            infoLabel.setText("Please select a difficulty first!");
        }
    }
}
