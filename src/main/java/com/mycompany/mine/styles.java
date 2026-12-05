package com.mycompany.mine;
import javafx.scene.Node;
import javafx.scene.control.Button;

public class styles {

    // Colors
    public static final String BACKGROUND = "#171C28";
    public static final String SURFACE = "#252D3D";
    public static final String ACCENT = "#8B7CFF";
    public static final String MUTED = "#A0A8B8";
    public static final String CORRECT = "#28A879";
    public static final String WRONG = "#E45B66";
    public static final String CONTROL = "#465064";

    // Heading style
    public static final String HEADING =
        "-fx-font-size: 22px;" +
        "-fx-font-weight: bold;" +
        "-fx-text-fill: white;";

    // General button style
    public static final String BUTTON =
        "-fx-background-color: " + SURFACE + ";" +
        "-fx-text-fill: white;" +
        "-fx-font-size: 15px;" +
        "-fx-background-radius: 10px;" +
        "-fx-padding: 15px;";

    // Paint an answer button
    public static void paint(Button button, String color) {

        button.setStyle(
            "-fx-background-color: " + color + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 10px;"
        );
    }
}


