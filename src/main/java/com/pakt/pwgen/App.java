package com.pakt.pwgen;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("app-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        KeyCombination quit = new KeyCodeCombination(KeyCode.Q, KeyCombination.CONTROL_DOWN);
        scene.setOnKeyPressed(keyEvent -> {
            if (quit.match(keyEvent)) {
                Platform.exit();
                keyEvent.consume();
            }
        });
        stage.setTitle("pwgen");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
