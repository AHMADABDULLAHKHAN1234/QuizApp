package com.example.quizapp;

public class ScoreEntry {
    private String playerName;
    private String category;
    private int score;
    private int percentage;

    public ScoreEntry(String playerName, String category, int score, int percentage) {
        this.playerName = playerName;
        this.category = category;
        this.score = score;
        this.percentage = percentage;
    }

    public String getPlayerName() { return playerName; }
    public String getCategory() { return category; }
    public int getScore() { return score; }
    public int getPercentage() { return percentage; }
}