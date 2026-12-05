package com.mycompany.mine;

import java.util.ArrayList;
import java.util.List;

public class questions {
    private String text;
    private String[] answers;
    private int correctIndex;

    public questions(String text, String[] answers,
             int correctIndex) {

        this.text = text;
        this.answers = answers;
        this.correctIndex = correctIndex;
    }
    
    public String getText(){
        return text;
    }
    
    public String[] getAnswers(){
        return answers;
    }
    
    public int getCorrectIndex(){
        return correctIndex;
    }
}

 class QuestionBank {

    public static List<questions> getAll() {

        List<questions> questions = new ArrayList<>();

        questions.add(new questions(
            "Which layout arranges nodes vertically?",
            new String[]{"HBox", "GridPane", "VBox", "BorderPane"},
            2
        ));

           questions.add(new questions(
            "Which component creates a clickable button?",
            new String[]{
                "Label",
                "Button",
                "TextField",
                "ImageView"
            },
            1
        ));

        questions.add(new questions(
            "Which language is used with JavaFX?",
            new String[]{
                "Python",
                "C++",
                "Java",
                "Dart"
            },
            2
        ));

        questions.add(new questions(
            "Which method displays a JavaFX window?",
            new String[]{
                "show()",
                "print()",
                "display()",
                "open()"
            },
            0
        ));

        return questions;
    }
}

