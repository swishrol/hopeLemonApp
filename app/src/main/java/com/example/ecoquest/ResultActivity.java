package com.example.ecoquest;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashSet;
import java.util.Set;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView finalScoreText = findViewById(R.id.finalScoreText);
        TextView badgeText = findViewById(R.id.badgeText);
        TextView messageText = findViewById(R.id.messageText);
        Button homeButton = findViewById(R.id.homeButton);

        String topic = getIntent().getStringExtra("topic");
        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 10);

        finalScoreText.setText("Total score:\n" + score + "/" + total);

        if (score == total) {
            badgeText.setText("🏅\nEco Badge");
            messageText.setText("You're awarded with a sustainability badge!");
            saveProgress(topic);
        } else {
            badgeText.setText("🌱");
            messageText.setText("Good try! Review the topic and try again.");
        }

        homeButton.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
        });
    }

    // Marks this topic as completed and updates the leaf count that
    // ProgressActivity reads. Using a Set means doing the same topic
    // twice doesn't add an extra leaf, only new topics count.
    private void saveProgress(String topic) {
        if (topic == null) {
            return;
        }

        SharedPreferences prefs = getSharedPreferences("EcoQuestPrefs", MODE_PRIVATE);

        // copy the set instead of editing it directly, since SharedPreferences
        // doesn't want you modifying the set it gives you back
        Set<String> completedTopics = new HashSet<>(prefs.getStringSet("completedTopics", new HashSet<>()));
        completedTopics.add(topic);

        SharedPreferences.Editor editor = prefs.edit();
        editor.putStringSet("completedTopics", completedTopics);
        editor.putInt("completedQuizzes", completedTopics.size());
        editor.apply();
    }
}
