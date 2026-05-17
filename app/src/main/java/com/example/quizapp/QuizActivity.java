package com.example.quizapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Collections;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private TextView tvQuestion, tvQuestionNumber, tvScore, tvFeedback;
    private Button[] optionButtons = new Button[4];
    private Button btnNext;
    private ProgressBar progressBar;

    private List<Question> questions;
    private String category;
    private int currentIndex = 0;
    private int score = 0;
    private int correctCount = 0;
    private int wrongCount = 0;
    private boolean answered = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.quiz);

        category = getIntent().getStringExtra("category");
        questions = QuizData.getQuestions(category);
        Collections.shuffle(questions);

        tvQuestion = findViewById(R.id.tvQuestion);
        tvQuestionNumber = findViewById(R.id.tvQuestionNumber);
        tvScore = findViewById(R.id.tvScore);
        tvFeedback = findViewById(R.id.tvFeedback);
        progressBar = findViewById(R.id.progressBar);
        btnNext = findViewById(R.id.btnNext);

        optionButtons[0] = findViewById(R.id.btnOption0);
        optionButtons[1] = findViewById(R.id.btnOption1);
        optionButtons[2] = findViewById(R.id.btnOption2);
        optionButtons[3] = findViewById(R.id.btnOption3);

        btnNext.setOnClickListener(v -> nextQuestion());

        showQuestion();
    }

    private void showQuestion() {
        answered = false;
        Question q = questions.get(currentIndex);
        int total = questions.size();

        progressBar.setProgress((currentIndex * 100) / total);
        tvQuestionNumber.setText("Question " + (currentIndex + 1) + " of " + total);
        tvScore.setText("Score: " + score);
        tvQuestion.setText(q.getQuestionText());

        String[] opts = q.getOptions();
        String[] letters = {"A. ", "B. ", "C. ", "D. "};
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(letters[i] + opts[i]);
            optionButtons[i].setBackgroundTintList(
                    getResources().getColorStateList(android.R.color.white, getTheme()));
            optionButtons[i].setTextColor(Color.parseColor("#1A1A1A"));
            optionButtons[i].setEnabled(true);
            final int idx = i;
            optionButtons[i].setOnClickListener(v -> selectAnswer(idx));
        }

        tvFeedback.setVisibility(View.GONE);
        btnNext.setVisibility(View.GONE);
    }

    private void selectAnswer(int selectedIndex) {
        if (answered) return;
        answered = true;

        int correct = questions.get(currentIndex).getCorrectAnswerIndex();

        for (Button btn : optionButtons) btn.setEnabled(false);

        if (selectedIndex == correct) {
            score += 100;
            correctCount++;
            optionButtons[selectedIndex].setBackgroundTintList(
                    getColorStateList(R.color.correct_green));
            tvFeedback.setText("✅ Correct! +100 points");
            tvFeedback.setBackgroundColor(Color.parseColor("#EAF3DE"));
            tvFeedback.setTextColor(Color.parseColor("#3B6D11"));
        } else {
            wrongCount++;
            optionButtons[selectedIndex].setBackgroundTintList(
                    getColorStateList(R.color.wrong_red));
            optionButtons[correct].setBackgroundTintList(
                    getColorStateList(R.color.correct_green));
            tvFeedback.setText("❌ Wrong! Correct: " + questions.get(currentIndex).getOptions()[correct]);
            tvFeedback.setBackgroundColor(Color.parseColor("#FCEBEB"));
            tvFeedback.setTextColor(Color.parseColor("#791F1F"));
        }

        tvScore.setText("Score: " + score);
        tvFeedback.setVisibility(View.VISIBLE);
        btnNext.setText(currentIndex + 1 < questions.size() ? "Next Question →" : "See Results →");
        btnNext.setVisibility(View.VISIBLE);
    }

    private void nextQuestion() {
        currentIndex++;
        if (currentIndex < questions.size()) {
            showQuestion();
        } else {
            showResults();
        }
    }

    private void showResults() {
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("score", score);
        intent.putExtra("correct", correctCount);
        intent.putExtra("wrong", wrongCount);
        intent.putExtra("total", questions.size());
        intent.putExtra("category", category);
        startActivity(intent);
        finish();
    }
}