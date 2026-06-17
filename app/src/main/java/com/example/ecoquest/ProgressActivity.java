package com.example.ecoquest;

import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ProgressActivity extends AppCompatActivity implements SensorEventListener {

    ImageView progressImage;

    SensorManager sensorManager;
    Sensor accelerometer;

    boolean finaleStarted = false;
    boolean showingFinalTwo = false;
    long lastShakeTime = 0;

    int completedQuizzes = 0;

    int[] progressImages = {
            R.drawable.quiz_start_page,
            R.drawable.quiz_start_page1,
            R.drawable.quiz_start_page2,
            R.drawable.quiz_start_page3,
            R.drawable.quiz_start_page4,
            R.drawable.quiz_start_page5,
            R.drawable.quiz_start_page6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_progress);

        progressImage = findViewById(R.id.progressImage);

        loadProgress();

        sensorManager = (SensorManager) getSystemService(SENSOR_SERVICE);

        if (sensorManager != null) {
            accelerometer = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        }

        progressImage.setOnClickListener(v -> {
            if (finaleStarted) {
                showingFinalTwo = !showingFinalTwo;

                if (showingFinalTwo) {
                    progressImage.setImageResource(R.drawable.quiz_end_page2);
                } else {
                    progressImage.setImageResource(R.drawable.quiz_end_page1);
                }
            }
        });
    }

    private void updateProgressImage() {
        if (completedQuizzes >= 0 && completedQuizzes <= 6) {
            progressImage.setImageResource(progressImages[completedQuizzes]);
        }
    }

    // reads the saved leaf count from SharedPreferences and updates the image.
    // called from onCreate and onResume so the page is always showing the
    // latest progress, even if the user just finished a quiz and came back.
    private void loadProgress() {
        SharedPreferences prefs = getSharedPreferences("EcoQuestPrefs", MODE_PRIVATE);
        completedQuizzes = prefs.getInt("completedQuizzes", 0);
        updateProgressImage();
    }

    @Override
    protected void onResume() {
        super.onResume();

        loadProgress();

        if (accelerometer != null) {
            sensorManager.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();

        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (completedQuizzes < 6 || finaleStarted) {
            return;
        }

        float x = event.values[0];
        float y = event.values[1];
        float z = event.values[2];

        float acceleration = (x * x + y * y + z * z) /
                (SensorManager.GRAVITY_EARTH * SensorManager.GRAVITY_EARTH);

        if (acceleration > 2.2f) {
            long currentTime = System.currentTimeMillis();

            if (currentTime - lastShakeTime > 1200) {
                lastShakeTime = currentTime;
                finaleStarted = true;
                progressImage.setImageResource(R.drawable.quiz_end_page1);
                Toast.makeText(this, "Tap the image to continue!", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }
}