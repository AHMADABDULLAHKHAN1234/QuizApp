package com.example.quizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.result);

        int score = getIntent().getIntExtra("score", 0);
        int correct = getIntent().getIntExtra("correct", 0);
        int wrong = getIntent().getIntExtra("wrong", 0);
        int total = getIntent().getIntExtra("total", 5);
        String category = getIntent().getStringExtra("category");

        int pct = (correct * 100) / total;

        TextView tvPct = findViewById(R.id.tvPercentage);
        TextView tvMsg = findViewById(R.id.tvResultMessage);
        TextView tvSub = findViewById(R.id.tvResultSub);
        TextView tvCorrect = findViewById(R.id.tvCorrect);
        TextView tvWrong = findViewById(R.id.tvWrong);
        TextView tvFinalScore = findViewById(R.id.tvFinalScore);
        Button btnPlayAgain = findViewById(R.id.btnPlayAgain);
        Button btnViewLB = findViewById(R.id.btnViewLeaderboard);

        tvPct.setText(pct + "%");
        tvCorrect.setText(String.valueOf(correct));
        tvWrong.setText(String.valueOf(wrong));
        tvFinalScore.setText("Total Points: " + score);

        if (pct >= 80) { tvMsg.setText("🎉 Excellent!"); tvSub.setText("Outstanding performance!"); }
        else if (pct >= 60) { tvMsg.setText("👍 Good Job!"); tvSub.setText("Keep practicing to improve."); }
        else if (pct >= 40) { tvMsg.setText("😐 Not Bad"); tvSub.setText("Review the topic and try again."); }
        else { tvMsg.setText("💪 Keep Going!"); tvSub.setText("Practice makes perfect!"); }

        // Save score to SharedPreferences
        saveScore("Player", category, score, pct);

        btnPlayAgain.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });

        btnViewLB.setOnClickListener(v -> {
            startActivity(new Intent(this, LeaderboardActivity.class));
        });
    }

    private void saveScore(String name, String category, int score, int pct) {
        SharedPreferences prefs = getSharedPreferences("QuizPrefs", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = prefs.getString("leaderboard", "[]");
        Type type = new TypeToken<List<ScoreEntry>>(){}.getType();
        List<ScoreEntry> list = gson.fromJson(json, type);
        if (list == null) list = new ArrayList<>();
        list.add(new ScoreEntry(name, category, score, pct));
        list.sort((a, b) -> b.getScore() - a.getScore());
        if (list.size() > 10) list = list.subList(0, 10);
        prefs.edit().putString("leaderboard", gson.toJson(list)).apply();
    }
}