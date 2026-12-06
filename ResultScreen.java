package com.mycompany.quizgame;

import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.Alert;

import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;

public class ResultScreen {

    private Parent view;

    // Constructor
    public ResultScreen() {

        createScreen();

    }

    // Return the screen
    public Parent getView() {

        return view;

    }

    // Create Result Screen
    private void createScreen() {

        // 1. Title

        Label title = new Label("QUIZ COMPLETED!");

        title.setStyle(
            "-fx-font-size: 32px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #6D28D9;"
        );


        // 2. Congratulations Message

        Label message = new Label(
            "Congratulations! You finished the quiz."
        );

        message.setStyle(
            "-fx-font-size: 16px;" +
            "-fx-text-fill: #6B7280;"
        );


        // 3. Player Name

        Label playerName = new Label("Player: Ahmed");

        playerName.setStyle(
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #374151;"
        );


        // 4. Final Score

        Label score = new Label("80 / 100");

        score.setStyle(
            "-fx-font-size: 45px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #8B5CF6;"
        );


        // 5. Percentage

        Label percentage = new Label("80%");

        percentage.setStyle(
            "-fx-font-size: 22px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #7C3AED;"
        );


        // 6. Performance Feedback

        Label feedback = new Label("Excellent Work!");

        feedback.setStyle(
            "-fx-font-size: 19px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #22C55E;"
        );


        // 7. Buttons

        Button playAgainButton = new Button("Play Again");

        Button leaderboardButton = new Button("Leaderboard");

        Button mainMenuButton = new Button("Main Menu");


        // Buttons Style

        String buttonStyle =
            "-fx-background-color: #8B5CF6;" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 12;" +
            "-fx-padding: 12 25;" +
            "-fx-cursor: hand;";


        playAgainButton.setStyle(buttonStyle);

        leaderboardButton.setStyle(buttonStyle);

        mainMenuButton.setStyle(buttonStyle);


        // 8. Button Events (Temporary)

        playAgainButton.setOnAction(e ->
            showMessage("Starting a new quiz!")
        );

        leaderboardButton.setOnAction(e ->
            showMessage("Opening Leaderboard!")
        );

        mainMenuButton.setOnAction(e ->
            showMessage("Returning to Main Menu!")
        );


        // 9. HBox for Buttons

        HBox buttons = new HBox(15);

        buttons.getChildren().addAll(
            playAgainButton,
            leaderboardButton,
            mainMenuButton
        );

        buttons.setAlignment(Pos.CENTER);


        // 10. VBox for Screen Content

        VBox content = new VBox(20);

        content.getChildren().addAll(
            title,
            message,
            playerName,
            score,
            percentage,
            feedback,
            buttons
        );

        content.setAlignment(Pos.CENTER);

        content.setPadding(new Insets(35));


        // 11. White Card Design

        content.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 20;" +
            "-fx-effect: dropshadow(gaussian, rgba(109,40,217,0.18), 20, 0, 0, 5);"
        );

        content.setMaxWidth(650);


        // 12. Main Screen Layout

        StackPane root = new StackPane();

        root.getChildren().add(content);

        root.setPadding(new Insets(30));

        root.setStyle(
            "-fx-background-color: #F5F0FF;"
        );


        // Save Screen

        view = root;

    }


    // Show Information Message

    private void showMessage(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle("Quiz Game");

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();

    }

}