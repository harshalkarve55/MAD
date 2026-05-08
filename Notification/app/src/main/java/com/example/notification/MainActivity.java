package com.example.notification;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;

public class MainActivity extends AppCompatActivity {

    Button btnNotify;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnNotify = findViewById(R.id.btnNotify);

        // STEP 4: Create Notification Channel (HIGH importance for popup)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Popup Channel";
            String description = "Channel for popup notification";
            int importance = NotificationManager.IMPORTANCE_HIGH; // 🔥 IMPORTANT

            NotificationChannel channel = new NotificationChannel("my_channel_id", name, importance);
            channel.setDescription(description);

            NotificationManager manager = getSystemService(NotificationManager.class);
            manager.createNotificationChannel(channel);
        }

        btnNotify.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                // STEP 1: Create Notification Builder
                NotificationCompat.Builder builder =
                        new NotificationCompat.Builder(MainActivity.this, "my_channel_id");

                // STEP 2: Set Properties (HIGH priority)
                builder.setSmallIcon(R.drawable.ic_launcher_foreground)
                        .setContentTitle("Popup Notification")
                        .setContentText("This is a popup notification!")
                        .setPriority(NotificationCompat.PRIORITY_HIGH) // 🔥 IMPORTANT
                        .setAutoCancel(true);

                // STEP 3: Show Notification
                NotificationManagerCompat managerCompat =
                        NotificationManagerCompat.from(MainActivity.this);

                managerCompat.notify(1, builder.build());
            }
        });
    }
}