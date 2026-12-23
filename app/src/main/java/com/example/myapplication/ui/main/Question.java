package com.example.myapplication.ui.main;

public class Question {
    final String text;
    final String[] answers;
    final int correct; // position de la bonne réponse : 0, 1 ou 2

    Question(String text, int correct, String... answers) {
        this.text = text;
        this.correct = correct;
        this.answers = answers;
    }
}