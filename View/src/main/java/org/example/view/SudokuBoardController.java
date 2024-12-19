package org.example.view;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.example.model.Dao;
import org.example.model.FileSudokuBoardDao;
import org.example.model.SudokuBoard;
import org.example.model.SudokuField;

import java.awt.*;
import java.io.*;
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

    private TextField[][] fields = new TextField[9][9];
    private SudokuBoard sudokuBoard;
    private static SudokuBoard sudokuBoardCopy;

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
                if(value == 0){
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
                System.out.println("Zapisano planszę do pliku: " + fullPath);
            } catch (IOException e) {
                System.err.println("Błąd podczas zapisu: " + e.getMessage());
            }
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
                    System.out.println("Załadowano planszę z pliku: " + fullPath);
                } else {
                    System.err.println("Błąd: załadowany obiekt SudokuBoard jest pusty.");
                }
            } catch (IOException e) {
                System.err.println("Błąd podczas odczytu: " + e.getMessage());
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

                if( value == 0){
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

    public void checkBoard(){
        if(sudokuBoard.checkBoard()) {
            System.out.println("Jestes mistrzem Sudoku!!!");
        } else {
            System.out.println("Źle, spróbuj jeszcze raz");
        }
    }
}
