package com.mycompany.mine;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {
    private static Stage mainStage;
    @Override
    public void start(Stage stage) {
     mainStage = stage;
        showMenu();
        stage.setTitle("Quiz Game");
        stage.show();
    }

    public static void showMenu() {

        Label title = new Label("QUIZ GAME");

        title.setStyle(styles.HEADING);

        Button startButton = new Button("Start Quiz");

        startButton.setOnAction(e -> {
            mainStage.setScene(
                new Scene(new quizScreen(), 700, 550)
            );
        });
        VBox menu = new VBox(20, title, startButton);

        menu.setAlignment(Pos.CENTER);
        menu.setStyle(
            "-fx-background-color: " + styles.BACKGROUND + ";"
        );

        mainStage.setScene(new Scene(menu, 700, 550));
    }
    public static void main(String[] args) {
        launch();
    }

}