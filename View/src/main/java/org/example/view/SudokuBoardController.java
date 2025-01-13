package org.example.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.model.*;

import java.io.*;
import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

public class SudokuBoardController {

    @FXML
    private AnchorPane sudokuPane;
    @FXML
    private GridPane sudokuGrid;
    @FXML
    private Button saveButton;
    @FXML
    private Button loadButton;
    @FXML
    private Button checkButton;
    @FXML
    private ComboBox<String> boardComboBox;
    @FXML
    private TextField boardNameField;


    private TextField[][] fields = new TextField[9][9];
    private SudokuBoard sudokuBoard;
    private static SudokuBoard sudokuBoardCopy;
    private static final Logger logger = LogManager.getLogger(SudokuBoardController.class);
    Locale locale = new Locale("pl");
    private ResourceBundle exceptions = ResourceBundle.getBundle("org.example.exceptionInfo", locale);

    public static void showSudokuBoard(SudokuBoard board, Stage stage, ResourceBundle bundle) {
        try {

            FXMLLoader loader = new FXMLLoader(SudokuBoardController.class.getResource("/org/example/SudokuBoard.fxml"));
            Parent root = loader.load();

            sudokuBoardCopy = (SudokuBoard) board.clone();

            SudokuBoardController controller = loader.getController();
            controller.initializeBoard(board, bundle);

            stage.setScene(new Scene(root));
            stage.setTitle("Sudoku Game");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize() {
        sudokuPane.getChildren().clear();
        GridPane sudokuGrid = new GridPane();
        sudokuGrid.setHgap(5);
        sudokuGrid.setVgap(5);
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                TextField field = new TextField();
                field.setMaxWidth(50);
                field.setMaxHeight(50);
                field.setPrefWidth(50);
                field.setPrefHeight(50);
                field.textProperty().addListener((obs, oldVal, newVal) -> {
                    if (!newVal.matches("[1-9]?")) {
                        field.setText(oldVal);
                    }
                });
                sudokuGrid.add(field, j, i);
                fields[i][j] = field;
            }
        }
        AnchorPane.setTopAnchor(sudokuGrid, 10.0);
        AnchorPane.setLeftAnchor(sudokuGrid, 10.0);
        AnchorPane.setRightAnchor(sudokuGrid, 10.0);
        AnchorPane.setBottomAnchor(sudokuGrid, 10.0);
        sudokuPane.getChildren().add(sudokuGrid);

        loadBoardNames();
    }

    public void initializeBoard(SudokuBoard board, ResourceBundle bundle) {
        saveButton.setText(bundle.getString("save"));
        loadButton.setText(bundle.getString("load"));
        checkButton.setText(bundle.getString("check"));

        this.sudokuBoard = board;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int value = board.getCoordinate(i, j);
                SudokuField field = board.getField(i, j);
                TextField textField = fields[i][j];
                field.bindToTextField(textField);
                if (value == 0) {
                    fields[i][j].setText("");
                } else {
                    fields[i][j].setText(String.valueOf(value));
                    fields[i][j].setStyle("-fx-background-color: lightgray");
                }
                fields[i][j].setEditable(value == 0);
                fields[i][j].setAlignment(Pos.CENTER);
            }
        }
    }

    @FXML
    public void loadBoardNames() {
        try {
            try (Dao<SudokuBoard> dao = new JdbcSudokuBoardDao("sudokuDatabase")) {
                List<String> boardNames = dao.names();
                boardComboBox.getItems().addAll(boardNames);
            }
        } catch (SQLException e) {
            try {
                throw new DataBaseExceptions("dbNames");
            } catch (DataBaseExceptions ex) {
                throw new RuntimeException(ex);
            }
        } catch (Exception e) {
            String message = e.getMessage();
            logger.error(message, e);
        }
    }

    public void handleSavetoFile() throws Exception {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Zapisz Sudoku");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Pliki Sudoku (*.sudoku)", "*.sudoku"));

        File file = fileChooser.showSaveDialog(null);
        if (file != null) {
            String fullPath = file.getAbsolutePath();
            String fullPath2 = file.getAbsolutePath() + "copy";
            try (Dao<SudokuBoard> dao = new FileSudokuBoardDao(fullPath)) {
                dao.write(fullPath, sudokuBoard);
                dao.write(fullPath2, sudokuBoardCopy);
                String message = exceptions.getString("save") + " " + fullPath;
                logger.info(message);
            } catch (IOException e) {
                throw new DataAccessExceptions("daWrite", e);
            }

        } else {
            logger.warn("Nie udało się zapisać planszy.");
        }
    }

    @FXML
    public void handleSaveToDatabase() {
        String boardName = boardNameField.getText();
        String boardNameCopy = boardNameField.getText() + "copy";

        if (boardName != null && !boardName.trim().isEmpty()) {
            try {
                try (Dao<SudokuBoard> dao = new JdbcSudokuBoardDao("sudokuDatabase")) {
                    dao.write(boardName, sudokuBoard);
                    dao.write(boardNameCopy, sudokuBoardCopy);

                    loadBoardNames();

                    String message = exceptions.getString("dbSave");
                    logger.info(message);
                }
            } catch (SQLException e) {
                try {
                    throw new DataBaseExceptions("dbError");
                } catch (DataBaseExceptions ex) {
                    throw new RuntimeException(ex);
                }
            } catch (Exception e) {
                String message = e.getMessage();
                logger.error(message, e);
            }
        } else {
            logger.warn("Nie podano nazwy planszy.");
        }
    }


    @FXML
    public void handleLoadFromDatabase() {
        String selectedBoardName = boardComboBox.getSelectionModel().getSelectedItem();
        if (selectedBoardName != null) {
            try {
                try (Dao<SudokuBoard> dao = new JdbcSudokuBoardDao("sudokuDatabase")) {
                    SudokuBoard loadedBoard = dao.read(selectedBoardName);
                    SudokuBoard loadedBoardCopy = dao.read(selectedBoardName + "copy");
                    if (loadedBoard != null) {
                        updateBoard(loadedBoardCopy, loadedBoard);
                        String message = exceptions.getString("dbLoad");
                        logger.info(message);
                    } else {
                        String message = exceptions.getString("wfError");
                        logger.warn(message);
                    }
                }
            } catch (Exception e) {
                String message = e.getMessage();
                logger.error(message, e);
            }
        } else {
            logger.warn("Nie wybrano planszy");
        }
    }

    public void handleLoadFromFile() throws Exception {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Otwórz Sudoku");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Pliki Sudoku (*.sudoku)", "*.sudoku"));

        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            String fullPath = file.getAbsolutePath();
            String fullPath2 = file.getAbsolutePath() + "copy";
            try (Dao<SudokuBoard> dao = new FileSudokuBoardDao(fullPath)) {
                SudokuBoard loadedBoard = dao.read(fullPath);
                SudokuBoard loadedBoardCopy = dao.read(fullPath2);
                if (loadedBoard != null) {
                    updateBoard(loadedBoardCopy, loadedBoard);
                    String message = exceptions.getString("load") + " " + fullPath;
                    logger.info(message);
                } else {
                    String message = exceptions.getString("wfError");
                    logger.warn(message);
                }
            } catch (IOException e) {
                throw new DataAccessExceptions("daOpen", e);
            }
        }
    }

    private void updateBoard(SudokuBoard loadedBoardCopy, SudokuBoard loadedBoard) {
        this.sudokuBoardCopy = loadedBoardCopy;
        this.sudokuBoard = loadedBoard;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                TextField textField = fields[i][j];
                textField.setStyle("-fx-background-color: white");
                textField.setStyle("-fx-border-color: lightgray");
                fields[i][j].setAlignment(Pos.CENTER);
            }
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int value = loadedBoardCopy.getCoordinate(i, j);
                SudokuField field = sudokuBoardCopy.getField(i, j);
                TextField textField = fields[i][j];
                field.bindToTextField(textField);

                if (value == 0) {
                    textField.setText("");
                } else {
                    textField.setText(String.valueOf(value));
                    textField.setStyle("-fx-background-color: lightgray");
                }
                textField.setEditable(field.getFieldValue() == 0);
            }
        }
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                SudokuField field = sudokuBoard.getField(i, j);
                TextField textField = fields[i][j];
                field.bindToTextField(textField);
                textField.setText(field.getFieldValue() == 0 ? "" : String.valueOf(field.getFieldValue()));
            }
        }
    }

    public void checkBoard() {
        if (sudokuBoard.checkBoard()) {
            String message = exceptions.getString("win");
            logger.info(message);
        } else {
            String message = exceptions.getString("notYetWin");
            logger.warn(message);
        }
    }


}
