package org.example.view;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import org.example.model.SudokuBoard;
import org.example.model.SudokuField;

import java.io.*;
import java.util.Locale;
import java.util.ResourceBundle;

public class SudokuBoardController {

    @FXML private AnchorPane sudokuPane;
    @FXML private GridPane sudokuGrid;
    @FXML private Button saveButton;
    @FXML private Button loadButton;

    private TextField[][] fields = new TextField[9][9];
    private SudokuBoard sudokuBoard;
    private MainController mainController;
    private ResourceBundle bundle;

    public static void showSudokuBoard(SudokuBoard board, Stage stage, ResourceBundle bundle) {
        try {
            FXMLLoader loader = new FXMLLoader(SudokuBoardController.class.getResource("/org/example/SudokuBoard.fxml"));
            Parent root = loader.load();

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
        // Usuń poprzednie dzieci z AnchorPane (jeśli istnieją)
        sudokuPane.getChildren().clear();


        // Tworzenie dynamicznej siatki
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
                    if(!newVal.matches("[1-9]?")) {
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
        this.bundle = bundle;
        saveButton.setText(bundle.getString("save"));
        loadButton.setText(bundle.getString("load"));

        this.sudokuBoard = board;
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                int value = board.getCoordinate(i,j);
                SudokuField field = board.getField(i, j);
                TextField textField = fields[i][j];
                field.bindToTextField(textField);
                fields[i][j].setText(value == 0 ? "" : String.valueOf(value));
                fields[i][j].setEditable(value == 0); // Only editable for empty cells
            }
        }
    }
    public void handleSavetoFile () {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Zapisz Sudoku");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Pliki Sudoku (*.sudoku)", "*.sudoku"));

        File file = fileChooser.showSaveDialog(null);
        if (file != null) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
                oos.writeObject(sudokuBoard);
                System.out.println("Zapisano planszę do pliku: " + file.getAbsolutePath());
            } catch (IOException e) {
                System.err.println("Błąd podczas zapisu: " + e.getMessage());
            }
        }
    }
    public void handleLoadFromFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Otwórz Sudoku");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Pliki Sudoku (*.sudoku)", "*.sudoku"));

        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                SudokuBoard loadedBoard = (SudokuBoard) ois.readObject();
                updateBoard(loadedBoard);
                System.out.println("Załadowano planszę z pliku: " + file.getAbsolutePath());
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Błąd podczas odczytu: " + e.getMessage());
            }
        }
    }

    // Aktualizuje planszę na interfejsie użytkownika po załadowaniu z pliku
    private void updateBoard(SudokuBoard loadedBoard) {
        this.sudokuBoard = loadedBoard; // Podmieniamy planszę
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                SudokuField field = sudokuBoard.getField(i, j);
                TextField textField = fields[i][j];

                // Aktualizujemy TextField na podstawie nowo załadowanej planszy
                textField.setText(field.getFieldValue() == 0 ? "" : String.valueOf(field.getFieldValue()));
                textField.setEditable(field.getFieldValue() == 0);
            }
        }
    }


}
