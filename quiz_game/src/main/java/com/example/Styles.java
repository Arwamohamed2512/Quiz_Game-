package com.example;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class Styles {

    // Existing shared color constants (unchanged)
    public static final String BG      = "#12121A";
    public static final String SURFACE = "#1E1E2E";
    public static final String CONTROL = "#2B2B3C";
    public static final String ACCENT  = "#4F8EF7";
    public static final String CORRECT = "#2ECC71";
    public static final String WRONG   = "#E74C3C";
    public static final String MUTED   = "#A0A3B1";

    // Added light foreground constant (tell the team before sharing)
    public static final String TEXT    = "#F5F7FA";

    // Existing shared fonts (unchanged)
    public static final Font TITLE   = Font.font("System", FontWeight.BOLD, 26);
    public static final Font HEADING = Font.font("System", FontWeight.BOLD, 17);
    public static final Font BODY    = Font.font("System", 14);

    // Existing root background style (unchanged)
    public static final String ROOT = "-fx-background-color: " + BG + ";";

    // Creates a standard dark-themed button
    public static Button button(String text) {
        Button btn = new Button(text);
        btn.setFont(BODY);
        paint(btn, CONTROL, TEXT);
        return btn;
    }

    // Creates a highlighted primary action button
    public static Button primaryButton(String text) {
        Button btn = new Button(text);
        btn.setFont(Font.font("System", FontWeight.BOLD, 14));
        paint(btn, ACCENT, TEXT);
        return btn;
    }

    // Applies background and foreground colors to any button
    public static void paint(Button button, String bg, String fg) {
        button.setStyle(
            "-fx-background-color: " + bg + ";" +
            "-fx-text-fill: " + fg + ";" +
            "-fx-background-radius: 6;" +
            "-fx-padding: 8 16 8 16;" +
            "-fx-cursor: hand;"
        );
    }

    // Creates a styled label using the given font and hex color
    public static Label label(String text, Font font, String hex) {
        Label lbl = new Label(text);
        lbl.setFont(font);
        lbl.setTextFill(Color.web(hex));
        return lbl;
    }
}
