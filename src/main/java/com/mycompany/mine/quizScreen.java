package com.mycompany.mine;
import java.util.List;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class quizScreen extends BorderPane {

    // Questions
    private List<questions> questions;

    // Game variables
    private int index = 0;
    private int score = 0;

    // Top labels
    private Label questionNumber;
    private Label scoreLabel;

    // Question label
    private Label questionLabel;

    // Answer buttons
    private Button[] answerButtons = new Button[4];

    // Bottom elements
    private Label timerLabel;
    private Label feedbackLabel;
    private Button nextButton;

    // Timer
    private Timeline timeline;
    private double timeLeft = 15;

    // Timer bar
    private Rectangle timerFill;
    private double barWidth = 400;

    // To prevent answering twice
    private boolean answered = false;

    public quizScreen() {
        setStyle("-fx-background-color: " + styles.BACKGROUND + ";");
        setPadding(new Insets(25));

        // Stop the timeline if the user leaves this screen or closes the window
        sceneProperty().addListener(ov -> {
            if (getScene() == null) {
                stopTimer();
            } else {
                getScene().windowProperty().addListener(ov2 -> {
                    if (getScene() == null || getScene().getWindow() == null) {
                        stopTimer();
                    } else {
                        getScene().getWindow().showingProperty().addListener(ov3 -> {
                            if (getScene() == null || getScene().getWindow() == null
                                    || !getScene().getWindow().isShowing()) {
                                stopTimer();
                            }
                        });
                    }
                });
            }
        });

        questions = QuestionBank.getAll();

        if (questions == null || questions.isEmpty()) {
            showEmptyMessage();
            return;
        }

        buildTop();
        buildCenter();
        buildBottom();
        showQuestion();
    }

    private void showEmptyMessage() {
        Label emptyLabel = new Label("No questions yet");
        emptyLabel.setStyle(styles.HEADING);

        Button backButton = new Button("Back to Menu");
        backButton.setStyle(styles.BUTTON);
        backButton.setOnAction(e -> App.showMenu());

        VBox box = new VBox(20, emptyLabel, backButton);
        box.setAlignment(Pos.CENTER);
        setCenter(box);
    }

    private void buildTop() {
        questionNumber = new Label();
        questionNumber.setStyle(
            "-fx-text-fill: " + styles.MUTED + ";" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;"
        );
        questionNumber.setPrefWidth(520);

        scoreLabel = new Label("Score: 0");
        scoreLabel.setStyle(
            "-fx-text-fill: " + styles.ACCENT + ";" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;"
        );

        HBox scoreBox = new HBox(scoreLabel);
        scoreBox.setAlignment(Pos.CENTER);
        scoreBox.setPadding(new Insets(8, 16, 8, 16));
        scoreBox.setStyle(
            "-fx-background-color: " + styles.SURFACE + ";" +
            "-fx-background-radius: 8px;"
        );

        HBox topBox = new HBox(10, questionNumber, scoreBox);
        topBox.setAlignment(Pos.CENTER);
        topBox.setPadding(new Insets(0, 0, 15, 0));
        setTop(topBox);
    }

    private void buildCenter() {
        questionLabel = new Label();
        questionLabel.setStyle(styles.HEADING);
        questionLabel.setWrapText(true);

        VBox questionCard = new VBox(questionLabel);
        questionCard.setAlignment(Pos.CENTER_LEFT);
        questionCard.setPadding(new Insets(25));
        questionCard.setPrefWidth(650);
        questionCard.setMinHeight(110);
        questionCard.setStyle(
            "-fx-background-color: " + styles.SURFACE + ";" +
            "-fx-background-radius: 12px;"
        );

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setAlignment(Pos.CENTER);

        for (int i = 0; i < 4; i++) {
            final int chosenIndex = i;
            answerButtons[i] = new Button();
            answerButtons[i].setStyle(styles.BUTTON);
            answerButtons[i].setPrefWidth(317);
            answerButtons[i].setPrefHeight(60);
            answerButtons[i].setAlignment(Pos.CENTER_LEFT);
            answerButtons[i].setWrapText(true);

            answerButtons[i].setOnAction(e -> handleAnswer(chosenIndex));

            int col = i % 2;
            int row = i / 2;
            grid.add(answerButtons[i], col, row);
        }

        VBox centerBox = new VBox(20, questionCard, grid);
        centerBox.setAlignment(Pos.CENTER);
        setCenter(centerBox);
    }

    private void buildBottom() {
        Rectangle timerTrack = new Rectangle(barWidth, 12);
        timerTrack.setFill(Color.web(styles.CONTROL));
        timerTrack.setArcWidth(12);
        timerTrack.setArcHeight(12);

        timerFill = new Rectangle(barWidth, 12);
        timerFill.setFill(Color.web(styles.ACCENT));
        timerFill.setArcWidth(12);
        timerFill.setArcHeight(12);

        StackPane timerBar = new StackPane(timerTrack, timerFill);
        timerBar.setAlignment(Pos.CENTER_LEFT);

        timerLabel = new Label("0:15");
        timerLabel.setStyle(
            "-fx-text-fill: " + styles.MUTED + ";" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;"
        );

        HBox timerRow = new HBox(12, timerBar, timerLabel);
        timerRow.setAlignment(Pos.CENTER);

        feedbackLabel = new Label(" ");
        setFeedback(" ", "white");

        nextButton = new Button("Next");
        nextButton.setStyle(styles.BUTTON);
        nextButton.setPrefWidth(140);
        nextButton.setDisable(true);
        nextButton.setOnAction(e -> handleNext());

        VBox bottomBox = new VBox(12, timerRow, feedbackLabel, nextButton);
        bottomBox.setAlignment(Pos.CENTER);
        bottomBox.setPadding(new Insets(15, 0, 0, 0));
        setBottom(bottomBox);
    }

    private void showQuestion() {
        answered = false;
        questions q = questions.get(index);

        questionNumber.setText("Question " + (index + 1) + " of " + questions.size());
        scoreLabel.setText("Score: " + score);
        questionLabel.setText(q.getText());

        String[] letters = {"A", "B", "C", "D"};
        String[] answers = q.getAnswers();
        for (int i = 0; i < 4; i++) {
            answerButtons[i].setText(letters[i] + "  " + answers[i]);
            answerButtons[i].setStyle(styles.BUTTON);
            answerButtons[i].setDisable(false);
        }

        setFeedback(" ", "white");
        nextButton.setDisable(true);

        if (index == questions.size() - 1) {
            nextButton.setText("Finish");
        } else {
            nextButton.setText("Next");
        }

        startTimer();
    }

    private void startTimer() {
        stopTimer();
        timeLeft = 15;
        timerFill.setWidth(barWidth);
        updateTimerLabel();

        timeline = new Timeline(new KeyFrame(Duration.millis(100), e -> {
            timeLeft = Math.round((timeLeft - 0.1) * 10.0) / 10.0;
            if (timeLeft <= 0) {
                timeLeft = 0;
                timerFill.setWidth(0);
                updateTimerLabel();
                handleTimeout();
            } else {
                timerFill.setWidth(barWidth * (timeLeft / 15.0));
                updateTimerLabel();
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void updateTimerLabel() {
        int seconds = (int) Math.ceil(timeLeft);
        if (seconds < 10) {
            timerLabel.setText("0:0" + seconds);
        } else {
            timerLabel.setText("0:" + seconds);
        }
    }

    private void handleAnswer(int chosenIndex) {
        if (answered) {
            return;
        }
        answered = true;
        stopTimer();
        disableAnswerButtons();

        questions q = questions.get(index);
        int correctIndex = q.getCorrectIndex();

        styles.paint(answerButtons[correctIndex], styles.CORRECT);

        if (chosenIndex == correctIndex) {
            score += 10;
            scoreLabel.setText("Score: " + score);
            setFeedback("Correct!", styles.CORRECT);
        } else {
            styles.paint(answerButtons[chosenIndex], styles.WRONG);
            setFeedback("Wrong, the answer is " + q.getAnswers()[correctIndex], styles.WRONG);
        }

        nextButton.setDisable(false);
    }

    private void handleTimeout() {
        if (answered) {
            return;
        }
        answered = true;
        stopTimer();
        disableAnswerButtons();

        questions q = questions.get(index);
        int correctIndex = q.getCorrectIndex();

        styles.paint(answerButtons[correctIndex], styles.CORRECT);
        setFeedback("Time's up! The answer is " + q.getAnswers()[correctIndex], styles.WRONG);

        nextButton.setDisable(false);
    }

    private void handleNext() {
        stopTimer();
        index++;
        if (index < questions.size()) {
            showQuestion();
        } 
    }

    private void disableAnswerButtons() {
        for (int i = 0; i < 4; i++) {
            answerButtons[i].setDisable(true);
        }
    }

    private void setFeedback(String message, String color) {
        feedbackLabel.setText(message);
        feedbackLabel.setStyle(
            "-fx-text-fill: " + color + ";" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;"
        );
    }

    public void stopTimer() {
        if (timeline != null) {
            timeline.stop();
        }
    }
}

