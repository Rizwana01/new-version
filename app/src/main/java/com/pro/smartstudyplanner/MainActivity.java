package com.pro.smartstudyplanner;

import android.os.Bundle;
import android.os.SystemClock;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText editSubject, editTopic;
    Chronometer chronometer;
    Button btnStart, btnStop;
    TextView textLog;

    long startTime = 0;
    boolean isRunning = false;

    File logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // ✅ Make sure this points to the correct XML layout you created
        setContentView(R.layout.activity_main);

        editSubject = findViewById(R.id.editSubject);
        editTopic = findViewById(R.id.editTopic);
        chronometer = findViewById(R.id.chronometer);
        btnStart = findViewById(R.id.btnStart);
        btnStop = findViewById(R.id.btnStop);
        textLog = findViewById(R.id.textLog);

        logFile = new File(getFilesDir(), "study_logs.txt");

        btnStart.setOnClickListener(v -> {
            if (!isRunning) {
                startTime = SystemClock.elapsedRealtime();
                chronometer.setBase(startTime);
                chronometer.start();
                isRunning = true;
            }
        });

        btnStop.setOnClickListener(v -> {
            if (isRunning) {
                chronometer.stop();
                isRunning = false;

                long elapsedMillis = SystemClock.elapsedRealtime() - startTime;
                int seconds = (int) (elapsedMillis / 1000) % 60;
                int minutes = (int) ((elapsedMillis / (1000 * 60)) % 60);
                int hours = (int) ((elapsedMillis / (1000 * 60 * 60)) % 24);

                String subject = editSubject.getText().toString().trim();
                String topic = editTopic.getText().toString().trim();

                if (!subject.isEmpty() && !topic.isEmpty()) {
                    String timeStamp = new SimpleDateFormat("dd-MM-yyyy HH:mm", Locale.getDefault()).format(new Date());
                    String log = timeStamp + " | " + subject + " - " + topic + " | Time: " +
                            String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds) + "\n";

                    saveToFile(log);
                    loadLogs();

                    Toast.makeText(this, "Study session saved!", Toast.LENGTH_SHORT).show();
                    editSubject.setText("");
                    editTopic.setText("");
                } else {
                    Toast.makeText(this, "Please enter subject and topic", Toast.LENGTH_SHORT).show();
                }
            }
        });

        loadLogs();
    }

    private void saveToFile(String data) {
        try (FileOutputStream fos = new FileOutputStream(logFile, true)) {
            fos.write(data.getBytes());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void loadLogs() {
        if (!logFile.exists()) {
            textLog.setText("No logs yet.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(logFile))) {
            StringBuilder builder = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                builder.append(line).append("\n");
            }
            textLog.setText(builder.toString());
        } catch (IOException e) {
            textLog.setText("Error reading logs.");
            e.printStackTrace();
        }
    }
}
