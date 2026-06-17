package com.example.ecoquest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    TextView questionText, questionCounter;
    Button option1, option2, option3;

    String topic;
    int currentQuestion = 0;
    int score = 0;

    QuizBank.Question[] questions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        topic = getIntent().getStringExtra("topic");
        currentQuestion = getIntent().getIntExtra("questionNumber", 0);
        score = getIntent().getIntExtra("score", 0);

        // get the right set of questions depending on which topic was opened
        questions = QuizBank.getQuestions(topic);

        questionText = findViewById(R.id.questionText);
        questionCounter = findViewById(R.id.questionCounter);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);

        loadQuestion();

        option1.setOnClickListener(v -> checkAnswer(0));
        option2.setOnClickListener(v -> checkAnswer(1));
        option3.setOnClickListener(v -> checkAnswer(2));
    }

    void loadQuestion() {
        QuizBank.Question q = questions[currentQuestion];

        questionCounter.setText("Question " + (currentQuestion + 1) + "/" + questions.length);
        questionText.setText(q.text);
        option1.setText(q.options[0]);
        option2.setText(q.options[1]);
        option3.setText(q.options[2]);
    }

    void checkAnswer(int selected) {
        QuizBank.Question q = questions[currentQuestion];
        boolean isCorrect = selected == q.correctIndex;

        if (isCorrect) {
            score++;
        }

        Intent intent = new Intent(QuizActivity.this, AnswerFeedbackActivity.class);
        intent.putExtra("topic", topic);
        intent.putExtra("isCorrect", isCorrect);
        intent.putExtra("explanation", q.explanation);
        intent.putExtra("score", score);
        intent.putExtra("nextQuestion", currentQuestion + 1);
        intent.putExtra("totalQuestions", questions.length);
        startActivity(intent);
        finish();
    }
}
