package com.example.ecoquest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class AnswerFeedbackActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_answer_feedback);

        TextView resultTitle = findViewById(R.id.resultTitle);
        TextView explanationText = findViewById(R.id.explanationText);
        TextView scoreText = findViewById(R.id.scoreText);
        Button nextButton = findViewById(R.id.nextButton);

        String topic = getIntent().getStringExtra("topic");
        boolean isCorrect = getIntent().getBooleanExtra("isCorrect", false);
        String explanation = getIntent().getStringExtra("explanation");
        int score = getIntent().getIntExtra("score", 0);
        int nextQuestion = getIntent().getIntExtra("nextQuestion", 0);
        int totalQuestions = getIntent().getIntExtra("totalQuestions", 10);

        resultTitle.setText(isCorrect ? "Correct!" : "Wrong!");
        resultTitle.setTextColor(isCorrect ? 0xFF2F4F2F : 0xFF8A2E2E);

        explanationText.setText("Explanation:\n\n" + explanation);
        scoreText.setText("Score: " + score);

        if (nextQuestion >= totalQuestions) {
            nextButton.setText("See Results");
        }

        nextButton.setOnClickListener(v -> {
            if (nextQuestion >= totalQuestions) {
                Intent intent = new Intent(AnswerFeedbackActivity.this, ResultActivity.class);
                intent.putExtra("topic", topic);
                intent.putExtra("score", score);
                intent.putExtra("total", totalQuestions);
                startActivity(intent);
            } else {
                Intent intent = new Intent(AnswerFeedbackActivity.this, QuizActivity.class);
                intent.putExtra("topic", topic);
                intent.putExtra("questionNumber", nextQuestion);
                intent.putExtra("score", score);
                startActivity(intent);
            }
            finish();
        });
    }
}