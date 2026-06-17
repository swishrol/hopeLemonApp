package com.example.ecoquest;
import android.view.View;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TopicsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_topics);

        View climate = findViewById(R.id.climateButton);
        View deforestation = findViewById(R.id.deforestationButton);
        View pollution = findViewById(R.id.pollutionButton);
        View biodiversity = findViewById(R.id.biodiversityButton);
        View poverty = findViewById(R.id.povertyButton);
        View resources = findViewById(R.id.resourcesButton);

        climate.setOnClickListener(v -> openTopic("climate"));
        deforestation.setOnClickListener(v -> openTopic("deforestation"));
        pollution.setOnClickListener(v -> openTopic("pollution"));
        biodiversity.setOnClickListener(v -> openTopic("biodiversity"));
        poverty.setOnClickListener(v -> openTopic("poverty"));
        resources.setOnClickListener(v -> openTopic("resources"));

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void openTopic(String topicName) {
        Intent intent = new Intent(TopicsActivity.this, TopicDetailActivity.class);
        intent.putExtra("topic", topicName);
        startActivity(intent);
    }
}