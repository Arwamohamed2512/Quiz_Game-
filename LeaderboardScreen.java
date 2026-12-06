package com.mycompany.quizgame;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class LeaderboardScreen {

    private Parent view;

    public LeaderboardScreen() {
        createScreen();
    }

    public Parent getView() {
        return view;
    }

    private void createScreen() {

        // 1. Main Title
        Label title = new Label("LEADERBOARD");

        title.setStyle(
                "-fx-font-size: 24px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #6D28D9;"
        );

        Label subtitle = new Label("See who's leading the game!");

        subtitle.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-text-fill: #8B5CF6;"
        );

        // 2. First Place Card
        VBox firstPlaceCard = createFirstPlaceCard(
                "Ahmed",
                "100",
                "1"
        );

        // 3. Other Players
        VBox playersList = new VBox(8);

        playersList.getChildren().addAll(
                createPlayerRow("2", "Sara", "95"),
                createPlayerRow("3", "Omar", "90"),
                createPlayerRow("4", "Mona", "85"),
                createPlayerRow("5", "Ali", "80")
        );

        // 4. Back Button
        Button backButton = new Button("Back");

        backButton.setStyle(
                "-fx-background-color: #E9D5FF;" +
                "-fx-text-fill: #6D28D9;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 12;" +
                "-fx-padding: 8 25;"
        );

        // 5. Main Menu Button
        Button menuButton = new Button("Main Menu");

        menuButton.setStyle(
                "-fx-background-color: #8B5CF6;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 12;" +
                "-fx-padding: 8 25;"
        );

        HBox buttonsBox = new HBox(12, backButton, menuButton);
        buttonsBox.setAlignment(Pos.CENTER);

        // 6. Main Content
        VBox content = new VBox(
                8,
                title,
                subtitle,
                firstPlaceCard,
                playersList,
                buttonsBox
        );

        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(15));
        content.setMaxWidth(650);

        // 7. White Card
        VBox mainCard = new VBox(content);

        mainCard.setAlignment(Pos.CENTER);
        mainCard.setMaxWidth(680);

        mainCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 25;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.12), 15, 0, 0, 4);"
        );

        // 8. Background
        StackPane root = new StackPane(mainCard);

        root.setPadding(new Insets(15));

        root.setStyle(
                "-fx-background-color: #F5F0FF;"
        );

        view = root;
    }

    // =====================================
    // First Place Card
    // =====================================

    private VBox createFirstPlaceCard(
            String name,
            String score,
            String rank
    ) {

        Label crown = new Label("👑");

        crown.setStyle(
                "-fx-font-size: 28px;"
        );

        Label rankLabel = new Label("#" + rank + " CHAMPION");

        rankLabel.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #92400E;"
        );

        Label playerName = new Label(name);

        playerName.setStyle(
                "-fx-font-size: 21px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #6D28D9;"
        );

        Label playerScore = new Label(score + " POINTS");

        playerScore.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #92400E;"
        );

        VBox card = new VBox(
                4,
                crown,
                rankLabel,
                playerName,
                playerScore
        );

        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(12));
        card.setMaxWidth(Double.MAX_VALUE);

        card.setStyle(
                "-fx-background-color: #FEF3C7;" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: #FBBF24;" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 18;"
        );

        return card;
    }

    // =====================================
    // Other Players Rows
    // =====================================

    private HBox createPlayerRow(
            String rank,
            String name,
            String score
    ) {

        // Player Rank
        Label rankLabel = new Label("#" + rank);

        rankLabel.setMinWidth(38);
        rankLabel.setAlignment(Pos.CENTER);

        rankLabel.setStyle(
                "-fx-background-color: #EDE9FE;" +
                "-fx-text-fill: #6D28D9;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 9;" +
                "-fx-padding: 7;"
        );

        // Player Name
        Label nameLabel = new Label(name);

        nameLabel.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #374151;"
        );

        // Space between name and score
        Region spacer = new Region();

        HBox.setHgrow(spacer, Priority.ALWAYS);

        // Player Score
        Label scoreLabel = new Label(score + " pts");

        scoreLabel.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #8B5CF6;"
        );

        // Player Row
        HBox row = new HBox(
                12,
                rankLabel,
                nameLabel,
                spacer,
                scoreLabel
        );

        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(7, 12, 7, 12));
        row.setMaxWidth(Double.MAX_VALUE);

        row.setStyle(
                "-fx-background-color: #FAF8FF;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #E9D5FF;" +
                "-fx-border-radius: 12;"
        );

        return row;
    }

    
}