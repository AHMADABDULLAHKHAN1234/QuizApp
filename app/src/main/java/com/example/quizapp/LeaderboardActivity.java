package com.example.quizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.leaderboard);

        ListView listView = findViewById(R.id.listLeaderboard);
        Button btnBack = findViewById(R.id.btnBack);

        List<ScoreEntry> entries = loadScores();
        String[] ranks = {"🥇", "🥈", "🥉"};

        ArrayAdapter<ScoreEntry> adapter = new ArrayAdapter<ScoreEntry>(this,
                R.layout.item_leaderboard, entries) {
            @Override
            public View getView(int position, View convertView, ViewGroup parent) {
                if (convertView == null)
                    convertView = getLayoutInflater().inflate(R.layout.item_leaderboard, parent, false);

                ScoreEntry entry = entries.get(position);
                TextView tvRank = convertView.findViewById(R.id.tvRank);
                TextView tvName = convertView.findViewById(R.id.tvName);
                TextView tvCat = convertView.findViewById(R.id.tvCategory);
                TextView tvPts = convertView.findViewById(R.id.tvPoints);

                tvRank.setText(position < 3 ? ranks[position] : String.valueOf(position + 1));
                tvName.setText(entry.getPlayerName());
                tvCat.setText(entry.getCategory() + " • " + entry.getPercentage() + "%");
                tvPts.setText(entry.getScore() + " pts");
                return convertView;
            }
        };

        listView.setAdapter(adapter);
        btnBack.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }

    private List<ScoreEntry> loadScores() {
        SharedPreferences prefs = getSharedPreferences("QuizPrefs", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = prefs.getString("leaderboard", "[]");
        Type type = new TypeToken<List<ScoreEntry>>(){}.getType();
        List<ScoreEntry> list = gson.fromJson(json, type);
        return list != null ? list : new ArrayList<>();
    }
}
