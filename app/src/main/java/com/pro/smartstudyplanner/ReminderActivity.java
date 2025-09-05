package com.pro.smartstudyplanner;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.*;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;

public class ReminderActivity extends AppCompatActivity {

    EditText editReminderTitle;
    TimePicker timePicker;
    Button btnSetReminder;
    TextView textSavedReminders;

    SharedPreferences sharedPreferences;
    Set<String> reminderSet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reminder);

        editReminderTitle = findViewById(R.id.editReminderTitle);
        timePicker = findViewById(R.id.timePicker);
        btnSetReminder = findViewById(R.id.btnSetReminder);
        textSavedReminders = findViewById(R.id.textSavedReminders);

        sharedPreferences = getSharedPreferences("Reminders", MODE_PRIVATE);
        reminderSet = sharedPreferences.getStringSet("reminderList", new HashSet<>());

        loadReminders();

        btnSetReminder.setOnClickListener(v -> {
            String title = editReminderTitle.getText().toString().trim();
            if (title.isEmpty()) {
                Toast.makeText(this, "Please enter a task", Toast.LENGTH_SHORT).show();
                return;
            }

            int hour = timePicker.getHour();
            int minute = timePicker.getMinute();

            Calendar calendar = Calendar.getInstance();
            calendar.set(Calendar.HOUR_OF_DAY, hour);
            calendar.set(Calendar.MINUTE, minute);
            calendar.set(Calendar.SECOND, 0);

            Intent intent = new Intent(this, ReminderReceiver.class);
            intent.putExtra("reminderTitle", title);
            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this, (int) System.currentTimeMillis(), intent, PendingIntent.FLAG_IMMUTABLE);

            AlarmManager alarmManager = (AlarmManager) getSystemService(ALARM_SERVICE);
            alarmManager.setExact(AlarmManager.RTC_WAKEUP, calendar.getTimeInMillis(), pendingIntent);

            reminderSet.add(title + " at " + hour + ":" + String.format("%02d", minute));
            sharedPreferences.edit().putStringSet("reminderList", reminderSet).apply();

            loadReminders();
            editReminderTitle.setText("");
            Toast.makeText(this, "Reminder Set!", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadReminders() {
        StringBuilder builder = new StringBuilder();
        for (String r : reminderSet) {
            builder.append("🔔 ").append(r).append("\n");
        }
        textSavedReminders.setText(builder.length() > 0 ? builder.toString() : "No reminders set yet.");
    }
}
