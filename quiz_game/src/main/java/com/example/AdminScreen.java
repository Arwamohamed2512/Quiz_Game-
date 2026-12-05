package com.example;

import java.util.ArrayList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class AdminScreen extends BorderPane {

    private final TextArea questionArea = new TextArea();
    private final TextField[] optionFields = new TextField[4];
    private final RadioButton[] radioButtons = new RadioButton[4];
    private final ToggleGroup correctGroup = new ToggleGroup();
    private final Label formStatus;

    private final ListView<String> questionList = new ListView<>();
    private final Label listStatus;

    public AdminScreen() {
        // Apply shared dark background and outer padding (fits 800x600 window)
        setStyle(Styles.ROOT);
        setPadding(new Insets(20));

        // --- TOP: Screen Title ---
        Label title = Styles.label("Manage Questions", Styles.TITLE, Styles.TEXT);
        BorderPane.setAlignment(title, Pos.CENTER_LEFT);
        BorderPane.setMargin(title, new Insets(0, 0, 12, 0));
        setTop(title);

        String cardStyle = "-fx-background-color: " + Styles.SURFACE + "; -fx-background-radius: 10;";

        // --- LEFT: Add Question Form Card ---
        Label qLabel = Styles.label("Question", Styles.HEADING, Styles.TEXT);

        questionArea.setPromptText("Enter question text...");
        questionArea.setWrapText(true);
        questionArea.setFont(Styles.BODY);
        questionArea.setPrefRowCount(3);
        questionArea.setPrefHeight(70);
        // -fx-control-inner-background styles the inside of TextArea without external CSS
        questionArea.setStyle(
            "-fx-control-inner-background: " + Styles.CONTROL + ";" +
            "-fx-background-color: " + Styles.CONTROL + ";" +
            "-fx-text-fill: " + Styles.TEXT + ";" +
            "-fx-prompt-text-fill: " + Styles.MUTED + ";"
        );

        GridPane optionsGrid = new GridPane();
        optionsGrid.setHgap(10);
        optionsGrid.setVgap(8);

        String fieldStyle =
            "-fx-background-color: " + Styles.CONTROL + ";" +
            "-fx-text-fill: " + Styles.TEXT + ";" +
            "-fx-prompt-text-fill: " + Styles.MUTED + ";" +
            "-fx-background-radius: 6;" +
            "-fx-padding: 6 10 6 10;";

        for (int i = 0; i < 4; i++) {
            String letter = String.valueOf((char) ('A' + i));
            Label optLabel = Styles.label("Option " + letter, Styles.BODY, Styles.MUTED);

            TextField tf = new TextField();
            tf.setPromptText("Enter option " + letter);
            tf.setFont(Styles.BODY);
            tf.setPrefWidth(265);
            tf.setStyle(fieldStyle);

            optionFields[i] = tf;
            optionsGrid.add(optLabel, 0, i);
            optionsGrid.add(tf, 1, i);
        }

        // Row of four RadioButtons (A, B, C, D) in one ToggleGroup
        Label correctLabel = Styles.label("Correct:", Styles.BODY, Styles.TEXT);
        HBox radioRow = new HBox(14, correctLabel);
        radioRow.setAlignment(Pos.CENTER_LEFT);

        for (int i = 0; i < 4; i++) {
            String letter = String.valueOf((char) ('A' + i));
            RadioButton rb = new RadioButton(letter);
            rb.setToggleGroup(correctGroup);
            rb.setFont(Styles.BODY);
            rb.setTextFill(Color.web(Styles.TEXT));

            radioButtons[i] = rb;
            radioRow.getChildren().add(rb);
        }

        formStatus = Styles.label(" ", Styles.BODY, Styles.MUTED);

        Button addBtn = Styles.primaryButton("Add Question");
        addBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setOnAction(e -> handleAdd());

        VBox leftCard = new VBox(10, qLabel, questionArea, optionsGrid, radioRow, formStatus, addBtn);
        leftCard.setPrefWidth(380);
        leftCard.setPadding(new Insets(15));
        leftCard.setStyle(cardStyle);
        BorderPane.setMargin(leftCard, new Insets(0, 15, 0, 0));
        setLeft(leftCard);

        // --- RIGHT: Saved Questions List Card ---
        Label listHeading = Styles.label("Question Bank", Styles.HEADING, Styles.TEXT);

        // -fx-control-inner-background styles the rows inside ListView without external CSS
        questionList.setStyle(
            "-fx-control-inner-background: " + Styles.CONTROL + ";" +
            "-fx-control-inner-background-alt: " + Styles.SURFACE + ";" +
            "-fx-background-color: " + Styles.CONTROL + ";" +
            "-fx-accent: " + Styles.ACCENT + ";"
        );
        questionList.setPrefHeight(315);

        listStatus = Styles.label(" ", Styles.BODY, Styles.MUTED);

        Button deleteBtn = Styles.button("Delete Selected");
        Styles.paint(deleteBtn, Styles.WRONG, Styles.TEXT);
        deleteBtn.setMaxWidth(Double.MAX_VALUE);
        deleteBtn.setOnAction(e -> handleDelete());

        VBox rightCard = new VBox(10, listHeading, questionList, listStatus, deleteBtn);
        rightCard.setPrefWidth(365);
        rightCard.setPadding(new Insets(15));
        rightCard.setStyle(cardStyle);
        setRight(rightCard);

        // --- BOTTOM: Navigation Back to Main Menu ---
        Button backBtn = Styles.button("Back to Menu");
        backBtn.setOnAction(e -> Main.showMenu());

        HBox bottomBar = new HBox(backBtn);
        bottomBar.setAlignment(Pos.CENTER_LEFT);
        BorderPane.setMargin(bottomBar, new Insets(12, 0, 0, 0));
        setBottom(bottomBar);

        // Load existing questions when the screen opens
        refreshList();
    }

    // Reloads all questions from QuestionBank into the ListView
    private void refreshList() {
        questionList.getItems().clear();
        ArrayList<Question> all = QuestionBank.getAll();
        for (int i = 0; i < all.size(); i++) {
            questionList.getItems().add((i + 1) + ". " + all.get(i).getText());
        }
    }

    // Checks all inputs, then adds a new Question to QuestionBank
    private void handleAdd() {
        String text = questionArea.getText().trim();
        if (text.isEmpty()) {
            setStatus(formStatus, "Please enter a question.", Styles.WRONG);
            return;
        }

        String[] optionsArray = new String[4];
        int correctIndex = -1;
        for (int i = 0; i < 4; i++) {
            optionsArray[i] = optionFields[i].getText().trim();
            if (optionsArray[i].isEmpty()) {
                setStatus(formStatus, "Please fill in all 4 options.", Styles.WRONG);
                return;
            }
            if (radioButtons[i].isSelected()) {
                correctIndex = i;
            }
        }

        if (correctIndex == -1) {
            setStatus(formStatus, "Please select the correct answer.", Styles.WRONG);
            return;
        }

        QuestionBank.add(new Question(text, optionsArray, correctIndex));
        clearForm();
        refreshList();
        setStatus(formStatus, "Question added", Styles.CORRECT);
    }

    // Removes the selected question from QuestionBank
    private void handleDelete() {
        int selectedIndex = questionList.getSelectionModel().getSelectedIndex();
        if (selectedIndex < 0) {
            setStatus(listStatus, "Please select a question first.", Styles.WRONG);
            return;
        }

        QuestionBank.remove(selectedIndex);
        refreshList();
        setStatus(listStatus, "Question deleted", Styles.CORRECT);
    }

    // Clears the question text, option fields, and radio selection
    private void clearForm() {
        questionArea.clear();
        for (int i = 0; i < 4; i++) {
            optionFields[i].clear();
        }
        correctGroup.selectToggle(null);
    }

    // Updates a status label's text and color
    private void setStatus(Label label, String message, String hexColor) {
        label.setText(message);
        label.setTextFill(Color.web(hexColor));
    }
}
