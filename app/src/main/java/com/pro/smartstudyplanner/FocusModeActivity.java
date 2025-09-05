package com.pro.smartstudyplanner;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Chronometer;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class FocusModeActivity extends AppCompatActivity {

    Chronometer chronometer;
    Button btnStopFocus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_focus_mode);

        chronometer = findViewById(R.id.chronometer);
        btnStopFocus = findViewById(R.id.btnStopFocus); // make sure ID matches XML

        // Fullscreen to hide navigation buttons
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION);

        chronometer.start();

        btnStopFocus.setOnClickListener(v -> {
            chronometer.stop();
            finish(); // exit focus mode
        });
    }
    @SuppressWarnings("MissingSuperCall")
    @Override
    public void onBackPressed() {
        Toast.makeText(this, "Back is disabled in Focus Mode", Toast.LENGTH_SHORT).show();
    }



}
