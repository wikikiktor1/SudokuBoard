package org.example.view;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import org.example.model.SudokuBoard;

public class SudokuBoardController {

    @FXML
    private GridPane gridPane;

    private SudokuBoard sudokuBoard;

    public void setSudokuBoard(SudokuBoard sudokuBoard) {
        this.sudokuBoard = sudokuBoard;
        drawBoard();
    }

    private void drawBoard() {


        for (int row = 0; row < 9; row++) {
            for (int col = 0; col < 9; col++) {
                int value = sudokuBoard.getCoordinate(row, col);

                TextField textField = new TextField(value == 0 ? "" : String.valueOf(value));
                textField.setPrefWidth(50);
                textField.setPrefHeight(50);
                textField.setStyle("-fx-font-size: 18; -fx-alignment: center;");

                if (value != 0) {
                    textField.setEditable(false);
                    textField.setStyle(textField.getStyle() + "-fx-background-color: lightgray;");
                }


            }
        }
    }
}