package org.example.view;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.model.*;

import java.util.Locale;
import java.util.ResourceBundle;

public class MainController {
    @FXML
    private Button easyButton;
    @FXML
    private Button mediumButton;
    @FXML
    private Button hardButton;
    @FXML
    private Button startGameButton;
    @FXML
    private Label infoLabel;
    @FXML
    private Button languageButton;
    @FXML
    private Label authorsLabel;

    private ResourceBundle bundle;
    private ResourceBundle bundleEx;
    private Locale locale;

    private Difficulty selectedDifficulty;

    @FXML
    public void initialize() {
        selectedDifficulty = null; // Default: no difficulty selected
        startGameButton.setDisable(true);

        locale = new Locale("en");
        loadBundles(locale);

        updateTexts();

        selectedDifficulty = null; // Default: no difficulty selected
        startGameButton.setDisable(true);
        showAuthors();
    }

    private void showAuthors() {
        ResourceBundle authorsBundle = ResourceBundle.getBundle("org.example.view.Authors", locale);
        String[] authors = (String[]) authorsBundle.getObject(locale.getLanguage().equals("pl") ? "authors_pl" : "authors");
        authorsLabel.setText(String.join(", ", authors));
    }

    private void updateTexts() {
        easyButton.setText(bundle.getString("easy"));
        mediumButton.setText(bundle.getString("medium"));
        hardButton.setText(bundle.getString("hard"));
        startGameButton.setText(bundle.getString("startGame"));
        infoLabel.setText(bundle.getString("selectDifficulty"));
        languageButton.setText(bundle.getString("language"));
    }

    @FXML
    private void onEasySelected() {
        selectedDifficulty = Difficulty.EASY;
        infoLabel.setText(bundle.getString("easySelected"));
        startGameButton.setDisable(false);
    }

    @FXML
    private void onMediumSelected() {
        selectedDifficulty = Difficulty.MEDIUM;
        infoLabel.setText(bundle.getString("mediumSelected"));
        startGameButton.setDisable(false);
    }

    @FXML
    private void onHardSelected() {
        selectedDifficulty = Difficulty.HARD;
        infoLabel.setText(bundle.getString("hardSelected"));
        startGameButton.setDisable(false);
    }

    @FXML
    private void onStartGame() {
        if (selectedDifficulty != null) {
            SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
            board.solveGame();
            selectedDifficulty.prepareBoard(board);

            Stage sudokuStage = new Stage();
            SudokuBoardController.showSudokuBoard(board, sudokuStage, bundle);
        } else {
            infoLabel.setText("Please select a difficulty first!");
        }
    }

    public void onLanguageChange() {
        if (locale.getLanguage().equals("en")) {
            locale = new Locale("pl");
        } else {
            locale = new Locale("en");
        }
        loadBundles(locale);

        updateTexts();
        showAuthors();
    }

    public Locale getLocale() {
        return locale;
    }

    private void loadBundles(Locale locale) {
        bundle = ResourceBundle.getBundle("org.example.Language", locale);
        bundleEx = ResourceBundle.getBundle("org.example.exceptionInfo", locale);
    }
}
