package org.example.view;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.Locale;
import java.util.ResourceBundle;

public class SudokuApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        Locale locale = new Locale("pl"); // Zmień na "en", aby użyć angielskiego
        ResourceBundle bundle = ResourceBundle.getBundle("org.example.Language", locale);

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/example/Main.fxml"));
        loader.setResources(bundle);
        Parent root = loader.load();

        primaryStage.setScene(new Scene(root));
        primaryStage.setTitle("Sudoku Game");
        primaryStage.show();
    }
}