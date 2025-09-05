package com.pro.smartstudyplanner;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainMenuActivity extends AppCompatActivity {

    Button btnPlanner, btnTimer, btnReminder, btnProgress, btnFocus;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPlanner = findViewById(R.id.btnPlanner);
        btnTimer = findViewById(R.id.btnTimer);
        btnReminder = findViewById(R.id.btnReminder);
        btnProgress = findViewById(R.id.btnProgress);
        btnFocus = findViewById(R.id.btnFocus);

        btnPlanner.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
        btnTimer.setOnClickListener(v -> startActivity(new Intent(this, StudyTimerActivity.class)));
        btnReminder.setOnClickListener(v -> startActivity(new Intent(this, ReminderActivity.class)));
        btnProgress.setOnClickListener(v -> startActivity(new Intent(this, ProgressActivity.class)));
        btnFocus.setOnClickListener(v -> startActivity(new Intent(this, FocusModeActivity.class)));
    }
}
