package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnHistory = findViewById(R.id.btnHistory);
        Button btnScience = findViewById(R.id.btnScience);
        Button btnSports = findViewById(R.id.btnSports);
        Button btnMusic = findViewById(R.id.btnMusic);
        Button btnLeaderboard = findViewById(R.id.btnLeaderboard);

        btnHistory.setOnClickListener(v -> startQuiz("History"));
        btnScience.setOnClickListener(v -> startQuiz("Science"));
        btnSports.setOnClickListener(v -> startQuiz("Sports"));
        btnMusic.setOnClickListener(v -> startQuiz("Music"));

        btnLeaderboard.setOnClickListener(v -> {
            startActivity(new Intent(this, LeaderboardActivity.class));
        });
    }

    private void startQuiz(String category) {
        Intent intent = new Intent(this, QuizActivity.class);
        intent.putExtra("category", category);
        startActivity(intent);
    }
}