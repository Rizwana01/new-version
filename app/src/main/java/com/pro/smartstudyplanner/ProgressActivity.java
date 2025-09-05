package com.pro.smartstudyplanner;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import java.io.*;
import java.util.HashMap;

public class ProgressActivity extends AppCompatActivity {

    TextView textProgress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progress);

        textProgress = findViewById(R.id.textProgress);

        File file = new File(getFilesDir(), "study_logs.txt");

        if (file.exists()) {
            HashMap<String, Integer> subjectMap = new HashMap<>();

            try {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    // Example log: 12-04-2025 15:30 | Java - Threads | Time: 00:20:10
                    String[] parts = line.split(" \\| ");
                    if (parts.length >= 3) {
                        String[] subjectTopic = parts[1].split(" - ");
                        String subject = subjectTopic[0];
                        String timePart = parts[2].split(" ")[1]; // hh:mm:ss
                        String[] timeParts = timePart.split(":");
                        int totalSeconds = Integer.parseInt(timeParts[0]) * 3600 +
                                Integer.parseInt(timeParts[1]) * 60 +
                                Integer.parseInt(timeParts[2]);
                        subjectMap.put(subject, subjectMap.getOrDefault(subject, 0) + totalSeconds);
                    }
                }
                reader.close();

                // Show in summary format
                StringBuilder summary = new StringBuilder("📘 Study Time by Subject:\n\n");
                for (String subject : subjectMap.keySet()) {
                    int totalSec = subjectMap.get(subject);
                    int hr = totalSec / 3600;
                    int min = (totalSec % 3600) / 60;
                    int sec = totalSec % 60;
                    summary.append("🔹 ").append(subject)
                            .append(" - ")
                            .append(String.format("%02d:%02d:%02d", hr, min, sec))
                            .append("\n");
                }

                textProgress.setText(summary.toString());

            } catch (IOException e) {
                textProgress.setText("Error reading logs.");
            }

        } else {
            textProgress.setText("No study logs available yet.");
        }
    }
}

